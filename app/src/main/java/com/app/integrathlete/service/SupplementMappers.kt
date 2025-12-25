package com.app.integrathlete.service

import com.app.integrathlete.entity.SupplementEntity
import com.app.integrathlete.model.Product
import com.app.integrathlete.model.Supplement
import com.app.integrathlete.network.ProductDto
import com.app.integrathlete.network.SupplementDto

/**
 * Extension functions per conversione tra layer architetturali
 */

/**
 * Converte SupplementEntity (Database) → Supplement (UI Model)
 */
fun SupplementEntity.toModel(): Supplement {
    return Supplement(
        id = this.id,
        name = this.name,
        imageUrl = this.imageUrl,
        forms = this.forms,
        sports = this.sports,
        description = this.description,
        studies = this.studies,
        products = this.products,
        isFavorite = this.isFavorite
    )
}

/**
 * Converte SupplementDto (Network) → SupplementEntity (Database)
 */
fun SupplementDto.toEntity(): SupplementEntity {
    return SupplementEntity(
        id = this.id,
        name = this.name,
        imageUrl = this.imageUrl,
        forms = this.forms,
        sports = this.sports,
        description = this.description,
        studies = this.studies,
        products = this.products,
        isFavorite = false // Default non favorito quando arriva dal backend
    )
}

/**
 * Converte ProductDto (Network) → Product (Model)
 */
fun ProductDto.toModel(): Product {
    return Product(
        brand = this.brand,
        form = this.form,
        price = this.price,
        link = this.link
    )
}
