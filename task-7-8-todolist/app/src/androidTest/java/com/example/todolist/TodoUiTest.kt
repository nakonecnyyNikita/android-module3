package com.example.todolist

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class TodoUiTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    /** Данные грузятся асинхронно из JSON, поэтому ждём появления списка. */
    private fun waitForTodos() {
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithText("Купить молоко").fetchSemanticsNodes().isNotEmpty()
        }
    }

    /** Ждём, пока проверка (assert) начнёт выполняться успешно. */
    private fun waitUntilAssert(timeoutMillis: Long = 5_000, check: () -> Unit) {
        composeRule.waitUntil(timeoutMillis) { runCatching(check).isSuccess }
        check()
    }

    // Тест 3: отображаются все 3 задачи из JSON
    @Test
    fun list_showsAllThreeTodosFromJson() {
        waitForTodos()

        composeRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    // Тест 4: чекбокс переключает статус
    @Test
    fun checkbox_togglesStatus() {
        waitForTodos()

        composeRule.onNodeWithTag("todo_checkbox_1").assertIsOff()

        composeRule.onNodeWithTag("todo_checkbox_1").performClick()
        waitUntilAssert { composeRule.onNodeWithTag("todo_checkbox_1").assertIsOn() }

        composeRule.onNodeWithTag("todo_checkbox_1").performClick()
        waitUntilAssert { composeRule.onNodeWithTag("todo_checkbox_1").assertIsOff() }
    }

    // Тест 5: навигация List -> Detail -> List
    @Test
    fun navigation_listToDetailAndBack() {
        waitForTodos()
        composeRule.onNodeWithText("Список задач").assertIsDisplayed()

        // List -> Detail
        composeRule.onNodeWithText("Купить молоко").performClick()
        waitUntilAssert { composeRule.onNodeWithText("Детали задачи").assertIsDisplayed() }
        composeRule.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        composeRule.onNodeWithText("Статус: не выполнена").assertIsDisplayed()

        // Detail -> List
        composeRule.onNodeWithText("Назад").performClick()
        waitUntilAssert { composeRule.onNodeWithText("Список задач").assertIsDisplayed() }
        composeRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
    }
}
