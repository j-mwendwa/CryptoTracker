package com.example.cryptopricetracker.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cryptopricetracker.data.model.Crypto
import com.example.cryptopricetracker.data.remote.RetrofitInstance
import com.example.cryptopricetracker.data.repo.CryptoRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class CryptoviewModel : ViewModel(){

    private val repository = CryptoRepo()
    private val _loading = MutableStateFlow(true)
    val loading = _loading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _cryptoState = MutableStateFlow<List<Crypto>>(emptyList())
    val cryptoState= _cryptoState.asStateFlow()

    init {
        loadCryptos()
    }

    fun loadCryptos(){
        viewModelScope.launch {
            try {
                _loading.value =true
                val data = repository.getCoin()
                _cryptoState.value =data
            }catch (e: Exception){
                _error.value ="Failed to load crypto"
            }finally {
                _loading.value =false
            }
        }
    }
}
