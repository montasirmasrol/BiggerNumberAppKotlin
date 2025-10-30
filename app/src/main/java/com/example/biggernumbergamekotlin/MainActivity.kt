package com.example.biggernumbergamekotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.biggernumbergamekotlin.ui.theme.BiggerNumberGameKotlinTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BiggerNumberGameKotlinTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BiggerNumberGameKotlin()
                }
            }
        }
    }
}

@Composable
fun BiggerNumberGameKotlin() {
    var score by remember { mutableStateOf(0) }
    var number1 by remember { mutableStateOf(0) }
    var number2 by remember { mutableStateOf(0) }
    var resultText by remember { mutableStateOf("") }

    fun generateNumbers() {
        var n1 = Random.nextInt(1, 101)
        var n2 = Random.nextInt(1, 101)
        while (n1 == n2) {
            n2 = Random.nextInt(1, 101)
        }
        number1 = n1
        number2 = n2
    }

    LaunchedEffect(Unit) {
        generateNumbers()
    }

    fun checkAnswer(selected: Int, other: Int) {
        if (selected > other) {
            score++
            resultText = "Correct!"
        } else {
            resultText = "Wrong!"
        }
        generateNumbers()
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Score: $score", fontSize = 24.sp, modifier = Modifier.padding(bottom = 32.dp))
        Text(text = resultText, fontSize = 20.sp, modifier = Modifier.padding(bottom = 32.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = { checkAnswer(number1, number2) },
                modifier = Modifier
                    .size(150.dp)
                    .padding(16.dp)
            ) {
                Text(text = number1.toString(), fontSize = 30.sp)
            }
            Button(
                onClick = { checkAnswer(number2, number1) },
                modifier = Modifier
                    .size(150.dp)
                    .padding(16.dp)
            ) {
                Text(text = number2.toString(), fontSize = 30.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    BiggerNumberGameKotlinTheme {
        BiggerNumberGameKotlin()
    }
}
