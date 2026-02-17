package com.sandra_marcos.appretrofitproductos.data.repository

import com.sandra_marcos.appretrofitproductos.data.model.Product
import com.sandra_marcos.appretrofitproductos.data.remote.RetrofitInstance

class ProductRepository {
    suspend fun getProducts(): List<Product> {
        val response = RetrofitInstance.api.getProducts()
        return response.results
    }
}