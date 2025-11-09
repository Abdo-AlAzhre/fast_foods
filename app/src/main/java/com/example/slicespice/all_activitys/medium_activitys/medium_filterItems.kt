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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.AbsoluteAlignment
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.slicespice.internal_data.Category
import com.example.slicespice.internal_data.InternalModel
import com.example.slicespice.internal_data.listOfAll
import com.example.slicespice.ui.theme.arabic_lateef_bold
import com.example.slicespice.ui.theme.blue
import com.example.slicespice.ui.theme.cairo_bold
import com.example.slicespice.ui.theme.libertinus_serif_bold
import com.example.slicespice.ui.theme.red

@Composable
fun MediumFilterItems(navController: NavHostController, category: Category, displayName: String) {
    val filteredList = remember(category) {
        listOfAll.filter { it.category == category }
    }
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .navigationBarsPadding(),
        topBar = {
            FilterTopBar(navController, category, displayName)
        },
        bottomBar = {

        }

    ) { innerPadding ->
        FilterBody(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(), filteredList, navController
        )
    }
}


@Composable
private fun FilterTopBar(
    navController: NavHostController,
    category: Category,
    displayName: String,
) {
    Box(
        modifier = Modifier.fillMaxWidth(),
    ) {
        IconButton(
            modifier = Modifier.align(Alignment.CenterStart), onClick = {
                navController.navigate("medium_home") {
                    popUpTo("medium_home")
                }
            }) {
            Icon(
                imageVector = Icons.Default.ArrowBack, contentDescription = "back"
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(horizontal = 14.dp)
                .shadow(
                    elevation = 0.10.dp,
                    ambientColor = red,
                    spotColor = blue,
                    shape = RoundedCornerShape(2.dp)
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,

            ) {

            Text(
                modifier = Modifier.padding(12.dp),
                text = displayName,
                fontFamily = cairo_bold,
                fontSize = 22.sp,
                letterSpacing = 6.sp
            )
        }
    }
}

@Composable
private fun FilterBody(
    modifier: Modifier = Modifier,
    filteredList: List<InternalModel>,
    navController: NavHostController
) {
    var showItem by remember {
        mutableStateOf(filteredList.firstOrNull())
    }
    val listOfNon = listOf(
        ""
    )
    Row(
        modifier = modifier
            .fillMaxSize()
            .padding(6.dp)
            .shadow(
                elevation = 1.dp,

                ),
    ) {
        LazyColumn(modifier = Modifier.weight(2f)) {
            items(listOfNon) {
                showItem?.let {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.Absolute.Right,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            modifier = Modifier.padding(horizontal = 10.dp),
                            text = ": " + stringResource(it.title),
                            fontSize = 20.sp,
                            fontFamily = cairo_bold
                        )
                        Image(
                            painterResource(it.image),
                            contentDescription = "",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(width = 280.dp, height = 220.dp)
                                .shadow(shape = RoundedCornerShape(50.dp), elevation = 1.dp)
                        )
                    }
                    Column {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp, horizontal = 100.dp)
                                .shadow(
                                    elevation = 1.dp
                                ),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "المكونات",
                                fontSize = 26.sp,
                                fontFamily = arabic_lateef_bold
                            )
                        }
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.End
                        ) {
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                Text(
                                    modifier = Modifier.padding(horizontal = 6.dp),
                                    text = stringResource(it.tools),
                                    lineHeight = 28.sp,
                                )
                            }
                        }
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp, horizontal = 100.dp)
                                .shadow(
                                    elevation = 1.dp
                                ),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "طريقة التحضير",
                                fontSize = 26.sp,
                                fontFamily = arabic_lateef_bold
                            )
                        }
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.End
                        ) {
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                Text(
                                    modifier = Modifier.padding(horizontal = 6.dp),
                                    text = stringResource(it.theMethod),
                                    lineHeight = 28.sp,
                                )
                            }
                        }


                    }
                }
            }
        }
        VerticalDivider(modifier = Modifier.fillMaxHeight())
        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            itemsIndexed(filteredList) { index, item ->
                Row(
                    modifier = Modifier
                        .padding(horizontal = 4.dp, vertical = 8.dp)
                        .fillMaxWidth()
                        .clickable {
                            showItem = item
                        }
                        .shadow(elevation = 1.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                ) {
                    Column(
                        modifier = Modifier.weight(2f),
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
                    Image(
                        modifier = Modifier
                            .weight(1f)
                            .size(90.dp)
                            .padding(top = 4.dp, bottom = 4.dp, start = 1.dp)
                            .clip(RoundedCornerShape(topStart = 20.dp, bottomStart = 20.dp)),
                        painter = painterResource(id = item.image),
                        contentDescription = null,
                        contentScale = ContentScale.Crop
                    )

                }
            }
        }

    }
}