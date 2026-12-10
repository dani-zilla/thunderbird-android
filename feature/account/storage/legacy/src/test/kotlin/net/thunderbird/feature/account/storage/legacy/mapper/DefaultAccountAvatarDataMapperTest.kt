package net.thunderbird.feature.account.storage.legacy.mapper

import assertk.assertThat
import assertk.assertions.isEqualTo
import assertk.assertions.isNull
import kotlin.test.Test
import net.thunderbird.account.fake.FakeAccountData.ACCOUNT_ID
import net.thunderbird.feature.account.avatar.Avatar
import net.thunderbird.feature.account.storage.profile.AvatarDto
import net.thunderbird.feature.account.storage.profile.AvatarTypeDto

class DefaultAccountAvatarDataMapperTest {

    private val testSubject = DefaultAvatarDataMapper()

    @Test
    fun `toDomain should map valid AvatarDto to correct Avatar type`() {
        require(testCases.isNotEmpty()) { "Test cases should not be empty" }

        testCases.forEach { case ->
            // Arrange
            val dto = case.dto
            val expected = case.domain

            // Act
            val result = testSubject.toDomain(dto)

            // Assert
            when (result) {
                is Avatar.Initials -> assertDomainMonogram(result, expected)
                is Avatar.Image -> assertDomainImage(result, expected)
                is Avatar.Icon -> assertDomainIcon(result, expected)
            }
        }
    }

    @Test
    fun `toDomain should return default monogram for invalid AvatarDto`() {
        val avatarTypeDtos = AvatarTypeDto.entries

        avatarTypeDtos.forEach { type ->
            // Arrange
            val dto = AvatarDto(
                accountId = ACCOUNT_ID,
                avatarType = type,
                avatarInitials = null,
                avatarImageUri = null,
                avatarIconName = null,
            )

            // Act
            val result = testSubject.toDomain(dto)

            // Assert
            assertDomainMonogram(result, Avatar.Initials(accountId = ACCOUNT_ID, value = "XX"))
        }
    }

    @Test
    fun `toDto should map valid Avatar to correct AvatarDto type`() {
        require(testCases.isNotEmpty()) { "Test cases should not be empty" }

        testCases.forEach { case ->
            // Arrange
            val domain = case.domain
            val expected = case.dto

            // Act
            val result = testSubject.toDto(domain)

            // Assert
            when (result.avatarType) {
                AvatarTypeDto.INITIALS -> assertDtoMonogram(result, expected)
                AvatarTypeDto.IMAGE -> assertDtoImage(result, expected)
                AvatarTypeDto.ICON -> assertDtoIcon(result, expected)
            }
        }
    }

    private fun assertDomainMonogram(actual: Avatar, expected: Avatar) {
        require(expected is Avatar.Initials) { "Expected Avatar to be of type Monogram" }
        assertThat(actual).isEqualTo(expected)
    }

    private fun assertDomainImage(actual: Avatar, expected: Avatar) {
        require(expected is Avatar.Image) { "Expected Avatar to be of type Image" }
        assertThat(actual).isEqualTo(expected)
    }

    private fun assertDomainIcon(actual: Avatar, expected: Avatar) {
        require(expected is Avatar.Icon) { "Expected Avatar to be of type Icon" }
        assertThat(actual).isEqualTo(expected)
    }

    private fun assertDtoMonogram(actual: AvatarDto, expected: AvatarDto) {
        assertThat(actual.avatarType).isEqualTo(AvatarTypeDto.INITIALS)
        assertThat(actual.avatarInitials).isEqualTo(expected.avatarInitials)
        assertThat(actual.avatarImageUri).isNull()
        assertThat(actual.avatarIconName).isNull()
    }

    private fun assertDtoImage(actual: AvatarDto, expected: AvatarDto) {
        assertThat(actual.avatarType).isEqualTo(AvatarTypeDto.IMAGE)
        assertThat(actual.avatarInitials).isNull()
        assertThat(actual.avatarImageUri).isEqualTo(expected.avatarImageUri)
        assertThat(actual.avatarIconName).isNull()
    }

    private fun assertDtoIcon(actual: AvatarDto, expected: AvatarDto) {
        assertThat(actual.avatarType).isEqualTo(AvatarTypeDto.ICON)
        assertThat(actual.avatarInitials).isNull()
        assertThat(actual.avatarImageUri).isNull()
        assertThat(actual.avatarIconName).isEqualTo(expected.avatarIconName)
    }

    private companion object {
        data class TestCase(
            val dto: AvatarDto,
            val domain: Avatar,
        )

        val testCases = listOf(
            TestCase(
                AvatarDto(
                    accountId = ACCOUNT_ID,
                    avatarType = AvatarTypeDto.INITIALS,
                    avatarInitials = "AB",
                    avatarImageUri = null,
                    avatarIconName = null,
                ),
                Avatar.Initials(accountId = ACCOUNT_ID, value = "AB"),
            ),
            TestCase(
                AvatarDto(
                    accountId = ACCOUNT_ID,
                    avatarType = AvatarTypeDto.IMAGE,
                    avatarInitials = null,
                    avatarImageUri = "uri://img",
                    avatarIconName = null,
                ),
                Avatar.Image(accountId = ACCOUNT_ID, uri = "uri://img"),
            ),
            TestCase(
                AvatarDto(
                    accountId = ACCOUNT_ID,
                    avatarType = AvatarTypeDto.ICON,
                    avatarInitials = null,
                    avatarImageUri = null,
                    avatarIconName = "icon_name",
                ),
                Avatar.Icon(accountId = ACCOUNT_ID, name = "icon_name"),
            ),
        )
    }
}
