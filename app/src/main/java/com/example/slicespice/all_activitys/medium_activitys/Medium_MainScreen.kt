package com.example.slicespice.all_activitys.medium_activitys

import androidx.compose.runtime.Composable
import com.example.slicespice.application_navigations.Medium_ScreensNavigation
import com.example.slicespice.room_database.model.Model
import com.example.slicespice.room_database.viewmodel.MyViewModel

@Composable
fun Medium_MainScreen(viewModel: MyViewModel, listOfNewItems: List<Model>) {
    Medium_ScreensNavigation(viewModel , listOfNewItems)

}