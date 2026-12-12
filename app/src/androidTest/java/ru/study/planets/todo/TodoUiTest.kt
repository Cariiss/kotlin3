package ru.study.planets.todo

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import ru.study.planets.MainActivity

class TodoUiTest {
    @get:Rule val ui = createAndroidComposeRule<MainActivity>()

    @Before fun openList() {
        ui.onNodeWithText("Задачи").performClick()
    }

    @Test fun allJsonTasksAreVisible() {
        listOf("Купить молоко", "Позвонить маме", "Сделать ДЗ по Android").forEach {
            ui.onNodeWithText(it).assertIsDisplayed()
        }
        ui.onAllNodes(isToggleable()).assertCountEquals(3)
    }

    @Test fun checkboxSwitchesStatus() {
        val box = ui.onNodeWithContentDescription("Статус: Купить молоко")
        box.assertIsOff().performClick().assertIsOn()
        ui.onNodeWithText("Купить молоко").performClick()
        ui.onNodeWithText("Выполнена").assertIsDisplayed()
    }

    @Test fun listDetailList() {
        ui.onNodeWithText("Купить молоко").performClick()
        ui.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        ui.onNodeWithText("Назад").performClick()
        ui.onNodeWithText("Список задач").assertIsDisplayed()
    }
}
