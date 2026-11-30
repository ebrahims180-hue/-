package com.example.data

import com.example.base.FirestoreEmulatorTestBase
import com.example.model.AppSettings
import com.example.model.RouterLine
import com.example.model.Subscriber
import com.google.firebase.firestore.FirebaseFirestoreException
import java.util.UUID
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

class CloudSyncRepositoryRuleTest : FirestoreEmulatorTestBase() {

    @Test
    fun saveAndGetUserSubscribers_authenticatedOwner_succeeds() = runBlocking {
        val aliceUid = signInTestUser(ALICE_EMAIL)
        val repository = CloudSyncRepository(firestore)

        val subKey = "s_${UUID.randomUUID().toString().take(8)}"
        val subscriber = Subscriber(
            id = subKey,
            lineId = "l1",
            name = "مشترك تجريبي",
            phone = "01558812534",
            quota = 30,
            price = 320,
            paid = true,
            renewalDay = 1,
            notes = "تجربة سحابية",
            reminderEnabled = false,
            labelColor = "vip"
        )

        val saveResult = withTimeout(DEFAULT_TIMEOUT_MS) {
            repository.saveSubscriber(aliceUid, subscriber)
        }
        assertTrue(saveResult.isSuccess)

        val listResult = withTimeout(DEFAULT_TIMEOUT_MS) {
            repository.getUserSubscribers(aliceUid)
        }
        assertTrue(listResult.isSuccess)
        assertTrue(listResult.getOrThrow().any { it.id == subKey && it.name == "مشترك تجريبي" })
    }

    @Test
    fun observeSubscribers_authenticatedOwner_emitsRealtimeUpdates() = runBlocking {
        val aliceUid = signInTestUser(ALICE_EMAIL)
        val repository = CloudSyncRepository(firestore)

        val subKey = "s_${UUID.randomUUID().toString().take(8)}"
        val subscriber = Subscriber(
            id = subKey,
            lineId = "l1",
            name = "مشترك مباشر",
            phone = "01500001111",
            quota = 40,
            price = 420,
            paid = false,
            renewalDay = 16
        )

        withTimeout(DEFAULT_TIMEOUT_MS) {
            repository.saveSubscriber(aliceUid, subscriber).getOrThrow()
        }

        val emitted = withTimeout(FLOW_TIMEOUT_MS) {
            repository.observeSubscribers(aliceUid).first { list -> list.any { it.id == subKey } }
        }
        assertTrue(emitted.any { it.id == subKey })
    }

    @Test
    fun getSubscriberByDocId_crossUserAccess_failsWithPermissionDenied() = runBlocking {
        val aliceUid = signInTestUser(ALICE_EMAIL)
        val repository = CloudSyncRepository(firestore)

        val subKey = "s_${UUID.randomUUID().toString().take(8)}"
        val docId = withTimeout(DEFAULT_TIMEOUT_MS) {
            repository.saveSubscriber(
                aliceUid,
                Subscriber(
                    id = subKey,
                    lineId = "l1",
                    name = "مشترك خاص",
                    phone = "01500002222",
                    quota = 20,
                    price = 250,
                    paid = true,
                    renewalDay = 1
                )
            ).getOrThrow()
        }

        // Switch to Bob and attempt to read Alice's subscriber document
        signInTestUser(BOB_EMAIL)
        try {
            withTimeout(DEFAULT_TIMEOUT_MS) {
                repository.getSubscriberByDocId(docId).getOrThrow()
            }
            fail("Expected FirebaseFirestoreException PERMISSION_DENIED for cross-user access")
        } catch (e: FirebaseFirestoreException) {
            assertEquals(FirebaseFirestoreException.Code.PERMISSION_DENIED, e.code)
        }
    }

    @Test
    fun observeSubscribers_unauthenticatedUser_failsWithPermissionDenied() = runBlocking {
        auth.signOut()
        val repository = CloudSyncRepository(firestore)

        try {
            withTimeout(FLOW_TIMEOUT_MS) {
                repository.observeSubscribers("unauth_user_123").first()
            }
            fail("Expected exception for unauthenticated listener")
        } catch (e: Exception) {
            val firestoreException = checkNotNull(e.unwrapFirestoreException()) {
                "Expected nested FirebaseFirestoreException, got $e"
            }
            assertEquals(FirebaseFirestoreException.Code.PERMISSION_DENIED, firestoreException.code)
        }
    }

    @Test
    fun backupAndRestoreFullState_authenticatedOwner_preservesProfileLinesAndSubscribers() = runBlocking {
        val aliceUid = signInTestUser(ALICE_EMAIL)
        val repository = CloudSyncRepository(firestore)

        val testSettings = AppSettings(
            cashNumber = "01558812534",
            cashOwnerName = "كاش الشبكة",
            currentMonth = "شهر 11/26"
        )
        val testLine = RouterLine("l_test", "خط اختبار", 180, 2000, 1, "pg_gaming")
        val testSub = Subscriber("s_test", "l_test", "أحمد", "01099998888", 30, 310, true, 1)

        withTimeout(DEFAULT_TIMEOUT_MS) {
            repository.backupFullStateToCloud(
                userId = aliceUid,
                email = ALICE_EMAIL,
                displayName = "مدير الشبكة",
                phone = "01558812534",
                settings = testSettings,
                lines = listOf(testLine),
                subscribers = listOf(testSub)
            ).getOrThrow()
        }

        val restored = withTimeout(DEFAULT_TIMEOUT_MS) {
            repository.restoreFullStateFromCloud(aliceUid).getOrThrow()
        }
        assertNotNull(restored)
        assertEquals("01558812534", restored?.profile?.phone)
        assertTrue(restored?.lines?.any { it.id == "l_test" } == true)
        assertTrue(restored?.subscribers?.any { it.id == "s_test" } == true)
    }

    private companion object {
        const val ALICE_EMAIL = "alice_net@test.com"
        const val BOB_EMAIL = "bob_net@test.com"
        const val DEFAULT_TIMEOUT_MS = 5000L
        const val FLOW_TIMEOUT_MS = 3000L
    }
}
