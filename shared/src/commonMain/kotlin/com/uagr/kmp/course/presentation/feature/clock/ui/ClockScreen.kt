package com.uagr.kmp.course.presentation.feature.clock.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.uagr.kmp.course.presentation.component.dialog.DialogCustom
import com.uagr.kmp.course.presentation.component.loader.Loader
import com.uagr.kmp.course.presentation.feature.clock.viewmodel.ClockViewModel
import com.uagr.kmp.course.presentation.theme.AppTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ClockScreen(
    viewModel: ClockViewModel = koinViewModel(),
    onBackClick: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ClockContainer(
        uiState = uiState,
        onBackClick = onBackClick
    )
    Loader(isLoading = uiState.isLoading)
    DialogCustom(
        errorDialog = uiState.errorDialog,
        titleTextColor = AppTheme.colors.text.black,
        messageTextColor = AppTheme.colors.text.black,
        primaryButtonBackgroundColor = AppTheme.colors.primary,
        primaryButtonTextColor = AppTheme.colors.text.white,
        onPrimaryButtonClick = {
            viewModel.dismissErrorDialog()
        },
    )
}
