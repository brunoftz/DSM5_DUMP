package com.fatec.revisao

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fatec.revisao.ui.theme.RevisaoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            RevisaoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    var count by remember { mutableStateOf(0) }
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
//                        Text("Revisão")
//
//                        Text("Contador: $count")
//                        Button(
//                            onClick = {
//                                count++
//                            }
//                        ) {


                        Row {
                            Text(text = "Nome do animal: Bovino123")
                            Text(text = "Raça do bovino: Bovino123")
                        }

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    Column {
                        Text(text = "Nome do animal: Bovino123")
                        Text(text = "Raça do bovino: Bovino123")
                    }
                        Box(
                            modifier = Modifier
                                .background(Color.Red)
                                .padding(8.dp)


                        ) {
                            Text("Atenção", color = Color.White)
                        }

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(
                            "Meu Texto",
                            modifier = Modifier
                                .padding(10.dp)
                                .background(Color.Blue)
                                .fillMaxWidth(),
                            color = Color.White

                        )
                }







                }
                }
            }
        }
    }
//}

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
    RevisaoTheme {
        Greeting("Android")
    }
}