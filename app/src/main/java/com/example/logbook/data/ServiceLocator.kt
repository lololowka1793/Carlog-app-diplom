package com.example.logbook.data

import android.content.Context
import androidx.room.Room
import com.example.logbook.data.local.AppDatabase

object ServiceLocator {
    @Volatile private var db: AppDatabase? = null

    fun database(context: Context): AppDatabase {
        return db ?: synchronized(this) {
            db ?: Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "logbook.db"
            ).build().also { db = it }
        }
    }
}
