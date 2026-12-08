package com.uagr.kmp.course.presentation.feature.clock.navigation

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.uagr.kmp.course.presentation.feature.clock.ui.ClockScreen

data object ClockNavigation : Screen {

    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow

        ClockScreen(
            onBackClick = {
                navigator.pop()
            }
        )
    }
}