package com.example.slicespice.all_activitys.compact_activity

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Divider
import androidx.compose.material3.DockedSearchBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.AbsoluteAlignment
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import com.example.slicespice.internal_data.Category
import com.example.slicespice.internal_data.collectItems
import com.example.slicespice.internal_data.listOfAll
import com.example.slicespice.internal_data.listOfRow
import com.example.slicespice.room_database.model.Model
import com.example.slicespice.room_database.viewmodel.MyViewModel
import com.example.slicespice.ui.theme.arabic_reemkufi_bold
import com.example.slicespice.ui.theme.blue
import com.example.slicespice.ui.theme.cairo_bold
import com.example.slicespice.ui.theme.cairo_medium
import com.example.slicespice.ui.theme.libertinus_serif_bold
import com.example.slicespice.ui.theme.red
import com.example.slicespice.ui.theme.sky_blue
import kotlinx.coroutines.launch
import java.io.File


@Composable
fun HomeScreen(
    navController: NavHostController,
    viewModel: MyViewModel,
    listOfNewItems: List<Model>
) {
    HomeBuilding(navController, listOfNewItems, viewModel)
}

@Composable
private fun HomeBuilding(
    navController: NavHostController,
    listOfNewItems: List<Model>,
    viewModel: MyViewModel
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var selectedItem by rememberSaveable { mutableStateOf("الفطار") }
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = "القائمة",
                    fontFamily = cairo_bold,
                    modifier = Modifier.padding(18.dp),
                )
                collectItems.forEach { item ->
                    NavigationDrawerItem(
                        label = { Text(text = item, fontFamily = cairo_medium) },
                        selected = item == selectedItem,
                        onClick = {
                            val route = when (item) {
                                "الفطار" -> "filter/${Category.BREAKFAST.name}/الفطار"
                                "اسماك" -> "filter/${Category.FISH.name}/اسماك"
                                "لحوم" -> "filter/${Category.MEAT.name}/لحوم"
                                "خضار" -> "filter/${Category.VEGETABLES.name}/خضار"
                                "معجنات" -> "filter/${Category.PASTRY.name}/معجنات"
                                else -> "home"
                            }
                            navController.navigate(route)
                            scope.launch { drawerState.close() }
                        },
                        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                    )
                }
            }
        }
    ) {

        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .systemBarsPadding(),
            topBar = {
                TopBar() {
                    scope.launch { drawerState.open() }
                }
            },
            bottomBar = {
                BottomBar(navController)
            },
        ) { inerpadding ->
            HomeBody(
                modifier = Modifier.padding(inerpadding),
                navController,
                listOfNewItems,
                viewModel
            )
        }
    }
}

@Composable
private fun TopBar(onTheClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(top = 10.dp, bottom = 8.dp)
                .shadow(
                    elevation = 0.50.dp,
                    ambientColor = red,
                    spotColor = blue,
                    shape = RoundedCornerShape(50.dp)
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,

            ) {

            Text(
                modifier = Modifier.padding(6.dp),
                text = "طبخة من غير لبخة",
                fontFamily = arabic_reemkufi_bold,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                letterSpacing = 6.sp
            )
        }

        IconButton(
            onClick = {
                onTheClick()
            }
        ) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "menu"
            )
        }

    }

}

