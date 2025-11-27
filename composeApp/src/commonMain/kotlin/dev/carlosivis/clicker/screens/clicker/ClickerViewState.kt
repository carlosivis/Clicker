package dev.carlosivis.clicker.screens.clicker

data class ClickerViewState(
    val clickCount: Int = 0,
    val timeMetric: TimeMetric = TimeMetric.SECONDS_10,
    val isRunning: Boolean = false,
    val remainingTime: Int = 0
)

enum class TimeMetric(val seconds: Int, val label: String) {
    SECONDS_10(10, "10s"),
    SECONDS_30(30, "30s"),
    SECONDS_60(60, "60s"),
}

