package com.kreedaankana.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class KreedaViewModelFactory(
    private val container: KreedaAppContainer
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(KreedaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return KreedaViewModel(container) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
