package com.example.slicespice.all_activitys

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.slicespice.all_activitys.compact_activity.Compact_MainScreen
import com.example.slicespice.all_activitys.medium_activitys.Medium_MainScreen
import com.example.slicespice.room_database.model.Model
import com.example.slicespice.room_database.repository.CreateFun
import com.example.slicespice.room_database.repository.RoomeData
import com.example.slicespice.room_database.viewmodel.MyViewModel
import com.example.slicespice.ui.theme.SliceSpiceTheme
import com.example.slicespice.window_information.RememberWindowInfo
import com.example.slicespice.window_information.WindowInfo

class MainActivity : ComponentActivity() {
    private val dbOfAllData by lazy {
        Room.databaseBuilder(
            applicationContext, RoomeData::class.java, name = "data_base"
        ).build()
    }
    private val viewModel by viewModels<MyViewModel>(
        factoryProducer = {
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return MyViewModel(CreateFun(dbOfAllData)) as T
                }
            }
        })

    @SuppressLint("RememberReturnType")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {

                SliceSpiceTheme {
                    var listOfNewItems by remember {
                        mutableStateOf(listOf<Model>())
                    }
                    viewModel.getAllData().observe(this) {
                        listOfNewItems = it
                    }
                    val windowInfo = RememberWindowInfo()

                    if (windowInfo.screenWidthInfo is WindowInfo.WindowType.Compact) {
                        Compact_MainScreen(viewModel, listOfNewItems)
                    } else {
                        Medium_MainScreen(viewModel, listOfNewItems)
                    }
                }

            }

        }
    }
}