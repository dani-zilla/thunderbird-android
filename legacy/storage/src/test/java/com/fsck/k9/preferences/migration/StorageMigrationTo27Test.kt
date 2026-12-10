package com.fsck.k9.preferences.migration

import assertk.assertThat
import assertk.assertions.isEqualTo
import assertk.assertions.key
import com.fsck.k9.preferences.createPreferencesDatabase
import java.util.UUID
import kotlin.test.Test
import net.thunderbird.components.core.logging.testing.TestLogger
import net.thunderbird.feature.account.storage.profile.AvatarTypeDto
import org.junit.After
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class StorageMigrationTo27Test {
    private val logger = TestLogger()
    private val database = createPreferencesDatabase()
    private val migrationHelper = DefaultStorageMigrationHelper(logger)
    private val migration = StorageMigrationTo27(database, migrationHelper)

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun `avatar initials should be added for accounts with INITIALS avatar type and no initials, name and email`() {
        val accountUuid = createAccount(
            "avatarType" to AvatarTypeDto.INITIALS.name,
            "avatarMonogram" to null,
            "name.0" to null,
            "email.0" to null,
        )
        writeAccountUuids(accountUuid)

        migration.addAvatarInitials()

        assertThat(migrationHelper.readAllValues(database))
            .key("$accountUuid.avatarMonogram").isEqualTo("XX")
    }

    @Test
    fun `avatar initials should not be added for accounts with INITIALS avatar type and existing initials`() {
        val accountUuid = createAccount(
            "avatarType" to AvatarTypeDto.INITIALS.name,
            "avatarMonogram" to "AB",
        )
        writeAccountUuids(accountUuid)

        migration.addAvatarInitials()

        assertThat(migrationHelper.readAllValues(database))
            .key("$accountUuid.avatarMonogram").isEqualTo("AB")
    }

    @Test
    fun `avatar initials should be added for accounts with name and no initials`() {
        val accountUuid = createAccount(
            "avatarType" to AvatarTypeDto.INITIALS.name,
            "avatarMonogram" to null,
            "name.0" to "John Doe",
            "email.0" to "test@example.com",
        )
        writeAccountUuids(accountUuid)

        migration.addAvatarInitials()

        assertThat(migrationHelper.readAllValues(database))
            .key("$accountUuid.avatarMonogram").isEqualTo("JO")
    }

    @Test
    fun `avatar initials should be added for accounts with no name and initials but email`() {
        val accountUuid = createAccount(
            "avatarType" to AvatarTypeDto.INITIALS.name,
            "avatarMonogram" to null,
            "name.0" to null,
            "email.0" to "test@example.com",
        )
        writeAccountUuids(accountUuid)

        migration.addAvatarInitials()

        assertThat(migrationHelper.readAllValues(database))
            .key("$accountUuid.avatarMonogram").isEqualTo("TE")
    }

    private fun writeAccountUuids(vararg accounts: String) {
        val accountUuids = accounts.joinToString(separator = ",")
        migrationHelper.insertValue(database, "accountUuids", accountUuids)
    }

    private fun createAccount(vararg pairs: Pair<String, String?>): String {
        val accountUuid = UUID.randomUUID().toString()

        for ((key, value) in pairs) {
            migrationHelper.insertValue(database, "$accountUuid.$key", value)
        }

        return accountUuid
    }
}
