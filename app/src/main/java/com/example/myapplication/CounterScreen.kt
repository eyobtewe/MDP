package com.example.myapplication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Preview()
@Composable
fun CounterScreen(modifier: Modifier = Modifier) {
    Scaffold(modifier = modifier) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            val counterViewModel: CounterViewModel = viewModel()

            Text(text = "Counter")
            Spacer(modifier = Modifier.padding(16.dp))
            Row {
                Button(onClick = { /*TODO*/ }) {
                    Text(text = "Decrease")
                }
                Spacer(modifier = Modifier.padding(16.dp))
                Button(onClick = { /*TODO*/ }) {
                    Text(text = "Increase")
                }
            }

        }
    }

}