@Composable
private fun HomeBody(
    modifier: Modifier,
    navController: NavHostController,
    listOfUserItems: List<Model>,
    viewModel: MyViewModel
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .systemBarsPadding()
            .navigationBarsPadding()
            .padding(4.dp)
            .shadow(
                elevation = 2.dp,
                clip = true,
                spotColor = blue,
                shape = RoundedCornerShape(
                    topStart = 8.dp,
                    topEnd = 8.dp,
                    bottomStart = 2.dp,
                    bottomEnd = 2.dp
                )
            ),

        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        TheSearchBar(navController = navController)
//        LIST OF SOME LOCALE ITEMS :
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 4.dp)
        ) {
            itemsIndexed(listOfRow) { index, item ->
                Column(
                    modifier = Modifier
                        .padding(horizontal = 8.dp)
                        .clickable {
                            navController.navigate("LocaleInformation/$index")
                        },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Image(
                        modifier = Modifier
                            .size(100.dp)
                            .clip(RoundedCornerShape(20.dp)),
                        painter = painterResource(id = item.image),
                        contentDescription = null,
                        contentScale = ContentScale.Crop
                    )
                    Column(
                        modifier = Modifier.width(100.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            modifier = Modifier.padding(top = 2.dp, end = 2.dp, start = 2.dp),
                            text = stringResource(item.title),
                            fontFamily = libertinus_serif_bold,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(580.dp)
                .padding(horizontal = 6.dp, vertical = 4.dp)
        ) {
//            LIST OF ALL LOCALE ITEMS:
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
            ) {
                itemsIndexed(listOfAll) { index, item ->
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 1.dp, vertical = 8.dp)
                            .clickable {
                                navController.navigate("LocaleInformation/$index")
                            }
                            .shadow(elevation = 1.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        Image(
                            modifier = Modifier
                                .size(90.dp)
                                .padding(top = 4.dp, bottom = 4.dp, start = 1.dp)
                                .clip(RoundedCornerShape(topEnd = 20.dp, bottomEnd = 20.dp)),
                            painter = painterResource(id = item.image),
                            contentDescription = null,
                            contentScale = ContentScale.Crop
                        )
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 5.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = stringResource(item.title),
                                    modifier = Modifier.padding(),
                                    maxLines = 2,
                                    fontFamily = libertinus_serif_bold,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                    }
                }
            }
            Divider(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(2.dp)
            )
//            USER ITEMS :
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
            ) {
                itemsIndexed(listOfUserItems) { index, item ->
                    var isThereIsImage = remember {
                        mutableStateOf(item.imagePath.isNotEmpty())
                    }
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 4.dp, vertical = 8.dp)
                            .height(90.dp)
                            .fillMaxWidth()
                            .shadow(
                                elevation = 1.dp
                            )
                            .clickable {
                                navController.navigate("user_info/$index")
                            },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        if (isThereIsImage.value) {
                            Image(
                                modifier = Modifier
                                    .size(90.dp)
                                    .padding(top = 4.dp, bottom = 4.dp, start = 1.dp)
                                    .clip(RoundedCornerShape(topEnd = 20.dp, bottomEnd = 20.dp)),
                                painter = rememberAsyncImagePainter(File(item.imagePath)),
                                contentDescription = null,
                                contentScale = ContentScale.Crop
                            )
                        }
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {

                            Column(
                                modifier = Modifier.width(100.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = item.title,
                                    modifier = Modifier.padding(horizontal = 10.dp),
                                    maxLines = 2,
                                    fontFamily = libertinus_serif_bold,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                    }

                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TheSearchBar(navController: NavHostController) {

    var searchText by rememberSaveable {
        mutableStateOf("")
    }
    var active by rememberSaveable {
        mutableStateOf(false)
    }
    val context = LocalContext.current

    val filteredList by remember(searchText) {
        derivedStateOf {
            if (searchText.isEmpty()) emptyList()
            else listOfAll.filter { item ->
                val titleString = context.getString(item.title)
                titleString.contains(searchText, ignoreCase = true)
            }
        }
    }

    DockedSearchBar(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 12.dp),
        query = searchText,
        onQueryChange = { searchText = it },
        onSearch = { active = false },
        active = active,
        onActiveChange = { active = it },
        placeholder = { Text("Search...") },
        trailingIcon = {
            if (active) {
                IconButton(onClick = {
                    active = false
                    searchText = ""
                }
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "close"
                    )
                }
            }
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "search"
            )
        }
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            itemsIndexed(filteredList) { index, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                        .padding(horizontal = 6.dp)
                        .clickable {
                            navController.navigate("LocaleInformation/$index")
                        },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier
                            .weight(2f)
                            .padding(horizontal = 8.dp),
                        horizontalAlignment = AbsoluteAlignment.Right,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = context.getString(item.title),
                            fontFamily = cairo_medium
                        )
                    }
                    Image(
                        modifier = Modifier
                            .size(50.dp)
                            .shadow(
                                elevation = 0.1.dp,
                                shape = RoundedCornerShape(20.dp)
                            ),
                        painter = painterResource(item.image),
                        contentDescription = "",
                        contentScale = ContentScale.Crop,

                        )
                }
            }
        }

    }

}

@Composable
private fun BottomBar(navController: NavHostController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        IconButton(
            modifier = Modifier.shadow(
                elevation = 1.dp,
                ambientColor = red,
                spotColor = sky_blue,
                clip = true,
                shape = RoundedCornerShape(8.dp)
            ),
            onClick = {
                navController.navigate("add") {
                    popUpTo("home") {

                    }
                }
            }
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "add"
            )
        }
    }
}

