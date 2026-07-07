package com.isaaclabs.notee2estudylist.pages

import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import com.isaaclabs.notee2estudylist.TestConstants
import org.junit.Assert.assertNotNull

class NotePage(private val device: UiDevice) {

    // Locators
    private val titleInput = By.res(TestConstants.Tags.TITLE_INPUT)
    private val descriptionInput = By.res(TestConstants.Tags.DESCRIPTION_INPUT)
    private val saveNoteFab = By.res(TestConstants.Tags.SAVE_NOTE_FAB)

    fun waitUntilReady(): NotePage {
        device.wait(Until.hasObject(titleInput), TestConstants.TIMEOUT)
        return this
    }

    // Actions
    fun typeTitle(title: String): NotePage {
        val input = device.wait(Until.findObject(titleInput), TestConstants.TIMEOUT)
        assertNotNull("Campo de título não encontrado", input)
        input!!.text = title
        return this
    }

    fun typeDescription(description: String): NotePage {
        val input = device.findObject(descriptionInput)
        assertNotNull("Campo de descrição não encontrado", input)
        input!!.text = description
        return this
    }

    fun clickSave(): MainPage {
        val fab = device.findObject(saveNoteFab)
        assertNotNull("FAB de salvar não encontrado", fab)
        fab!!.click()

        // Espera voltar para a lista
        device.wait(Until.hasObject(By.res(TestConstants.Tags.NOTES_LIST)), TestConstants.SHORT_TIMEOUT)
        return MainPage(device)
    }

    // Ação composta — preenche tudo e salva em uma chamada
    fun fillAndSave(title: String, description: String): MainPage {
        return typeTitle(title)
            .typeDescription(description)
            .clickSave()
    }
}