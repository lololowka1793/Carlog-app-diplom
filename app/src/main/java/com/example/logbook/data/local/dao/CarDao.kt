package com.example.logbook.data.local.dao

import androidx.room.*
import com.example.logbook.data.local.entity.CarEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CarDao {

    @Query("SELECT * FROM cars ORDER BY name ASC")
    fun observeAll(): Flow<List<CarEntity>>

    @Query("SELECT * FROM cars WHERE id = :id")
    fun observeById(id: String): Flow<CarEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: CarEntity)

    @Query("DELETE FROM cars WHERE id = :id")
    suspend fun deleteById(id: String)
}
