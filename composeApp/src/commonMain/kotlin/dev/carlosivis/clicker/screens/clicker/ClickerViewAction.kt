package dev.carlosivis.clicker.screens.clicker

sealed class ClickerViewAction {
    data object OnClick : ClickerViewAction()
    data class ChangeTimeMetric(val timeMetric: TimeMetric) : ClickerViewAction()
    data object StartTimer : ClickerViewAction()
    data object ResetClicker : ClickerViewAction()
}

