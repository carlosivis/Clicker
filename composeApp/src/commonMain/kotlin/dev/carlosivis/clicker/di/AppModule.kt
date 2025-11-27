package dev.carlosivis.clicker.di

import dev.carlosivis.clicker.screens.clicker.ClickerViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    viewModel { ClickerViewModel() }
}

val allModules = listOf(
    appModule
)

