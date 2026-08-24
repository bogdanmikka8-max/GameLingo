package com.example.data.repository

import com.example.data.local.GlossaryDao
import com.example.data.local.TranslationDao
import com.example.data.model.GlossaryItem
import com.example.data.model.TranslationRecord
import com.example.engine.GamingDictionary
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class GameLingoRepository(
    private val translationDao: TranslationDao,
    private val glossaryDao: GlossaryDao
) {
    val allTranslations: Flow<List<TranslationRecord>> = translationDao.getAllTranslations()
    val recentTranslations: Flow<List<TranslationRecord>> = translationDao.getRecentTranslations(5)
    val favoriteTranslations: Flow<List<TranslationRecord>> = translationDao.getFavoriteTranslations()

    val allGlossary: Flow<List<GlossaryItem>> = glossaryDao.getAllGlossary()
    val favoriteGlossary: Flow<List<GlossaryItem>> = glossaryDao.getFavorites()

    fun getGlossaryByCategory(category: String): Flow<List<GlossaryItem>> =
        glossaryDao.getByCategory(category)

    fun searchGlossary(query: String): Flow<List<GlossaryItem>> =
        glossaryDao.searchGlossary(query)

    suspend fun saveTranslation(record: TranslationRecord): Long =
        translationDao.insertTranslation(record)

    suspend fun toggleTranslationFavorite(id: Long) =
        translationDao.toggleFavorite(id)

    suspend fun deleteTranslation(id: Long) =
        translationDao.deleteById(id)

    suspend fun clearHistory() =
        translationDao.clearAll()

    suspend fun addGlossaryItem(item: GlossaryItem): Long =
        glossaryDao.insert(item)

    suspend fun toggleGlossaryFavorite(id: Long) =
        glossaryDao.toggleFavorite(id)

    suspend fun deleteGlossaryItem(id: Long) =
        glossaryDao.deleteById(id)

    suspend fun ensureGlossaryPopulated() {
        if (glossaryDao.getCount() == 0) {
            glossaryDao.insertAll(GamingDictionary.defaultGlossaryItems)
        }
    }
}
