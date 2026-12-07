package com.uagr.kmp.course.presentation.feature.clock

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uagr.kmp.course.presentation.component.container.SafeScreenContainerTest
import com.uagr.kmp.course.presentation.feature.login.ui.LoginContainer

@Composable
fun ClockContainer(
    mexicoTime: String = "",
    tokyoTime: String = "",
){
    Column(Modifier.background(Color.White).fillMaxSize().padding(15.dp)) {
        Card(Modifier.height(150.dp).fillMaxWidth()) {
            Column(Modifier.background(Color.LightGray).fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {
                Text(mexicoTime,
                    fontSize = 45.sp,
                    color = Color.DarkGray)
                Text("México",
                    fontSize = 20.sp,
                    color = Color.DarkGray)
            }

        }
        Spacer(modifier = Modifier.height(20.dp))
        Card(Modifier.height(150.dp).fillMaxWidth()) {
            Column(Modifier.background(Color.LightGray).fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {
                Text(text = tokyoTime,
                    fontSize = 45.sp,
                    color = Color.DarkGray)
                Text("Tokyo",
                    fontSize = 20.sp,
                    color = Color.DarkGray)
            }

        }
    }

}

@Preview(showBackground = true)
@Composable
fun LoginContainerPreview() {
    SafeScreenContainerTest {
        ClockContainer("12:35","y2k:gg")
    }
}