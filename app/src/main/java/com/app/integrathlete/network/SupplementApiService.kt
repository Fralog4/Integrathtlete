package com.app.integrathlete.network

import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Retrofit API Service per comunicazione con backend
 * Base URL configurato in NetworkModule
 */
interface SupplementApiService {
    
    /**
     * Recupera lista completa integratori dal backend
     * Endpoint: GET /supplements
     */
    @GET("/supplements")
    suspend fun getSupplements(): List<SupplementDto>
    
    /**
     * Recupera prodotti real-time per un integratore specifico
     * Endpoint: GET /supplements/{id}/products
     */
    @GET("/supplements/{id}/products")
    suspend fun getProducts(@Path("id") supplementId: Int): List<ProductDto>
}
