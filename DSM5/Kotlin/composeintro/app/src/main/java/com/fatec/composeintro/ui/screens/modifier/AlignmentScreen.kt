package com.fatec.composeintro.ui.screens.modifier

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fatec.composeintro.ui.theme.ComposeintroTheme

@Composable
fun AlignmentScreen(modifier: Modifier = Modifier) {
    Column (
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(Color.Gray)
    ){
        Row (
            modifier = Modifier
                .background(Color.DarkGray)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ){
            Text("Item 01", modifier = Modifier.size(50.dp), color = Color.Red)
            Text("Item 02",  modifier = Modifier.size(50.dp), color = Color.Cyan)
            Text("Item 03",  modifier = Modifier.size(50.dp), color = Color.Green)
        }

        Column (
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.Center
        ){
            Text("Item 01", modifier = Modifier.size(50.dp).background(Color.Red))
            Text("Item 02",  modifier = Modifier.size(50.dp).background(Color.Red))
            Text("Item 03",  modifier = Modifier.size(50.dp).background(Color.Red))
        }
    }
}

@Preview
@Composable
private fun AlignmentScreenPrev() {
    ComposeintroTheme {
        AlignmentScreen()
    }
}