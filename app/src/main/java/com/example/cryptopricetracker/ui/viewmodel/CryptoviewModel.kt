package com.example.cryptopricetracker.ui.viewmodel

import com.example.cryptopricetracker.data.model.Crypto
import com.example.cryptopricetracker.data.remote.RetrofitInstance

class CryptoviewModel {
    suspend fun getCryptos(): List<Crypto> {
        return RetrofitInstance.api.getCryptoList()
    }
}