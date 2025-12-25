package com.app.integrathlete.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.app.integrathlete.model.Form
import com.app.integrathlete.model.Product
import com.app.integrathlete.model.Study

/**
 * Room Entity per persistere integratori localmente
 * Rappresenta la tabella "supplements" nel database
 */
@Entity(tableName = "supplements")
data class SupplementEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val imageUrl: String,
    val forms: List<Form>,
    val sports: List<String>,
    val description: String,
    val studies: List<Study>,
    val products: List<Product>,
    val isFavorite: Boolean = false
)
