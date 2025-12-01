package dev.carlosivis.clicker.screens.clicker

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import clicker.composeapp.generated.resources.Res
import clicker.composeapp.generated.resources.clicker_screen_clicks_label
import clicker.composeapp.generated.resources.clicker_screen_initial_message
import clicker.composeapp.generated.resources.clicker_screen_reset_button
import org.jetbrains.compose.resources.stringResource

@Composable
fun ClickerScreen(viewModel: ClickerViewModel = viewModel()) {
    val viewState = viewModel.viewState.collectAsState()
    val state = viewState.value

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .clickable { viewModel.handleAction(ClickerViewAction.OnClick) },
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            Text(
                text = stringResource(Res.string.clicker_screen_initial_message),
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )

            Text(
                text = state.clickCount.toString(),
                fontSize = 64.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = stringResource(Res.string.clicker_screen_clicks_label),
                fontSize = 20.sp
            )

            if (state.isRunning) {
                Text(
                    text = "${state.remainingTime}s",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TimeMetric.entries.forEach { metric ->
                    Button(
                        onClick = { viewModel.handleAction(ClickerViewAction.ChangeTimeMetric(metric)) },
                        enabled = !state.isRunning && metric != state.timeMetric,
                        modifier = Modifier.padding(4.dp)
                    ) {
                        Text(metric.label)
                    }
                }
            }

            if (!state.isRunning && state.clickCount > 0) {
                Button(onClick = { viewModel.handleAction(ClickerViewAction.ResetClicker) }) {
                    Text(stringResource(Res.string.clicker_screen_reset_button))
                }
            }
        }
    }
}
