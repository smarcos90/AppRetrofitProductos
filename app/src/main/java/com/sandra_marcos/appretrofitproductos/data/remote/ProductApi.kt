package com.sandra_marcos.appretrofitproductos.data.remote

import com.sandra_marcos.appretrofitproductos.data.model.ProductResponse
import retrofit2.http.GET

interface ProductApi {
    @GET("api/products")
    suspend fun getProducts(): ProductResponse
}