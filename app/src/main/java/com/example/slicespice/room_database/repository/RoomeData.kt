package com.example.slicespice.room_database.repository

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.slicespice.room_database.model.Model

@Database(entities = [Model::class], version = 1)
abstract class RoomeData : RoomDatabase() {
    abstract val dao: SetFunRepo
}