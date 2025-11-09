package com.example.slicespice.room_database.repository

import com.example.slicespice.room_database.model.Model

class CreateFun(private val romeData: RoomeData) {
    suspend fun upsertData(model: Model) {
        romeData.dao.upsertData(model)
    }

    suspend fun deleteData(model: Model) {
        romeData.dao.deleteData(model)
    }

    fun getAllData() = romeData.dao.getAllData()
}