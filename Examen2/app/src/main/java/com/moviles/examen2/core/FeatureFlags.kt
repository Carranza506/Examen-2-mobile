package com.moviles.examen2.core

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

object FeatureFlags {
    var canCreateTicket by mutableStateOf(true)
    var canUpdatePriority by mutableStateOf(true)
}
