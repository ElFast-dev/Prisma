package dev.elfast.prisma.data.secure

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import java.nio.charset.StandardCharsets
import java.security.GeneralSecurityException
import java.security.KeyStore
import javax.crypto.AEADBadTagException
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.SecretKey

class EncryptedTmdbCredentialStore(context: Context) : TmdbCredentialProvider {
    private val preferences = context.applicationContext.getSharedPreferences(
        PREFERENCES_NAME,
        Context.MODE_PRIVATE,
    )

    @Synchronized
    fun save(type: TmdbCredentialType, rawValue: String) {
        val value = rawValue.trim()
        require(value.isNotEmpty()) { "La credencial no puede estar vacía." }
        require(value.length <= MAX_CREDENTIAL_LENGTH) {
            "La credencial supera la longitud permitida."
        }
        require('\n' !in value && '\r' !in value) {
            "La credencial contiene caracteres no válidos."
        }

        try {
            val cipher = Cipher.getInstance(TRANSFORMATION)
            cipher.init(Cipher.ENCRYPT_MODE, getOrCreateKey())
            cipher.updateAAD(AUTHENTICATED_DATA)

            val payload = "${type.name}\n$value".toByteArray(StandardCharsets.UTF_8)
            val ciphertext = cipher.doFinal(payload)
            val storedValue = listOf(
                Base64.encodeToString(cipher.iv, Base64.NO_WRAP),
                Base64.encodeToString(ciphertext, Base64.NO_WRAP),
            ).joinToString(SEPARATOR)

            check(preferences.edit().putString(STORAGE_KEY, storedValue).commit()) {
                "No se pudo guardar la credencial cifrada."
            }
        } catch (error: GeneralSecurityException) {
            throw IllegalStateException("No se pudo cifrar la credencial de TMDB.", error)
        }
    }

    @Synchronized
    override fun load(): TmdbCredential? {
        val storedValue = preferences.getString(STORAGE_KEY, null) ?: return null
        val parts = storedValue.split(SEPARATOR, limit = 2)
        check(parts.size == 2) { "El almacenamiento de la credencial está dañado." }

        try {
            val iv = Base64.decode(parts[0], Base64.NO_WRAP)
            val ciphertext = Base64.decode(parts[1], Base64.NO_WRAP)
            val cipher = Cipher.getInstance(TRANSFORMATION)
            cipher.init(
                Cipher.DECRYPT_MODE,
                getOrCreateKey(),
                GCMParameterSpec(GCM_TAG_LENGTH_BITS, iv),
            )
            cipher.updateAAD(AUTHENTICATED_DATA)

            val payload = String(cipher.doFinal(ciphertext), StandardCharsets.UTF_8)
            val separatorIndex = payload.indexOf('\n')
            check(separatorIndex > 0 && separatorIndex < payload.lastIndex) {
                "El contenido de la credencial no es válido."
            }

            val type = TmdbCredentialType.valueOf(payload.substring(0, separatorIndex))
            val value = payload.substring(separatorIndex + 1)
            return TmdbCredential(type = type, value = value)
        } catch (error: AEADBadTagException) {
            throw IllegalStateException(
                "No se pudo descifrar la credencial. Puede que la clave segura del dispositivo haya cambiado.",
                error,
            )
        } catch (error: GeneralSecurityException) {
            throw IllegalStateException("No se pudo leer la credencial protegida.", error)
        } catch (error: IllegalArgumentException) {
            throw IllegalStateException("El formato de la credencial protegida no es válido.", error)
        }
    }

    @Synchronized
    fun clear() {
        check(preferences.edit().remove(STORAGE_KEY).commit()) {
            "No se pudo eliminar la credencial protegida."
        }

        val keyStore = KeyStore.getInstance(ANDROID_KEYSTORE).apply {
            load(null)
        }
        if (keyStore.containsAlias(KEY_ALIAS)) {
            keyStore.deleteEntry(KEY_ALIAS)
        }
    }

    private fun getOrCreateKey(): SecretKey {
        val keyStore = KeyStore.getInstance(ANDROID_KEYSTORE).apply {
            load(null)
        }

        if (keyStore.containsAlias(KEY_ALIAS)) {
            return keyStore.getKey(KEY_ALIAS, null) as? SecretKey
                ?: throw GeneralSecurityException("La clave de TMDB no es una clave AES válida.")
        }

        val generator = KeyGenerator.getInstance(
            KeyProperties.KEY_ALGORITHM_AES,
            ANDROID_KEYSTORE,
        )
        generator.init(
            KeyGenParameterSpec.Builder(
                KEY_ALIAS,
                KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT,
            )
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(KEY_SIZE_BITS)
                .build(),
        )
        return generator.generateKey()
    }

    private companion object {
        const val PREFERENCES_NAME = "prisma_tmdb_secure_preferences"
        const val STORAGE_KEY = "tmdb_credential_v1"
        const val KEY_ALIAS = "dev.elfast.prisma.tmdb.credential.v1"
        const val ANDROID_KEYSTORE = "AndroidKeyStore"
        const val TRANSFORMATION = "AES/GCM/NoPadding"
        const val KEY_SIZE_BITS = 256
        const val GCM_TAG_LENGTH_BITS = 128
        const val MAX_CREDENTIAL_LENGTH = 4_096
        const val SEPARATOR = "."
        val AUTHENTICATED_DATA = "dev.elfast.prisma:tmdb-credential:v1"
            .toByteArray(StandardCharsets.UTF_8)
    }
}
