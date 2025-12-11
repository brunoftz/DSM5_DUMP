package com.fatec.revisao_exemplo1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.fatec.revisao_exemplo1.ui.theme.Revisao_Exemplo1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Revisao_Exemplo1Theme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = {Text("Gerenciador de bovinos")},
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = if (hasAlert) Color(0xFFEF5350) else MaterialTheme.colorScheme.primary
                            )
                        )
                    }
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
    Revisao_Exemplo1Theme {
        Greeting("Android")
    }
}