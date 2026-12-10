package net.thunderbird.feature.account.settings.impl.domain.usecase

import net.thunderbird.feature.account.avatar.AvatarInitialsCreator

internal class FakeAvatarInitialsCreator : AvatarInitialsCreator {
    override fun create(name: String?, email: String?): String {
        return name?.take(2)?.uppercase() ?: "XX"
    }
}
