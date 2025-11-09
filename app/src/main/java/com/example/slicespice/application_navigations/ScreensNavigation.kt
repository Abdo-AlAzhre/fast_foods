package com.example.slicespice.application_navigations

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.slicespice.all_activitys.compact_activity.AddScreen
import com.example.slicespice.all_activitys.compact_activity.EditUserInformation
import com.example.slicespice.all_activitys.compact_activity.FilterInformation
import com.example.slicespice.all_activitys.compact_activity.FilterItems
import com.example.slicespice.all_activitys.compact_activity.LocaleInformation
import com.example.slicespice.all_activitys.compact_activity.HomeScreen
import com.example.slicespice.all_activitys.compact_activity.UserInformation
import com.example.slicespice.internal_data.Category
import com.example.slicespice.room_database.model.Model
import com.example.slicespice.room_database.viewmodel.MyViewModel

@Composable

public fun ScreensNavigation(viewModel: MyViewModel, listOfNewItems: List<Model>) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {

        composable(route = "home") {
            HomeScreen(navController, viewModel, listOfNewItems)
        }
        composable(route = "add") {
            AddScreen(navController, viewModel)
        }
        composable(
            route = "LocaleInformation/{itemIndex}",
            arguments = listOf(
                navArgument("itemIndex") { type = NavType.IntType })
        ) { backStack ->
            val index = backStack.arguments?.getInt("itemIndex") ?: 0
            LocaleInformation(navController, viewModel, itemIndex = index)
        }
        composable(
            route = "user_info/{itemIndex}", arguments = listOf(
                navArgument("itemIndex") { type = NavType.IntType })
        ) { backStack ->
            val index = backStack.arguments?.getInt("itemIndex") ?: 0
            UserInformation(
                navController = navController, itemIndex = index, viewModel = viewModel
            )
        }
        composable(
            route = "edit/{itemIndex}",
            arguments = listOf(
                navArgument("itemIndex") { type = NavType.IntType }
            )) { backStack ->
            val index = (backStack.arguments?.getInt("itemIndex") ?: 0).also {
                EditUserInformation(
                    navController = navController, itemIndex = it, viewModel = viewModel
                )
            }
        }

        composable(
            route = "filter/{categoryName}/{displayName}",
        ) { backStack ->
            val categoryName = backStack.arguments?.getString("categoryName")
            val displayName = backStack.arguments?.getString("displayName") ?: ""
            val category = Category.valueOf(categoryName ?: Category.BREAKFAST.name)
            FilterItems(navController, category, displayName)
        }

        composable(
            route = "filterInformation/{title}/{image}/{tools}/{theMethod}",
            arguments = listOf(
                navArgument(name = "title") { type = NavType.IntType },
                navArgument(name = "image") { type = NavType.IntType },
                navArgument(name = "tools") { type = NavType.IntType },
                navArgument(name = "theMethod") { type = NavType.IntType },
            )
        ) { backStack ->
            val title = backStack.arguments?.getInt("title") ?: 0
            val image = backStack.arguments?.getInt("image") ?: 0
            val tools = backStack.arguments?.getInt("tools") ?: 0
            val theMethod = backStack.arguments?.getInt("theMethod") ?: 0
            FilterInformation(
                navController = navController,
                title,
                image,
                tools,
                theMethod,
            )

        }

    }
}