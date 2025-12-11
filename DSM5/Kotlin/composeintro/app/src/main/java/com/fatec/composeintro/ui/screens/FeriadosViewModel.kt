package com.fatec.composeintro.ui.screens

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class FeriadosViewModel: ViewModel() {

    private val repository = FeriadoRepository()

    private val _uiState = MutableStateFlow<FeriadosScreenState>(FeriadoScreenState.Idle)


}