package com.jcw.prisma

import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainNavigationTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun aNewLaunchStartsInHome() {
        composeRule.onNodeWithTag("main_section_title")
            .assertTextEquals("Inicio")
        composeRule.onNodeWithTag("main_navigation_home")
            .assertIsSelected()
    }

    @Test
    fun selectingEachMainDestinationUpdatesTheContentAndSelection() {
        composeRule.onNodeWithTag("main_navigation_personal").performClick()
        composeRule.onNodeWithTag("main_section_title")
            .assertTextEquals("Personal")
        composeRule.onNodeWithTag("main_navigation_personal")
            .assertIsSelected()

        composeRule.onNodeWithTag("main_navigation_search").performClick()
        composeRule.onNodeWithTag("main_section_title")
            .assertTextEquals("Buscar")
        composeRule.onNodeWithTag("main_navigation_search")
            .assertIsSelected()

        composeRule.onNodeWithTag("main_navigation_home").performClick()
        composeRule.onNodeWithTag("main_section_title")
            .assertTextEquals("Inicio")
        composeRule.onNodeWithTag("main_navigation_home")
            .assertIsSelected()
    }
}
