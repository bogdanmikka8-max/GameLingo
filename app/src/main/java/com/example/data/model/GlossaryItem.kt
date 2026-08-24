package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "gaming_glossary")
data class GlossaryItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val term: String,
    val abbreviation: String = "",
    val category: String, // e.g., "Механики и Бой", "Характеристики (Stats)", "Экономика и Гача", "Сленг и Чат"
    val definitionEn: String,
    val definitionRu: String,
    val gameExample: String,
    val isFavorite: Boolean = false,
    val isCustom: Boolean = false
)
