package com.fatec.composeintro.lazy

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fatec.composeintro.ui.theme.ComposeintroTheme

@Composable
fun lazyRowComponent (modifier: Modifier = Modifier

){
    val userList = listOf(
        User(name="Bruno",21),
        User(name="Mauricio",21),
        User(name="Ruth",21),
        User(name="Isa",21),
        )

    LazyRow {
        items(userList){ user ->
            Text("O nome do user é: ${user.name}")
            Text("A idade do user é: ${user.age}")
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LazyRowComponentPreview () {
    ComposeintroTheme {
        lazyRowComponent()
    }

}