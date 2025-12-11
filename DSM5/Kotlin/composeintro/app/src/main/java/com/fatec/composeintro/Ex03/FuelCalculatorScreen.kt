package com.fatec.composeintro.Ex03

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fatec.composeintro.ui.theme.ComposeintroTheme

@Composable
fun FuelCalculatorScreen(modifier: Modifier = Modifier) {
    var distanceInput by remember { mutableStateOf("") }
    var litersInput by remember { mutableStateOf("")}
    var priceInput by remember { mutableStateOf("")}

    var consumptionResult by remember { mutableStateOf("Preencha os campos para calcular") }

    var totalCostResult by remember { mutableStateOf("") }
    Column (
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text("Calculadora de consumo e gasto",
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        TextField(
            value=distanceInput,
            onValueChange = {
                distanceInput = it
                println(it)
            },
            label = { Text("Distância percorrida em km")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)

        )
        Spacer(modifier = Modifier.height(16.dp))



        TextField(
            value=litersInput,
            onValueChange = {
                litersInput = it
                println(it)
            },
            label = { Text("Litros abastecidos")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)

        )
        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value=priceInput,
            onValueChange = {
                priceInput = it
                println(it)
            },
            label = { Text("Preço por litro(5.50)")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)

        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val distance = distanceInput.toFloatOrNull()
                val price = priceInput.toFloatOrNull()
                val liters = litersInput.toFloatOrNull()

                if(distance != null && price != null && liters != null){
                    val avgConsumption = distance / liters
                    val totalCost = liters * price

                    consumptionResult = "O consumo médio é %.1f km/l".format(avgConsumption)
                    totalCostResult = "O gasto total é de R$ %.2f".format(totalCost)

                }else{
                    consumptionResult = "Por favor, digite valores válidos"
                    totalCostResult = ""

                }
            }
        ) {
            Text("Calcular")
        }

        Text(
            text = consumptionResult,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = totalCostResult,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.ExtraLight
        )
    }



    }



@Preview(showBackground = true)
@Composable
private fun FuelCalculatorScreenPreview() {
    ComposeintroTheme {
        FuelCalculatorScreen()
    }
    
}