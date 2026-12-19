package com.elfast.prisma.core.model

import org.junit.Assert.assertEquals
import org.junit.Test

class ThemeModeTest {
    @Test
    fun knownStorageValuesResolveToTheirModes() {
        assertEquals(ThemeMode.SYSTEM, ThemeMode.fromStorage("system"))
        assertEquals(ThemeMode.OBSIDIANA, ThemeMode.fromStorage("obsidiana"))
        assertEquals(ThemeMode.CUARZO, ThemeMode.fromStorage("cuarzo"))
    }

    @Test
    fun unknownOrMissingValuesFallBackToSystem() {
        assertEquals(ThemeMode.SYSTEM, ThemeMode.fromStorage(null))
        assertEquals(ThemeMode.SYSTEM, ThemeMode.fromStorage("unknown"))
    }
}
