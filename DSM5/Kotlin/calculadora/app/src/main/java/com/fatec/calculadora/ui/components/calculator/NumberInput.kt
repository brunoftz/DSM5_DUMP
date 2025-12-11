package com.fatec.calculadora.ui.components.calculator

import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun NumberInput(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
)
{
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) }
    )

    
}