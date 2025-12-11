package com.fatec.composeintro.ui.screens.modifier

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.fatec.composeintro.ui.components.modifier.ClickableText
import com.fatec.composeintro.ui.components.modifier.StyledBox
import com.fatec.composeintro.ui.components.modifier.StyledText
import com.fatec.composeintro.ui.theme.ComposeintroTheme

@Composable
fun ModifierScreen(modifier: Modifier = Modifier) {
    StyledText()
    StyledBox()
    ClickableText()
    
}

@Preview
@Composable
private fun ModifierScreenPreview() {
    ComposeintroTheme {
        ModifierScreen()
    }
    
}