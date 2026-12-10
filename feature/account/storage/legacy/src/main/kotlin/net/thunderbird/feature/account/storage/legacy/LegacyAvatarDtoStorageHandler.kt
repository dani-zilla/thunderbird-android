package net.thunderbird.feature.account.storage.legacy

import net.thunderbird.core.preference.storage.Storage
import net.thunderbird.core.preference.storage.StorageEditor
import net.thunderbird.core.preference.storage.getEnumOrDefault
import net.thunderbird.core.preference.storage.putEnum
import net.thunderbird.feature.account.AccountId
import net.thunderbird.feature.account.storage.profile.AvatarDto
import net.thunderbird.feature.account.storage.profile.AvatarTypeDto

class LegacyAvatarDtoStorageHandler : AvatarDtoStorageHandler {

    override fun load(
        accountId: AccountId,
        storage: Storage,
    ): AvatarDto {
        val keyGen = AccountKeyGenerator(accountId)

        return AvatarDto(
            accountId = accountId,
            avatarType = storage.getEnumOrDefault(keyGen.create(KEY_AVATAR_TYPE), AvatarTypeDto.INITIALS),
            avatarInitials = storage.getStringOrNull(keyGen.create(KEY_AVATAR_INITIALS)),
            avatarImageUri = storage.getStringOrNull(keyGen.create(KEY_AVATAR_IMAGE_URI)),
            avatarIconName = storage.getStringOrNull(keyGen.create(KEY_AVATAR_ICON_NAME)),
        )
    }

    override fun save(
        data: AvatarDto,
        storage: Storage,
        editor: StorageEditor,
    ) {
        val keyGen = AccountKeyGenerator(data.accountId)

        with(data) {
            editor.putEnum(keyGen.create(KEY_AVATAR_TYPE), avatarType)
            editor.putString(keyGen.create(KEY_AVATAR_INITIALS), avatarInitials)
            editor.putString(keyGen.create(KEY_AVATAR_IMAGE_URI), avatarImageUri)
            editor.putString(keyGen.create(KEY_AVATAR_ICON_NAME), avatarIconName)
        }
    }

    override fun delete(
        accountId: AccountId,
        storage: Storage,
        editor: StorageEditor,
    ) {
        val keyGen = AccountKeyGenerator(accountId)

        editor.remove(keyGen.create(KEY_AVATAR_TYPE))
        editor.remove(keyGen.create(KEY_AVATAR_INITIALS))
        editor.remove(keyGen.create(KEY_AVATAR_IMAGE_URI))
        editor.remove(keyGen.create(KEY_AVATAR_ICON_NAME))
    }

    private companion object Companion {
        const val KEY_AVATAR_TYPE = "avatarType"
        const val KEY_AVATAR_INITIALS = "avatarMonogram"
        const val KEY_AVATAR_IMAGE_URI = "avatarImageUri"
        const val KEY_AVATAR_ICON_NAME = "avatarIconName"
    }
}
