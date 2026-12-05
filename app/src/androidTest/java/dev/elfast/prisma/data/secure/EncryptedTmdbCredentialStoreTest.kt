package dev.elfast.prisma.data.secure

import android.content.Context
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class EncryptedTmdbCredentialStoreTest {
    private lateinit var context: Context
    private lateinit var store: EncryptedTmdbCredentialStore

    @Before
    fun setUp() {
        context = InstrumentationRegistry.getInstrumentation().targetContext
        store = EncryptedTmdbCredentialStore(context)
        store.clear()
    }

    @After
    fun tearDown() {
        store.clear()
    }

    @Test
    fun savesAndLoadsReadAccessTokenWithoutStoringPlaintext() {
        val secret = "test-read-access-token-do-not-use"

        store.save(TmdbCredentialType.READ_ACCESS_TOKEN, secret)

        assertEquals(
            TmdbCredential(TmdbCredentialType.READ_ACCESS_TOKEN, secret),
            store.load(),
        )

        val storedValues = context
            .getSharedPreferences("prisma_tmdb_secure_preferences", Context.MODE_PRIVATE)
            .all
            .values
            .filterIsInstance<String>()

        assertFalse(storedValues.any { secret in it })
    }

    @Test
    fun replacesCredentialTypeAndValue() {
        store.save(TmdbCredentialType.API_KEY_V3, "test-api-key-v3")
        store.save(TmdbCredentialType.READ_ACCESS_TOKEN, "test-bearer-token")

        assertEquals(
            TmdbCredential(
                type = TmdbCredentialType.READ_ACCESS_TOKEN,
                value = "test-bearer-token",
            ),
            store.load(),
        )
    }

    @Test
    fun clearRemovesStoredCredential() {
        store.save(TmdbCredentialType.API_KEY_V3, "test-api-key-v3")

        store.clear()

        assertNull(store.load())
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsBlankCredential() {
        store.save(TmdbCredentialType.API_KEY_V3, "   ")
    }
}
