package net.thunderbird.feature.account.settings.impl.domain.usecase

import net.thunderbird.components.core.outcome.Outcome
import net.thunderbird.core.common.text.GraphemeClusters
import net.thunderbird.feature.account.settings.impl.domain.AccountSettingsDomainContract.UseCase
import net.thunderbird.feature.account.settings.impl.domain.AccountSettingsDomainContract.ValidateInitialsError

internal class ValidateAvatarInitials : UseCase.ValidateAvatarInitials {

    override fun invoke(initials: String): Outcome<Unit, ValidateInitialsError> = when {
        initials.isBlank() -> Outcome.failure(ValidateInitialsError.EmptyInitials)
        GraphemeClusters.count(initials) > MAX_MONOGRAM_LENGTH -> Outcome.failure(ValidateInitialsError.TooLongInitials)
        else -> Outcome.success(Unit)
    }

    private companion object {
        const val MAX_MONOGRAM_LENGTH = 3
    }
}
