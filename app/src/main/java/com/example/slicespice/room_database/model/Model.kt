package com.example.slicespice.room_database.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "all_data")
data class Model(
    var title: String,
    var tools: String,
    var method: String,
    var imagePath: String="",
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0
)
