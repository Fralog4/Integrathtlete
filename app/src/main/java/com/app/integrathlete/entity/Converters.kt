package com.app.integrathlete.entity

import androidx.room.TypeConverter
import com.app.integrathlete.model.Form
import com.app.integrathlete.model.Product
import com.app.integrathlete.model.Study
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

/**
 * Type converters per Room Database
 * Converte liste complesse in JSON string per storage
 */
class Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromFormList(value: List<Form>): String {
        return gson.toJson(value)
    }

    @TypeConverter
    fun toFormList(value: String): List<Form> {
        val listType = object : TypeToken<List<Form>>() {}.type
        return gson.fromJson(value, listType)
    }

    @TypeConverter
    fun fromStudyList(value: List<Study>): String {
        return gson.toJson(value)
    }

    @TypeConverter
    fun toStudyList(value: String): List<Study> {
        val listType = object : TypeToken<List<Study>>() {}.type
        return gson.fromJson(value, listType)
    }

    @TypeConverter
    fun fromProductList(value: List<Product>): String {
        return gson.toJson(value)
    }

    @TypeConverter
    fun toProductList(value: String): List<Product> {
        val listType = object : TypeToken<List<Product>>() {}.type
        return gson.fromJson(value, listType)
    }

    @TypeConverter
    fun fromStringList(value: List<String>): String {
        return gson.toJson(value)
    }

    @TypeConverter
    fun toStringList(value: String): List<String> {
        val listType = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(value, listType)
    }
}
