package dev.elfast.prisma.data.tmdb

import android.content.Context
import android.util.Base64
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.crypto.tink.Aead
import com.google.crypto.tink.KeyTemplate
import com.google.crypto.tink.aead.AeadConfig
import com.google.crypto.tink.aead.PredefinedAeadParameters
import com.google.crypto.tink.integration.android.AndroidKeysetManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.io.IOException
import java.security.GeneralSecurityException

private val Context.tmdbSecretsDataStore by preferencesDataStore(name = "prisma_tmdb_secrets")

/**
 * DataStore contains ciphertext only. Tink's keyset is protected by Android Keystore.
 * The access token itself is never written to logs or committed to source control.
 */
class TmdbTokenStore(context: Context) {
    private val appContext = context.applicationContext
    private val store = appContext.tmdbSecretsDataStore
    private val tokenKey = stringPreferencesKey("tmdb_access_token_ciphertext")

    private val aead: Aead by lazy(LazyThreadSafetyMode.SYNCHRONIZED) { createAead() }

    val isConfigured: Flow<Boolean> = store.data
        .catch { error ->
            if (error is IOException) emit(emptyPreferences()) else throw error
        }
        .map { !it[tokenKey].isNullOrBlank() }

    suspend fun save(token: String) {
        val clean = token.trim()
        require(clean.isNotBlank() && clean.length <= 4096) {
            "Introduce un API Read Access Token válido."
        }
        val encrypted = withContext(Dispatchers.IO) {
            aead.encrypt(clean.toByteArray(Charsets.UTF_8), ASSOCIATED_DATA)
        }
        store.edit { it[tokenKey] = Base64.encodeToString(encrypted, Base64.NO_WRAP) }
    }

    suspend fun read(): String? {
        val encryptedText = store.data.first()[tokenKey] ?: return null
        return withContext(Dispatchers.IO) {
            val ciphertext = Base64.decode(encryptedText, Base64.NO_WRAP)
            aead.decrypt(ciphertext, ASSOCIATED_DATA).toString(Charsets.UTF_8)
        }
    }

    suspend fun clear() {
        store.edit { it.remove(tokenKey) }
    }

    private fun createAead(): Aead {
        AeadConfig.register()
        val manager = AndroidKeysetManager.Builder()
            .withSharedPref(appContext, KEYSET_NAME, KEYSET_PREFERENCES)
            .withKeyTemplate(KeyTemplate.createFrom(PredefinedAeadParameters.AES256_GCM))
            .withMasterKeyUri(MASTER_KEY_URI)
            .build()

        // Fail closed rather than silently storing the secret with an unprotected keyset.
        if (!manager.isUsingKeystore) {
            throw GeneralSecurityException(
                "Android Keystore no está disponible para proteger el token de TMDB."
            )
        }
        return manager.keysetHandle.getPrimitive(Aead::class.java)
    }

    private companion object {
        const val KEYSET_NAME = "prisma_tmdb_aead_keyset"
        const val KEYSET_PREFERENCES = "prisma_tmdb_crypto"
        const val MASTER_KEY_URI = "android-keystore://prisma_tmdb_master"
        val ASSOCIATED_DATA = "dev.elfast.prisma.tmdb.read-token.v1".toByteArray(Charsets.UTF_8)
    }
}
