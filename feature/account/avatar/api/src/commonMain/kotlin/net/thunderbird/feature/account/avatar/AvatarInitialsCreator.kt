package net.thunderbird.feature.account.avatar

/**
 * Interface for creating initials based on a name or email address.
 *
 * This interface is used to generate a monogram made up of the initials of a person's name,
 * or a representation based on an email address. Implementations should handle null or empty inputs gracefully.
 */
fun interface AvatarInitialsCreator {
    /**
     * Creates initials for the given name or email.
     *
     * @param name The name to generate initials for.
     * @param email The email address to generate initials for.
     * @return A string representing the initials, or an empty string if the name or email is null or empty.
     */
    fun create(name: String?, email: String?): String
}
