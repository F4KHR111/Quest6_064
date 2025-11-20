package com.example.navigasidata.viewmodel

import androidx.lifecycle.ViewModel
import com.example.navigasidata.model.Siswa
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class SiswaViewModel : ViewModel() {
    private val _stateUI = MutableStateFlow(Siswa())
    val stateUI: StateFlow<Siswa> = _stateUI.asStateFlow()
    
}