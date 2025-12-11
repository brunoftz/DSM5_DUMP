package com.fatec.calculadora.ui.components.calculator

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ActionButton(
    text: String,
    onClick: ()-> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick
    ) {
        Text(text=text)
    }

}