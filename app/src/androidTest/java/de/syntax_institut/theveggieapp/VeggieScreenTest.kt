package de.syntax_institut.theveggieapp

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class VeggieScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun clickRefreshButton_displaysCorrectText() {

        composeTestRule.setContent {
            AppStart()
        }

        // اضغط على زر الـ Refresh
        composeTestRule.onNodeWithTag("refresh_button")
            .performClick()

        // انتظر قليلاً حتى يتم تحميل البيانات
        composeTestRule.waitForIdle()

        // تحقق من وجود النص (غير الرقم حسب ما يظهر عندك)
        composeTestRule.onNodeWithTag("meals_count_text")
            .assertExists()
    }
}