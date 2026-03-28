package br.edu.ifsp.scl.sdm.currencyconverter.model.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object CurrencyConverterApiClient {
    private const val BASE_URL = "https://api.getgeoapi.com/v2/currency/"
    const val API_KEY = "a574a6a8d9ae8b8bb9e0e8dd5464c15bb5c2241f"

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val service: CurrencyConverterApiService = retrofit.create(CurrencyConverterApiService::class.java)
}