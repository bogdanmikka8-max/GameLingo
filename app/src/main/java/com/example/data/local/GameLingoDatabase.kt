package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.model.GlossaryItem
import com.example.data.model.TranslationRecord
import com.example.engine.GamingDictionary
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [TranslationRecord::class, GlossaryItem::class],
    version = 1,
    exportSchema = false
)
abstract class GameLingoDatabase : RoomDatabase() {
    abstract fun translationDao(): TranslationDao
    abstract fun glossaryDao(): GlossaryDao

    companion object {
        @Volatile
        private var INSTANCE: GameLingoDatabase? = null

        fun getDatabase(context: Context): GameLingoDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    GameLingoDatabase::class.java,
                    "gamelingo_database"
                )
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            // Prepopulate default gaming glossary
                            CoroutineScope(Dispatchers.IO).launch {
                                val database = getDatabase(context)
                                database.glossaryDao().insertAll(GamingDictionary.defaultGlossaryItems)
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
