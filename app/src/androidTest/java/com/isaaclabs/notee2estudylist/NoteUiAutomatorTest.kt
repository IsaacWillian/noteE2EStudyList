package com.isaaclabs.notee2estudylist

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.isaaclabs.notee2estudylist.base.BaseUiTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NoteUiAutomatorTest : BaseUiTest() {

    @Test
    fun testEmptyStateIsVisible() {
        val container = mainPage.getEmptyStateContainer()
        assertNotNull("O estado vazio deveria estar visível", container)

        val message = mainPage.getEmptyStateText()
        assertNotNull("A mensagem de estado vazio não foi encontrada", message)
        assertEquals(TestConstants.Text.EMPTY_STATE_MESSAGE, message.text)

        val icon = mainPage.getEmptyStateIcon()
        assertNotNull("O ícone de estado vazio não foi encontrado", icon)
    }

    @Test
    fun testAppTitleIsVisible() {
        val title = mainPage.getTitle()
        assertNotNull("O título do app não foi encontrado", title)
        assertEquals(TestConstants.Text.APP_TITLE, title.text)
    }

    @Test
    fun testAddNewNote() {
        mainPage
            .clickAddNote()
            .fillAndSave("Nova Nota UiAutomator", "Conteúdo de teste para automação.")

        mainPage.waitUntilEmptyStateGone()

        assertTrue("Lista de notas não apareceu após adicionar", mainPage.isListVisible())
        assertNotNull("A nota criada não apareceu na lista", mainPage.getFirstNoteTitle())
    }

    @Test
    fun testEditNoteAndVerifyItMovesToTop() {
        // Adiciona uma nota inicial para editar
        mainPage
            .clickAddNote()
            .fillAndSave("Nota Temporaria", "Desc")

        // Abre a nota e edita o título
        mainPage
            .clickNoteByTitle("Nota Temporaria")
            .typeTitle("Nota Editada")
            .clickSave()

        // Scrolla para o topo e verifica que a nota editada está lá
        mainPage.scrollToTop()

        val firstNoteTitle = mainPage.getFirstNoteTitle()
        assertNotNull("Título da nota no topo não encontrado", firstNoteTitle)
        assertEquals("A nota editada deveria estar no topo da lista", "Nota Editada", firstNoteTitle.text)
    }
}