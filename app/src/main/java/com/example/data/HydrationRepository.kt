package com.example.data

import kotlinx.coroutines.flow.Flow

class HydrationRepository(private val hydrationDao: HydrationDao) {
    val allRecords: Flow<List<HydrationRecord>> = hydrationDao.getAllRecords()

    suspend fun insert(record: HydrationRecord) {
        hydrationDao.insertRecord(record)
    }

    suspend fun clearAll() {
        hydrationDao.clearAllRecords()
    }
}
