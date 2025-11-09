package com.example.slicespice.room_database.viewmodel

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.slicespice.room_database.model.Model
import com.example.slicespice.room_database.repository.CreateFun
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

class MyViewModel(private val createFun: CreateFun) : ViewModel() {
    //    for save images form storage:
    suspend fun saveImageToInternalStorage(context: Context, uri: Uri): String {
        return withContext(Dispatchers.IO) {
            val inputStream = context.contentResolver.openInputStream(uri)
            val fileName = "image_${System.currentTimeMillis()}.jpg"
            val file = File(context.filesDir, fileName)
            val outputStream = FileOutputStream(file)
            inputStream?.copyTo(outputStream)
            inputStream?.close()
            outputStream.close()
            file.absolutePath
        }
    }

    //    to add new data || and to edit Data
    fun upsertData(model: Model) = viewModelScope.launch {
        createFun.upsertData(model)
    }

    //    to delete data
    fun deleteData(model: Model) = viewModelScope.launch {
        createFun.deleteData(model)
    }

    //to get all data
    fun getAllData() = createFun.getAllData().asLiveData(viewModelScope.coroutineContext)
}