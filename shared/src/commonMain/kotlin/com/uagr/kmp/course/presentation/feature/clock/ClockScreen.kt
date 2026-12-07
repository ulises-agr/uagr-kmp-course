package com.uagr.kmp.course.presentation.feature.clock

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.uagr.kmp.course.presentation.component.container.SafeScreenContainerTest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ClockScreen(
    viewModel: ClockViewModel = koinViewModel()
) {

    val mexicoTime by viewModel.mexicoTime
        .collectAsStateWithLifecycle()

    val tokyoTime by viewModel.tokyoTime
        .collectAsStateWithLifecycle()

    SafeScreenContainerTest {
        ClockContainer(
            mexicoTime = mexicoTime,
            tokyoTime = tokyoTime
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ClockScreenPreview() {
    ClockContainer()
}