package com.example.cryptopricetracker.data.remote

import com.example.cryptopricetracker.data.model.Crypto
import retrofit2.http.GET
import retrofit2.http.Query
import java.util.Currency


interface ApiService {
    @GET("coins/market")
    suspend fun getCryptoList(
        @Query("vs_currency") currency: String = "usd"
    ): List<Crypto>
}

