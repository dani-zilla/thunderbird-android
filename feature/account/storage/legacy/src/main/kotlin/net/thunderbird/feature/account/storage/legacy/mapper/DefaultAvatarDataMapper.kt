package net.thunderbird.feature.account.storage.legacy.mapper

import net.thunderbird.feature.account.avatar.Avatar
import net.thunderbird.feature.account.storage.mapper.AvatarDataMapper
import net.thunderbird.feature.account.storage.profile.AvatarDto
import net.thunderbird.feature.account.storage.profile.AvatarTypeDto

class DefaultAvatarDataMapper : AvatarDataMapper {

    override fun toDomain(dto: AvatarDto): Avatar {
        return when (dto.avatarType) {
            AvatarTypeDto.INITIALS -> Avatar.Initials(
                accountId = dto.accountId,
                value = dto.avatarInitials ?: DEFAULT_INITIALS,
            )

            AvatarTypeDto.IMAGE -> {
                val uri = dto.avatarImageUri

                if (uri.isNullOrEmpty()) {
                    Avatar.Initials(
                        accountId = dto.accountId,
                        value = DEFAULT_INITIALS,
                    )
                } else {
                    Avatar.Image(
                        accountId = dto.accountId,
                        uri = uri,
                    )
                }
            }

            AvatarTypeDto.ICON -> {
                val name = dto.avatarIconName

                if (name.isNullOrEmpty()) {
                    Avatar.Initials(
                        accountId = dto.accountId,
                        value = DEFAULT_INITIALS,
                    )
                } else {
                    Avatar.Icon(
                        accountId = dto.accountId,
                        name = name,
                    )
                }
            }
        }
    }

    override fun toDto(domain: Avatar): AvatarDto {
        return AvatarDto(
            accountId = domain.accountId,
            avatarType = when (domain) {
                is Avatar.Initials -> AvatarTypeDto.INITIALS
                is Avatar.Image -> AvatarTypeDto.IMAGE
                is Avatar.Icon -> AvatarTypeDto.ICON
            },
            avatarInitials = if (domain is Avatar.Initials) domain.value else null,
            avatarImageUri = if (domain is Avatar.Image) domain.uri else null,
            avatarIconName = if (domain is Avatar.Icon) domain.name else null,
        )
    }

    private companion object {
        const val DEFAULT_INITIALS = "XX"
    }
}
