package com.fatec.calculadora.ui.navigation

import androidx.compose.runtime.Composable

import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.Modifier

object Routes{
    const val CALCULATOR = "calculator"
    const val RESULT = "result"

    const val ARG_RESULT = "result"

    const val RESULT_COMPLETO = "$RESULT/{$ARG_RESULT}"

    fun buildResultRoute(result: Double): String {
        return "$RESULT/$result"
    }
}


@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    navHost(
        navController = navController,
        startDest
    )

}