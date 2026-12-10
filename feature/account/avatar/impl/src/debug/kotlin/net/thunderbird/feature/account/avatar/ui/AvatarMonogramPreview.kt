package net.thunderbird.feature.account.avatar.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.PreviewLightDark
import net.thunderbird.components.ui.bolt.PreviewWithTheme

@Composable
@PreviewLightDark
internal fun AvatarInitialsPreview() {
    PreviewWithTheme {
        AvatarInitials(
            initials = "AB",
            color = Color.Red,
            size = AvatarSize.MEDIUM,
        )
    }
}

@Composable
@PreviewLightDark
internal fun AvatarInitialsLargePreview() {
    PreviewWithTheme {
        AvatarInitials(
            initials = "AB",
            color = Color.Red,
            size = AvatarSize.LARGE,
        )
    }
}
