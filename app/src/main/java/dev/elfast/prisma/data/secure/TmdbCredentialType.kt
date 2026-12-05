package dev.elfast.prisma.data.secure

enum class TmdbCredentialType {
    API_KEY_V3,
    READ_ACCESS_TOKEN,
}

data class TmdbCredential(
    val type: TmdbCredentialType,
    val value: String,
)
