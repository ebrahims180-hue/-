package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.model.DefaultDatabase
import com.example.util.ExternalIntentHelper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context and verify default database`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("We Gold", appName)

        val lines = DefaultDatabase.getSampleLines()
        val subscribers = DefaultDatabase.getSampleSubscribers()
        assertEquals(11, lines.size)
        assertEquals(51, subscribers.size)

        val cleanedPhone = ExternalIntentHelper.cleanEgyptianPhone("01507995262")
        assertTrue(cleanedPhone.startsWith("2015"))
    }

    @Test
    fun `verify overdue rollover modes extra_only and basic_and_extra`() {
        val baseSub = DefaultDatabase.getSampleSubscribers().first().copy(
            price = 280,
            extraPrice = 120,
            extraQuota = 10,
            paid = false,
            overdueRolloverType = "extra_only"
        )
        assertTrue(baseSub.isRolledOverExtraOnly)
        assertEquals(120, baseSub.unpaidAmount)
        assertEquals(280, baseSub.currentMonthCollectedAmount)

        val bothSub = baseSub.copy(overdueRolloverType = "basic_and_extra")
        assertTrue(bothSub.isRolledOverBasicAndExtra)
        assertEquals(400, bothSub.unpaidAmount)
        assertEquals(0, bothSub.currentMonthCollectedAmount)
    }
}

