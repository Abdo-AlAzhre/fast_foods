package com.example.slicespice.all_activitys.medium_activitys

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import com.example.slicespice.R
import com.example.slicespice.room_database.model.Model
import com.example.slicespice.room_database.viewmodel.MyViewModel
import com.example.slicespice.ui.theme.arabic_lateef_bold
import com.example.slicespice.ui.theme.arabic_reemkufi_bold
import com.example.slicespice.ui.theme.cairo_bold
import com.example.slicespice.ui.theme.green
import com.example.slicespice.ui.theme.libertinus_serif_bold
import com.example.slicespice.ui.theme.sky_blue
import java.io.File

@Composable
fun Medium_UserInformation(navController: NavHostController, viewModel: MyViewModel, itemIndex: Int) {
    val listOfNewItems = viewModel.getAllData().observeAsState(emptyList())
    if (itemIndex in listOfNewItems.value.indices) {
        val item = listOfNewItems.value[itemIndex]
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .navigationBarsPadding(),
            topBar = {
                Medium_UserTopBar(
                    itemIndex,
                    item.id,
                    item.title,
                    viewModel,
                    navController
                )
            },
            bottomBar = {

            },

            ) { inerpading ->
            Medium_UserBody(
                modifier = Modifier.padding(inerpading),
                item
            )
        }
    }
}

@Composable
private fun Medium_UserTopBar(
    item: Int,
    id: Int,
    title: String,
    viewModel: MyViewModel,
    navController: NavHostController
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 2.dp),
    ) {
        IconButton(
            modifier = Modifier.align(Alignment.CenterStart),
            onClick = {
                navController.navigate("medium_home") {
                    popUpTo("medium_home") {
                        inclusive = true
                    }
                }
            }
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "back"
            )
        }
        IconButton(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 12.dp),
            onClick = {
                navController.navigate("medium_edit/$item")
            }
        ) {
            Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = "edit",
                tint = green
            )
        }

        Text(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(top = 26.dp , bottom = 2.dp),
            text = "طبخة من غير لبخة",
            fontSize = 20.sp,
            fontFamily = arabic_reemkufi_bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
@Composable
private fun Medium_UserBody(
    modifier: Modifier = Modifier,
    item: Model,
    ) {

    Column(
        modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalAlignment = Alignment.End
        ) {
            Row() {
                Column(
                    modifier = Modifier
                        .height(180.dp)
                        .padding(horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = item.title,
                        fontSize = 22.sp,
                        fontFamily = cairo_bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
               if (item.imagePath.isNotEmpty()){
                   Image(
                       modifier = Modifier
                           .width(280.dp)
                           .height(180.dp)
                           .shadow(
                               elevation = 12.dp,
                               spotColor = sky_blue,
                               shape = RoundedCornerShape(8.dp)
                           ),
                       painter = rememberAsyncImagePainter(File(item.imagePath)),
                       contentDescription = "tools",
                       contentScale = ContentScale.Crop
                   )
               }
                else{
                   Image(
                       modifier = Modifier
                           .size(180.dp)
                           .shadow(
                               elevation = 1.dp,
                               spotColor = sky_blue,
                               shape = RoundedCornerShape(50.dp)
                           ),
                       painter = painterResource(R.drawable.top_bar_home_image),
                       contentDescription = "tools",
                       contentScale = ContentScale.Crop
                   )
               }
            }
        }

        Divider(modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp))

        val theList = listOf(
            ""
        )

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 4.dp)
                .shadow(
                    elevation = (0.50).dp,
                    spotColor = sky_blue,
                    shape = RoundedCornerShape(2.dp)
                ),
        ) {

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(horizontal = 4.dp , vertical = 4.dp)
                    .shadow(
                        elevation = (0.50).dp,
                        spotColor = sky_blue,
                        shape = RoundedCornerShape(2.dp)
                    ),
                horizontalAlignment = Alignment.End
            ) {
                items(theList) {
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
                            fontSize = 30.sp,
                            fontFamily = arabic_lateef_bold
                        )
                    }

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.End
                    ) {
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                            Text(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                text = item.method,
                                fontSize = 26.sp,
                                fontFamily = arabic_lateef_bold,
                                lineHeight = 40.sp,
                            )
                        }
                    }
                }
            }

            VerticalDivider(modifier = modifier.fillMaxHeight())

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(horizontal = 4.dp , vertical = 4.dp)
                    .shadow(
                        elevation = (0.50).dp,
                        spotColor = sky_blue,
                        shape = RoundedCornerShape(2.dp)
                    ),
                horizontalAlignment = Alignment.End
            ) {
                items(theList) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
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
                                fontSize = 30.sp,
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
                                    text = item.tools,
                                    fontSize = 26.sp,
                                    fontFamily = arabic_lateef_bold,
                                    lineHeight = 40.sp,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}