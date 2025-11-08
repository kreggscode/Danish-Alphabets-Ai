package com.kreggscode.danishalphabets.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.kreggscode.danishalphabets.data.database.entities.ChatMessageEntity

@Database(
    entities = [ChatMessageEntity::class],
    version = 1,
    exportSchema = false
)
abstract class DanishDatabase : RoomDatabase() {
    abstract fun chatDao(): ChatDao
    
    companion object {
        @Volatile
        private var INSTANCE: DanishDatabase? = null
        
        fun getDatabase(context: Context): DanishDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DanishDatabase::class.java,
                    "danish_alphabets_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
