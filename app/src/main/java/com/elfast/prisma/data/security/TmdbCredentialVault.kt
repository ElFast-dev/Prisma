package com.elfast.prisma.data.security

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.elfast.prisma.core.model.TmdbCredentialKind
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.nio.charset.StandardCharsets
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

private val Context.prismaCredentialDataStore by preferencesDataStore(name = "prisma_credentials")

data class StoredTmdbCredential(val kind: TmdbCredentialKind, val value: String)

class TmdbCredentialVault(context: Context) {
    private val dataStore = context.applicationContext.prismaCredentialDataStore
    private val encryptedCredentialKey = stringPreferencesKey("encrypted_tmdb_credential")
    private val credentialKindKey = stringPreferencesKey("tmdb_credential_kind")

    val isConfigured: Flow<Boolean> = dataStore.data.map { preferences ->
        !preferences[encryptedCredentialKey].isNullOrBlank() &&
            !preferences[credentialKindKey].isNullOrBlank()
    }

    suspend fun save(kind: TmdbCredentialKind, value: String) = withContext(Dispatchers.IO) {
        val encrypted = encrypt(value)
        dataStore.edit { preferences ->
            preferences[encryptedCredentialKey] = encrypted
            preferences[credentialKindKey] = kind.name
        }
    }

    suspend fun load(): StoredTmdbCredential? = withContext(Dispatchers.IO) {
        val preferences = dataStore.data.first()
        val encrypted = preferences[encryptedCredentialKey] ?: return@withContext null
        val kindName = preferences[credentialKindKey] ?: return@withContext null
        val kind = runCatching { TmdbCredentialKind.valueOf(kindName) }.getOrNull()
            ?: return@withContext null
        StoredTmdbCredential(kind, decrypt(encrypted))
    }

    suspend fun clear() = withContext(Dispatchers.IO) {
        dataStore.edit { preferences ->
            preferences.remove(encryptedCredentialKey)
            preferences.remove(credentialKindKey)
        }
        val keyStore = KeyStore.getInstance(ANDROID_KEYSTORE).apply { load(null) }
        if (keyStore.containsAlias(KEY_ALIAS)) keyStore.deleteEntry(KEY_ALIAS)
    }

    private fun encrypt(plainText: String): String {
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.ENCRYPT_MODE, getOrCreateKey())
        val encrypted = cipher.doFinal(plainText.toByteArray(StandardCharsets.UTF_8))
        return Base64.encodeToString(cipher.iv + encrypted, Base64.NO_WRAP)
    }

    private fun decrypt(encoded: String): String {
        val combined = Base64.decode(encoded, Base64.NO_WRAP)
        require(combined.size > GCM_IV_BYTES) { "Stored credential is invalid." }
        val iv = combined.copyOfRange(0, GCM_IV_BYTES)
        val encrypted = combined.copyOfRange(GCM_IV_BYTES, combined.size)
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.DECRYPT_MODE, getOrCreateKey(), GCMParameterSpec(GCM_TAG_BITS, iv))
        return String(cipher.doFinal(encrypted), StandardCharsets.UTF_8)
    }

    private fun getOrCreateKey(): SecretKey {
        val keyStore = KeyStore.getInstance(ANDROID_KEYSTORE).apply { load(null) }
        (keyStore.getKey(KEY_ALIAS, null) as? SecretKey)?.let { return it }

        val generator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, ANDROID_KEYSTORE)
        val spec = KeyGenParameterSpec.Builder(
            KEY_ALIAS,
            KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
        )
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
            .setKeySize(256)
            .build()
        generator.init(spec)
        return generator.generateKey()
    }

    private companion object {
        const val ANDROID_KEYSTORE = "AndroidKeyStore"
        const val KEY_ALIAS = "prisma_tmdb_credential_key_v1"
        const val TRANSFORMATION = "AES/GCM/NoPadding"
        const val GCM_IV_BYTES = 12
        const val GCM_TAG_BITS = 128
    }
}
