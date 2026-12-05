package dev.elfast.prisma.data.secure

interface TmdbCredentialProvider {
    fun load(): TmdbCredential?
}
