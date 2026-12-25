package com.jcw.prisma.data.security

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.AtomicFile
import java.io.BufferedInputStream
import java.io.BufferedOutputStream
import java.io.DataInputStream
import java.io.DataOutputStream
import java.io.File
import java.io.FileNotFoundException
import java.io.IOException
import java.security.GeneralSecurityException
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

/**
 * Guarda el API Read Access Token con cifrado autenticado AES-GCM.
 *
 * La clave AES se crea dentro de Android Keystore y no se exporta. El archivo
 * cifrado se guarda en noBackupFilesDir para que Android no lo restaure sin
 * la clave vinculada al dispositivo. El token nunca se escribe en logs.
 */
internal class TmdbTokenStore(context: Context) : TmdbAccessTokenProvider {
    private val encryptedFile = AtomicFile(
        File(context.applicationContext.noBackupFilesDir, FILE_NAME)
    )

    suspend fun hasToken(): Boolean = processMutex.withLock {
        withContext(Dispatchers.IO) {
            try {
                encryptedFile.openRead().use { true }
            } catch (_: FileNotFoundException) {
                false
            }
        }
    }

    suspend fun saveToken(token: String) = processMutex.withLock {
        withContext(Dispatchers.IO) {
            val normalizedToken = token.trim()
            require(normalizedToken.isNotEmpty()) { "El token no puede estar vacío." }

            val cipher = Cipher.getInstance(CIPHER_TRANSFORMATION)
            cipher.init(Cipher.ENCRYPT_MODE, getOrCreateKey())
            val iv = cipher.iv
            if (iv.size != IV_BYTES) {
                throw GeneralSecurityException("Longitud IV inesperada.")
            }

            val encryptedBytes = cipher.doFinal(normalizedToken.toByteArray(Charsets.UTF_8))
            if (encryptedBytes.size > MAX_ENCRYPTED_BYTES) {
                throw IllegalArgumentException("El token supera el tamaño admitido.")
            }

            val output = encryptedFile.startWrite()
            try {
                val data = DataOutputStream(BufferedOutputStream(output))
                data.writeInt(FILE_MAGIC)
                data.writeInt(FORMAT_VERSION)
                data.writeInt(iv.size)
                data.write(iv)
                data.writeInt(encryptedBytes.size)
                data.write(encryptedBytes)
                data.flush()
                encryptedFile.finishWrite(output)
            } catch (failure: Throwable) {
                encryptedFile.failWrite(output)
                throw failure
            }
        }
    }

    /**
     * Devuelve el token para el cliente HTTP de TMDB; nunca debe mostrarse
     * en pantalla ni registrarse en logs.
     */
    override suspend fun readAccessToken(): String? = processMutex.withLock {
        withContext(Dispatchers.IO) {
            val input = try {
                encryptedFile.openRead()
            } catch (_: FileNotFoundException) {
                return@withContext null
            }

            DataInputStream(BufferedInputStream(input)).use { data ->
                if (data.readInt() != FILE_MAGIC) {
                    throw IOException("Formato de credencial desconocido.")
                }
                if (data.readInt() != FORMAT_VERSION) {
                    throw IOException("Versión de credencial no compatible.")
                }

                val ivLength = data.readInt()
                if (ivLength != IV_BYTES) {
                    throw IOException("Longitud IV no válida.")
                }
                val iv = ByteArray(ivLength)
                data.readFully(iv)

                val encryptedLength = data.readInt()
                if (encryptedLength !in GCM_TAG_BYTES..MAX_ENCRYPTED_BYTES) {
                    throw IOException("Tamaño de credencial no válido.")
                }
                val encryptedBytes = ByteArray(encryptedLength)
                data.readFully(encryptedBytes)
                if (data.read() != -1) {
                    throw IOException("El archivo de credencial contiene datos adicionales.")
                }

                val cipher = Cipher.getInstance(CIPHER_TRANSFORMATION)
                cipher.init(
                    Cipher.DECRYPT_MODE,
                    getExistingKey(),
                    GCMParameterSpec(GCM_TAG_BITS, iv)
                )
                val token = String(cipher.doFinal(encryptedBytes), Charsets.UTF_8)
                token.takeIf { it.isNotBlank() }
                    ?: throw IOException("La credencial almacenada está vacía.")
            }
        }
    }

    suspend fun clearToken() = processMutex.withLock {
        withContext(Dispatchers.IO) {
            encryptedFile.delete()
            val keyStore = loadAndroidKeyStore()
            if (keyStore.containsAlias(KEY_ALIAS)) {
                keyStore.deleteEntry(KEY_ALIAS)
            }
        }
    }

    private fun getOrCreateKey(): SecretKey {
        val keyStore = loadAndroidKeyStore()
        val existing = keyStore.getKey(KEY_ALIAS, null)
        if (existing != null) {
            return existing as? SecretKey
                ?: throw GeneralSecurityException("La clave almacenada no es AES.")
        }

        val generator = KeyGenerator.getInstance(
            KeyProperties.KEY_ALGORITHM_AES,
            ANDROID_KEY_STORE
        )
        generator.init(
            KeyGenParameterSpec.Builder(
                KEY_ALIAS,
                KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
            )
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(AES_KEY_SIZE_BITS)
                .setRandomizedEncryptionRequired(true)
                .build()
        )
        return generator.generateKey()
    }

    private fun getExistingKey(): SecretKey {
        val keyStore = loadAndroidKeyStore()
        val key = keyStore.getKey(KEY_ALIAS, null) as? SecretKey
        return key ?: throw GeneralSecurityException(
            "No existe la clave que protege la credencial guardada."
        )
    }

    private fun loadAndroidKeyStore(): KeyStore =
        KeyStore.getInstance(ANDROID_KEY_STORE).apply {
            load(null)
        }

    private companion object {
        const val ANDROID_KEY_STORE = "AndroidKeyStore"
        const val KEY_ALIAS = "com.jcw.prisma.tmdb.read_access_token.v1"
        const val FILE_NAME = "tmdb-read-access-token.bin"
        const val CIPHER_TRANSFORMATION = "AES/GCM/NoPadding"
        const val AES_KEY_SIZE_BITS = 256
        const val GCM_TAG_BITS = 128
        const val GCM_TAG_BYTES = GCM_TAG_BITS / 8
        const val IV_BYTES = 12
        const val MAX_ENCRYPTED_BYTES = 64 * 1024
        const val FILE_MAGIC = 0x50524D54
        const val FORMAT_VERSION = 1
        val processMutex = Mutex()
    }
}
