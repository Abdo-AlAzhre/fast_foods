package com.example.slicespice.all_activitys.compact_activity

import androidx.compose.runtime.Composable
import com.example.slicespice.application_navigations.ScreensNavigation
import com.example.slicespice.room_database.model.Model
import com.example.slicespice.room_database.viewmodel.MyViewModel

@Composable
public fun Compact_MainScreen(viewModel: MyViewModel, listOfNewItems: List<Model>) {
    ScreensNavigation(viewModel , listOfNewItems)
}