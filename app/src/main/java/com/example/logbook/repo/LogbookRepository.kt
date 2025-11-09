package com.example.logbook.repo

import android.content.Context
import com.example.logbook.data.ServiceLocator
import com.example.logbook.data.local.entity.CarEntity
import kotlinx.coroutines.flow.Flow

class LogbookRepository(private val context: Context) {

    private val carDao = ServiceLocator.database(context).carDao()

    fun observeCars(): Flow<List<CarEntity>> = carDao.observeAll()

    fun observeCar(id: String) = carDao.observeById(id)

    suspend fun upsertCar(entity: CarEntity) = carDao.upsert(entity)

    suspend fun deleteCar(id: String) = carDao.deleteById(id)
}
