package com.example.slicespice.application_navigations

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.slicespice.all_activitys.compact_activity.FilterItems
import com.example.slicespice.all_activitys.medium_activitys.MediumFilterItems
import com.example.slicespice.all_activitys.medium_activitys.Medium_HomeScreen
import com.example.slicespice.all_activitys.medium_activitys.Medium_LocaleInformation
import com.example.slicespice.all_activitys.medium_activitys.Medium_UserInformation
import com.example.slicespice.all_activitys.medium_activitys.Medium_add
import com.example.slicespice.all_activitys.medium_activitys.Medium_EditUserInformation
import com.example.slicespice.internal_data.Category
import com.example.slicespice.room_database.model.Model
import com.example.slicespice.room_database.viewmodel.MyViewModel

@Composable
fun Medium_ScreensNavigation(viewModel: MyViewModel, listOfNewItems: List<Model>) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "medium_home") {
        composable(route = "medium_home") {
            Medium_HomeScreen(navController, viewModel, listOfNewItems)
        }
        composable(route = "medium_add") {
            Medium_add(viewModel, navController)
        }
        composable(
            route = "medium_localeinformation/{itemIndex}", arguments = listOf(
                navArgument("itemIndex") {
                    type = NavType.IntType
                })
        ) { backStack ->
            val index = backStack.arguments?.getInt("itemIndex") ?: 0
            Medium_LocaleInformation(navController, index)
        }
        composable(
            route = "medium_userinformation/{itemIndex}",
            arguments = listOf(
                navArgument("itemIndex") {
                    type = NavType.IntType
                }
            )
        ) { backStack ->
            val item = backStack.arguments?.getInt("itemIndex") ?: 0
            Medium_UserInformation(navController, viewModel, item)
        }

        composable(
            route = "medium_edit/{itemIndex}",
            arguments = listOf(
                navArgument("itemIndex") { type = NavType.IntType }
            )
        ) { backStack ->
            val item = backStack.arguments?.getInt("itemIndex") ?: 0
            Medium_EditUserInformation(
                navController = navController,
                viewModel = viewModel,
                itemIndex = item
            )
        }
        composable(
            route = "medium_filter/{categoryName}/{displayName}",
        ) { backStack ->
            val categoryName = backStack.arguments?.getString("categoryName")
            val displayName = backStack.arguments?.getString("displayName") ?: ""
            val category = Category.valueOf(categoryName ?: Category.BREAKFAST.name)
            MediumFilterItems(navController, category, displayName)
        }
    }
}
