package com.app.integrathlete.network

import com.app.integrathlete.model.Form
import com.app.integrathlete.model.Product
import com.app.integrathlete.model.Study

/**
 * Data Transfer Object per integratori dal backend
 * Struttura identica al model per semplicità
 */
data class SupplementDto(
    val id: Int,
    val name: String,
    val imageUrl: String = "",
    val forms: List<Form>,
    val sports: List<String>,
    val description: String,
    val studies: List<Study>,
    val products: List<Product>
)

/**
 * DTO per prodotti real-time dal backend
 */
data class ProductDto(
    val brand: String,
    val form: String,
    val price: Double,
    val link: String
)
