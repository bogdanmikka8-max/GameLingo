package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.GlossaryItem
import kotlinx.coroutines.flow.Flow

@Dao
interface GlossaryDao {
    @Query("SELECT * FROM gaming_glossary ORDER BY term ASC")
    fun getAllGlossary(): Flow<List<GlossaryItem>>

    @Query("SELECT * FROM gaming_glossary WHERE category = :category ORDER BY term ASC")
    fun getByCategory(category: String): Flow<List<GlossaryItem>>

    @Query("SELECT * FROM gaming_glossary WHERE isFavorite = 1 ORDER BY term ASC")
    fun getFavorites(): Flow<List<GlossaryItem>>

    @Query("SELECT * FROM gaming_glossary WHERE term LIKE '%' || :query || '%' OR abbreviation LIKE '%' || :query || '%' OR definitionRu LIKE '%' || :query || '%' OR definitionEn LIKE '%' || :query || '%' ORDER BY term ASC")
    fun searchGlossary(query: String): Flow<List<GlossaryItem>>

    @Query("SELECT COUNT(*) FROM gaming_glossary")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: GlossaryItem): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<GlossaryItem>)

    @Query("UPDATE gaming_glossary SET isFavorite = NOT isFavorite WHERE id = :id")
    suspend fun toggleFavorite(id: Long)

    @Query("DELETE FROM gaming_glossary WHERE id = :id")
    suspend fun deleteById(id: Long)
}
