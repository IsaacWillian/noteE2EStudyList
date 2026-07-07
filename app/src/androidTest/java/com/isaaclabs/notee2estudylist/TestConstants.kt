package com.isaaclabs.notee2estudylist

object TestConstants {
    const val PACKAGE_NAME = "com.isaaclabs.notee2estudylist"

    // Timeouts
    const val TIMEOUT = 5_000L
    const val SHORT_TIMEOUT = 2_000L
    const val LONG_TIMEOUT = 10_000L

    object Tags {
        const val MAIN_SCREEN_TITLE = "main_screen_title"
        const val ADD_NOTE_FAB = "add_note_fab"
        const val NOTES_LIST = "notes_list"
        const val NOTE_ITEM_TITLE = "note_item_title"
        const val NOTE_ITEM_DESCRIPTION = "note_item_description"
        const val EMPTY_STATE_CONTAINER = "empty_state_container"
        const val EMPTY_STATE_ICON = "empty_state_icon"
        const val EMPTY_STATE_TEXT = "empty_state_text"
        const val BACK_BUTTON = "back_button"
        const val SAVE_NOTE_FAB = "save_note_fab"
        const val TITLE_INPUT = "title_input"
        const val DESCRIPTION_INPUT = "description_input"

        fun noteCard(title: String) = "note_card_$title"
    }

    object Text {
        const val APP_TITLE = "Note E2E Study List"
        const val EMPTY_STATE_MESSAGE = "Aperte em + para adicionar sua primeira nota"
        const val NEW_NOTE_TITLE = "New Note"
        const val EDIT_NOTE_TITLE = "Edit Note"
        const val PERMISSION_ALLOW = "Allow"
        const val PERMISSION_DENY = "Deny"
        const val PERMISSION_ALLOW_PT = "Permitir"
        const val PERMISSION_DENY_PT = "Negar"
    }

    object ResourceIds {
        const val ANDROID_POSITIVE_BUTTON = "android:id/button1"
        const val ANDROID_NEGATIVE_BUTTON = "android:id/button2"
        // Botão "Permitir" do dialog de permissão — API 33+
        const val PERMISSION_ALLOW_BUTTON = "com.android.permissioncontroller:id/permission_allow_button"
        const val PERMISSION_DENY_BUTTON = "com.android.permissioncontroller:id/permission_deny_button"
    }
}