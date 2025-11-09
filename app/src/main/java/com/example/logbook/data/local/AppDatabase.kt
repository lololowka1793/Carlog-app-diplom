package com.example.logbook.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.logbook.data.local.dao.CarDao
import com.example.logbook.data.local.entity.CarEntity

@Database(
    entities = [CarEntity::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun carDao(): CarDao
}
