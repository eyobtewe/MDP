package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun BoxScreen(modifier: Modifier = Modifier) {
    Scaffold { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
//            Text(
//                text = "Hello World",
//                modifier = Modifier.padding(16.dp),
//                style = TextStyle(
//                    fontSize = 20.sp,
//                    shadow = Shadow(
//                        color = Color.Blue,
//                        blurRadius = 32f
//                    )
//
//                )
//            )
            Text(
                text = "Hello World",
                modifier = Modifier.padding(16.dp),
                style = TextStyle(
                    fontSize = 30.sp,
                    shadow = Shadow(
                        color = Color.Blue,
                        blurRadius = 32f
                    ),
                    brush = Brush.linearGradient(
                        colors = listOf(Color.Red, Color.Blue, Color.Green)

                    )

                )

            )
        }
    }
}