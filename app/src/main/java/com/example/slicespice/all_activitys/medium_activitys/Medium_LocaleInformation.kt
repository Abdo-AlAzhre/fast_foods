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
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.slicespice.internal_data.listOfAll
import com.example.slicespice.ui.theme.arabic_lateef_bold
import com.example.slicespice.ui.theme.arabic_reemkufi_bold
import com.example.slicespice.ui.theme.arabic_reemkufi_medium
import com.example.slicespice.ui.theme.cairo_bold
import com.example.slicespice.ui.theme.libertinus_serif_bold
import com.example.slicespice.ui.theme.sky_blue

@Composable
fun Medium_LocaleInformation(navController: NavHostController, index: Int) {
    val item = listOfAll[index]

    Scaffold(
        modifier = Modifier
            .systemBarsPadding()
            .navigationBarsPadding(),
        topBar = {
            Medium_LocalTopBar(navController)
        },
        bottomBar = {
            Medium_LocalButtonBar()
        }
    ) { inerPading ->
        Medium_LocalBody(
            modifier = Modifier.padding(inerPading),
            tools = stringResource(item.tools),
            method = stringResource(item.theMethod),
            imagePath = item.image,
            title = stringResource(item.title),
        )
    }

}

@Composable
private fun Medium_LocalTopBar(navController: NavHostController, ) {
    Box(
        modifier = Modifier.fillMaxWidth(),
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
    }
}

@Composable
private fun Medium_LocalBody(
    modifier: Modifier = Modifier,
    tools: String,
    method: String,
    imagePath: Int,
    title: String,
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
                        text = title,
                        fontSize = 22.sp,
                        fontFamily = cairo_bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Image(
                    modifier = Modifier
                        .width(280.dp)
                        .height(180.dp)
                        .shadow(
                            elevation = 12.dp,
                            spotColor = sky_blue,
                            shape = RoundedCornerShape(8.dp)
                        ),
                    painter = painterResource(imagePath),
                    contentDescription = tools,
                    contentScale = ContentScale.Crop
                )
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
                                text = method,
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
                                    text = tools,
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

@Composable
private fun Medium_LocalButtonBar() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(20.dp)
    ) {

    }
}