package com.isaaclabs.notee2estudylist.ui.model

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface Destination : NavKey {
    @Serializable
    data object Main : Destination

    @Serializable
    data class Edit(val noteId: String? = null) : Destination
}
