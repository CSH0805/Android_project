package com.example.androidproject
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DecimalToBinaryApp()
        }
    }
}

@Composable
fun DecimalToBinaryApp() {
    var inputText by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf("숫자를 입력하세요") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = inputText,
            onValueChange = { inputText = it },
            label = { Text("10진수 입력") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (inputText.isBlank()) {
                    resultText = "숫자를 입력하세요"
                } else {
                    try {
                        val decimal = inputText.toInt()
                        val binary = decimal.toString(radix = 2)
                        resultText = "2진수: $binary"
                    } catch (e: NumberFormatException) {
                        resultText = "올바른 정수를 입력하세요"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("변환하기")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = resultText,
            style = MaterialTheme.typography.headlineSmall
        )
    }
}