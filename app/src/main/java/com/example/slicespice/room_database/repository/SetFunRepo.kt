package com.example.slicespice.room_database.repository

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.slicespice.room_database.model.Model
import kotlinx.coroutines.flow.Flow

@Dao
interface SetFunRepo {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertData(model: Model)

    @Delete
    suspend fun deleteData(model: Model)

    @Query("SELECT* FROM all_data")
    fun getAllData(): Flow<List<Model>>
}