package dev.carlosivis.clicker.screens.clicker

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay

class ClickerViewModel : ViewModel() {
    private val _viewState = MutableStateFlow(ClickerViewState())
    val viewState: StateFlow<ClickerViewState> = _viewState.asStateFlow()

    fun handleAction(action: ClickerViewAction) {
        when (action) {
            is ClickerViewAction.OnClick -> {
                if (!_viewState.value.isRunning) {
                    startTimer()
                }
                incrementClick()
            }
            is ClickerViewAction.ChangeTimeMetric -> changeTimeMetric(action.timeMetric)
            is ClickerViewAction.StartTimer -> startTimer()
            is ClickerViewAction.ResetClicker -> resetClicker()
        }
    }

    private fun incrementClick() {
        _viewState.value = _viewState.value.copy(clickCount = _viewState.value.clickCount + 1)
    }

    private fun changeTimeMetric(timeMetric: TimeMetric) {
        if (!_viewState.value.isRunning) {
            _viewState.value = _viewState.value.copy(timeMetric = timeMetric)
        }
    }

    private fun startTimer() {
        _viewState.value = _viewState.value.copy(
            isRunning = true,
            remainingTime = _viewState.value.timeMetric.seconds,
            clickCount = 0
        )

        viewModelScope.launch {
            var remaining = _viewState.value.timeMetric.seconds
            while (remaining > 0) {
                delay(1000)
                remaining--
                _viewState.value = _viewState.value.copy(remainingTime = remaining)
            }
            _viewState.value = _viewState.value.copy(isRunning = false)
        }
    }

    private fun resetClicker() {
        _viewState.value = ClickerViewState()
    }
}

