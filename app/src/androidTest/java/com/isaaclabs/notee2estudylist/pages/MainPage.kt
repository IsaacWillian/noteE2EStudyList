package com.isaaclabs.notee2estudylist.pages

import androidx.test.uiautomator.By
import androidx.test.uiautomator.Direction
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import com.isaaclabs.notee2estudylist.TestConstants
import org.junit.Assert.assertNotNull

class MainPage(private val device: UiDevice) {

    // Locators
    private val mainTitle = By.res(TestConstants.Tags.MAIN_SCREEN_TITLE)
    private val addNoteFab = By.res(TestConstants.Tags.ADD_NOTE_FAB)
    private val notesList = By.res(TestConstants.Tags.NOTES_LIST)
    private val emptyStateContainer = By.res(TestConstants.Tags.EMPTY_STATE_CONTAINER)
    private val emptyStateText = By.res(TestConstants.Tags.EMPTY_STATE_TEXT)
    private val emptyStateIcon = By.res(TestConstants.Tags.EMPTY_STATE_ICON)
    private val noteItemTitle = By.res(TestConstants.Tags.NOTE_ITEM_TITLE)

    fun waitUntilReady(): MainPage {
        device.wait(Until.hasObject(addNoteFab), TestConstants.TIMEOUT)
        return this
    }

    // Actions
    fun clickAddNote(): NotePage {
        val fab = device.wait(Until.findObject(addNoteFab), TestConstants.TIMEOUT)
        assertNotNull("FAB de adicionar nota não encontrado", fab)
        fab!!.click()
        return NotePage(device)
    }

    fun clickNoteByTitle(title: String): NotePage {
        val note = device.wait(Until.findObject(By.text(title)), TestConstants.TIMEOUT)
        assertNotNull("Nota '$title' não encontrada na lista", note)
        note!!.click()
        return NotePage(device)
    }

    fun scrollToTop() {
        repeat(5) {
            val list = device.findObject(notesList)
            list?.scroll(Direction.UP, 1.0f)
        }
    }

    fun waitUntilEmptyStateGone() {
        device.wait(Until.gone(emptyStateContainer), TestConstants.SHORT_TIMEOUT)
    }

    // Assertions
    fun getTitle() = device.wait(Until.findObject(mainTitle), TestConstants.TIMEOUT)

    fun getNotesList() = device.wait(Until.findObject(notesList), TestConstants.SHORT_TIMEOUT)

    fun getEmptyStateContainer() = device.wait(Until.findObject(emptyStateContainer), TestConstants.TIMEOUT)

    fun getEmptyStateText() = device.findObject(emptyStateText)

    fun getEmptyStateIcon() = device.findObject(emptyStateIcon)

    fun getFirstNoteTitle() = device.wait(Until.findObject(noteItemTitle), TestConstants.SHORT_TIMEOUT)

    fun isEmptyStateVisible() = device.wait(Until.hasObject(emptyStateContainer), TestConstants.TIMEOUT)

    fun isListVisible() = device.wait(Until.hasObject(notesList), TestConstants.SHORT_TIMEOUT)
}