package com.example.slicespice.all_activitys.medium_activitys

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Divider
import androidx.compose.material3.DockedSearchBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import com.example.slicespice.R
import com.example.slicespice.internal_data.Category
import com.example.slicespice.internal_data.collectItems
import com.example.slicespice.internal_data.listOfAll
import com.example.slicespice.internal_data.listOfRow
import com.example.slicespice.room_database.model.Model
import com.example.slicespice.room_database.viewmodel.MyViewModel
import com.example.slicespice.ui.theme.PlayfairDisplay_Italic
import com.example.slicespice.ui.theme.arabic_lateef_bold
import com.example.slicespice.ui.theme.arabic_reemkufi_bold
import com.example.slicespice.ui.theme.black
import com.example.slicespice.ui.theme.blue
import com.example.slicespice.ui.theme.cairo_bold
import com.example.slicespice.ui.theme.cairo_medium
import com.example.slicespice.ui.theme.libertinus_serif_bold
import com.example.slicespice.ui.theme.libertinus_serif_italic
import com.example.slicespice.ui.theme.red
import com.example.slicespice.ui.theme.sky_blue
import kotlinx.coroutines.launch
import java.io.File

@Composable
fun Medium_HomeScreen(
    navController: NavHostController,
    viewModel: MyViewModel,
    listOfNewItems: List<Model>
) {
    Medium_HomeBuilding(
        navController = navController,
        viewModel = viewModel,
        listOfNewItems = listOfNewItems
    )

}

@Composable
private fun Medium_HomeBuilding(
    navController: NavHostController,
    listOfNewItems: List<Model>,
    viewModel: MyViewModel
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var selectedItem by rememberSaveable { mutableStateOf("الرئيسية") }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = "القائمة",
                    fontFamily = cairo_bold,
                    modifier = Modifier.padding(16.dp),
                )
                collectItems.forEach { item ->
                    NavigationDrawerItem(
                        label = { Text(text = item) },
                        selected = item == selectedItem,
                        onClick = {
                            selectedItem = item
                            val route = when(item){
                                "الفطار"   -> "medium_filter/${Category.BREAKFAST.name}/الفطار"
                                "اسماك"    -> "medium_filter/${Category.FISH.name}/اسماك"
                                "لحوم"     -> "medium_filter/${Category.MEAT.name}/لحوم"
                                "خضار"     -> "medium_filter/${Category.VEGETABLES.name}/خضار"
                                "معجنات"   -> "medium_filter/${Category.PASTRY.name}/معجنات"
                                "حلويات"   -> "medium_filter/${Category.SWEETS.name}/حلويات"
                                "عصائر"    -> "medium_filter/${Category.JUICES.name}/عصائر"
                                else -> "medium_home"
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
                Medium_HomeScreenTopBar() {
                    scope.launch { drawerState.open() }
                }

            },
            bottomBar = {
                Medium_HomeScreenBottomBar(navController = navController)
            },
        ) { padding ->
            Medium_HomeBody(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                navController = navController,
                listOfNewItems = listOfNewItems,
                viewModel = viewModel
            )
        }

    }


}

@Composable
private fun Medium_HomeScreenTopBar(onTheClick: () -> Unit) {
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
private fun Medium_HomeBody(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    listOfNewItems: List<Model>,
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
//        THIS IS LIST OF SOME LOCALE ITEMS :
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            itemsIndexed(listOfRow) { index, item ->
                Column(
                    modifier = Modifier
                        .padding(horizontal = 18.dp, vertical = 4.dp)
                        .clickable {
                            navController.navigate("medium_localeinformation/$index")
                        },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Image(
                        modifier = Modifier
                            .height(120.dp)
                            .width(180.dp)
                            .clip(RoundedCornerShape(20.dp)),
                        painter = painterResource(id = item.image),
                        contentDescription = null,
                        contentScale = ContentScale.Crop
                    )
                    Column(
                        modifier = Modifier.width(178.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            modifier = Modifier.padding(top = 2.dp),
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
                .fillMaxHeight()
                .padding(horizontal = 6.dp, vertical = 4.dp)
        ) {
//            THIS IS LIST OF ALL LOCALE ITEMS :
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
            ) {
                itemsIndexed(listOfAll) { index, item ->
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 6.dp, vertical = 8.dp)
                            .clickable {
                                navController.navigate("medium_localeinformation/$index")
                            }
                            .fillMaxWidth()
                            .shadow(elevation = 1.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        Image(
                            modifier = Modifier
                                .weight(1f)
                                .height(100.dp)
                                .padding(top = 4.dp, bottom = 4.dp, start = 1.dp)
                                .clip(RoundedCornerShape(topEnd = 20.dp, bottomEnd = 20.dp)),
                            painter = painterResource(id = item.image),
                            contentDescription = null,
                            contentScale = ContentScale.Crop
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                modifier = Modifier.padding(top = 2.dp, start = 2.dp, end = 12.dp),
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
            Divider(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(2.dp)
            )
//            THIS IS LIST OF ALL USER ITEMS :
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
            ) {
                itemsIndexed(listOfNewItems) { index, item ->
                    var isThereIsImage = remember {
                        mutableStateOf(item.imagePath.isNotEmpty())
                    }
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 6.dp, vertical = 8.dp)
                            .height(100.dp)
                            .fillMaxWidth()
                            .shadow(
                                elevation = 1.dp
                            )
                            .clickable {
                                navController.navigate("medium_userinformation/$index")
                            },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        if (isThereIsImage.value) {
                            Image(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(100.dp)
                                    .padding(top = 4.dp, bottom = 4.dp, start = 1.dp)
                                    .clip(RoundedCornerShape(topEnd = 20.dp, bottomEnd = 20.dp)),
                                painter = rememberAsyncImagePainter(File(item.imagePath)),
                                contentDescription = null,
                                contentScale = ContentScale.Crop
                            )
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                modifier = Modifier.padding(top = 2.dp),
                                text = item.title,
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
                            navController.navigate("medium_localeinformation/$index")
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
private fun Medium_HomeScreenBottomBar(navController: NavHostController) {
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
                navController.navigate("medium_add") {
                    popUpTo("medium_home") {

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

