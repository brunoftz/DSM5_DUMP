package com.fatec.composeintro.Ex02

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fatec.composeintro.ui.theme.ComposeintroTheme

@Composable
fun ToListScreen(modifier: Modifier = Modifier) {
    var tasks by remember { mutableStateOf(listOf<String>()) }

    var newTask by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        OutlinedTextField(
            value = newTask,
            onValueChange = {newTask = it},
            label = { Text("Digite nova tarefa") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("Teste")

        Button (onClick ={
            if(newTask.isNotBlank()){
                tasks = tasks + newTask
                newTask = ""
                println(tasks)
            }
        }) { Text ("Adicionar nova task")}

        Spacer(modifier.height(16.dp))

        Column(
            modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            tasks.forEach(){ taskItem ->
                Card (modifier.fillMaxWidth()) {
                    Row (modifier.padding(16.dp)){
                        Text("Item:")
                        Text(taskItem)
                    }

                }

            }
        }
    }
}
@Preview(showBackground = true)
@Composable
private fun ToListScreenPreview() {
    ComposeintroTheme {
        ToListScreen() }
}