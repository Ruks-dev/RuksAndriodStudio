package com.example.tipcalc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tipcalc.ui.theme.TipCalcTheme
import kotlin.math.ceil
import androidx.compose.material3.Button

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TipCalcTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TipCalcScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TipCalcTheme {
        Greeting("Android")
    }
}

@Preview(showBackground = true)
@Composable
fun TipCalcPreview() {
    TipCalcTheme {
        TipCalcScreen()
    }
}


@Composable
fun TipCalcScreen(modifier: Modifier = Modifier) {
    var amountInput by rememberSaveable { mutableStateOf("50.00") }
    var tipInput by rememberSaveable { mutableStateOf(0.19f) }
    var people by rememberSaveable { mutableStateOf(4) }

    val amount = amountInput.toDoubleOrNull() ?: 0.0
    val tip = amount * tipInput
    val total = amount + tip
    val perPerson = total / people

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Tip Calculator",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = amountInput,
            onValueChange = { amountInput = it },
            label = { Text("Bill Amount") },
            modifier = Modifier.fillMaxWidth()
        )

        Text("Tip: ${(tipInput * 100).toInt()}%")

        Slider(
            value = tipInput,
            onValueChange = { tipInput = it }
        )
        Button(
            onClick = {
                amountInput = ""
                tipInput = 0.19f
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Clear")
        }

        Text("Number of People: $people")

        Slider(
            value = people.toFloat(),
            onValueChange = { people = it.toInt() },
            valueRange = 2f..9f,
            steps = 6
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Tip: \$${String.format("%.2f", tip)}",
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = "Total: \$${String.format("%.2f", total)}",
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = "Per Person: \$${String.format("%.2f", perPerson)}",
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    }
}
