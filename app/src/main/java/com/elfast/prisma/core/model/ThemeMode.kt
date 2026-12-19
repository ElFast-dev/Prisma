package com.elfast.prisma.core.model

enum class ThemeMode(val storageValue: String, val displayName: String) {
    SYSTEM("system", "Sistema"),
    OBSIDIANA("obsidiana", "Obsidiana"),
    CUARZO("cuarzo", "Cuarzo");

    companion object {
        fun fromStorage(value: String?): ThemeMode =
            entries.firstOrNull { it.storageValue == value } ?: SYSTEM
    }
}
