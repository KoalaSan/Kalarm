package com.riyadm.wakenudge.data.backup

import com.riyadm.wakenudge.domain.model.Alarm
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BackupIdentityTest {

    @Test
    fun `new backups are Kalarm and old WakeNudge backups still restore`() {
        val old = BackupFile(app = BackupFormat.LEGACY_APP_ID, alarms = listOf(Alarm(id = 1)))
        val parsed = BackupCodec.parse(BackupCodec.encode(old))
        assertTrue(parsed is ParseOutcome.Parsed)
        val file = (parsed as ParseOutcome.Parsed).file
        assertEquals(BackupFormat.APP_ID, file.app)
        assertEquals(1, file.alarms.size)

        val rewritten = BackupCodec.encode(file)
        assertTrue(rewritten.contains("\"app\": \"Kalarm\""))
        assertFalse(rewritten.contains(BackupFormat.LEGACY_APP_ID))
    }

    @Test
    fun `a backup from another app is still refused`() {
        val foreign = BackupFile(app = "SomeOtherAlarm")
        val parsed = BackupCodec.parse(BackupCodec.encode(foreign))
        assertTrue(parsed is ParseOutcome.Rejected)
        assertEquals(ImportFailure.WrongApp("SomeOtherAlarm"), (parsed as ParseOutcome.Rejected).failure)
    }
}