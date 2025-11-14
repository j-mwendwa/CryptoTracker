package com.example.cryptopricetracker.data.repo

import com.example.cryptopricetracker.data.model.Crypto
import com.example.cryptopricetracker.data.remote.RetrofitInstance

class CryptoRepo {
    suspend fun getCoin(): List<Crypto>{
        return RetrofitInstance.api.getCryptoList()
    }
}