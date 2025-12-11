package com.example.testeYuri2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.testeYuri2.model.Calculadora
import com.example.testeYuri2.model.Pessoa
import com.example.testeYuri2.ui.components.Resultado
import com.example.testeYuri2.ui.theme.TesteYuri2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TesteYuri2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

//                   Resultado(
////                        text = "Teste resultado",
//                        modifier = Modifier.padding(innerPadding)
//                    )




                    val pessoa = Pessoa("Bruno",25)
                    val pessoa2 = Pessoa(idade = 25, nome = "Yuri")

                    pessoa.Atirar(12.00)
                    pessoa
                    pessoa.fazerAniversario()


                    var n1 = 4
                    var n2 = 2

//                    var Calc = Calculadora()
//
//                    var resultado = (Calc.somar(4,2)) + (Calc.subtrair(4,2)) + (Calc.dividir(4,2)) + (Calc.multiplicar(4,2))
//
//                    Calculos(resultado, modifier = Modifier.padding(innerPadding))

//                    val idades = mapOf("João" to 30, "Maria" to 25)

                    val numeros = setOf(1,2,3,4,5,6,7,8,9,10)
                    val pares = numeros.filter {it % 2 == 0}
                    val result = pares.map { it * 2}
                    result.forEach(){
                        println("$it \n")
                    }

                }
            }
        }
    }
}



@Composable
fun Calculos(text: String, modifier: Modifier = Modifier){
    Text(
        text = text,
        modifier = modifier

    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TesteYuri2Theme {
//        Greeting("Android")
    }
}