package com.ashishrk.expensemanager.core.di

import com.ashishrk.expensemanager.presentation.HomeUiState
import com.ashishrk.expensemanager.presentation.HomeViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import org.koin.core.component.KoinComponent
import org.koin.core.component.get

class KoinHelper : KoinComponent {
    fun getHomeViewModel(): HomeViewModel = get()
}

class HomeUiStateObserver(
    private val viewModel: HomeViewModel,
    private val onUpdate: (HomeUiState) -> Unit
) {
    private var job: Job? = null

    fun start() {
        job = viewModel.uiState
            .onEach { onUpdate(it) }
            .launchIn(CoroutineScope(Dispatchers.Main))
    }

    fun stop() {
        job?.cancel()
        job = null
    }
}
