package com.example.slicespice.all_activitys.medium_activitys

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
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
import androidx.compose.material.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material3.Divider
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import com.example.slicespice.room_database.model.Model
import com.example.slicespice.room_database.model.ShareData
import com.example.slicespice.room_database.viewmodel.MyViewModel
import com.example.slicespice.ui.theme.black
import com.example.slicespice.ui.theme.green
import com.example.slicespice.ui.theme.libertinus_serif_bold
import com.example.slicespice.ui.theme.sky_blue
import kotlinx.coroutines.launch
import java.io.File

@Composable
fun Medium_add(viewModel: MyViewModel, navController: NavHostController) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .navigationBarsPadding(),
        topBar = {
            Medium_AddTopBar(navController = navController)
        },
        bottomBar = {

        }
    ) { ineerpadding ->
        Medium_AddBody(
            modifier = Modifier.padding(ineerpadding),
            navController = navController,
            viewModel = viewModel
        )
    }
}


@Composable
private fun Medium_AddTopBar(navController: NavHostController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp)
    ) {
        IconButton(
            onClick = {
                navController.navigate("medium_home")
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
private fun Medium_AddBody(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    viewModel: MyViewModel
) {
    val context = LocalContext.current
    var title by remember {
        mutableStateOf("")
    }
    var method by remember {
        mutableStateOf("")
    }
    var tools by remember {
        mutableStateOf("")
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .systemBarsPadding()
            .systemBarsPadding()
            .padding(4.dp)
    ) {
        Column(
            modifier = modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,

            ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalAlignment = Alignment.End
            ) {
                Medium_AddImage(viewModel = viewModel)
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(
                    modifier = Modifier
                        .shadow(
                            elevation = 1.dp,
                            spotColor = black,
                            ambientColor = black
                        )
                        .padding(end = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 2.dp
                        ),
                        text = " : اسم الوصفة",
                        fontSize = 18.sp,
                        fontFamily = libertinus_serif_bold
                    )
                }
            }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp),
                    value = title,
                    onValueChange = { title = it },
                    maxLines = 1,
                    singleLine = true,
                    textStyle = TextStyle(
                        textDirection = TextDirection.ContentOrRtl
                    )
                )
            }
            val listOfNothing = listOf(
                ""
            )

            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 8.dp, horizontal = 6.dp)
                    .shadow(
                        elevation = 1.dp,
                        spotColor = sky_blue
                    ),
            ) {
                LazyColumn(
                    modifier = Modifier.weight(1f)
                ) {
                    items(listOfNothing) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Column(
                                modifier = Modifier
                                    .shadow(
                                        elevation = 1.dp,
                                        spotColor = black,
                                        ambientColor = black
                                    )
                                    .padding(end = 10.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    modifier = Modifier.padding(
                                        horizontal = 12.dp,
                                        vertical = 2.dp
                                    ),
                                    text = " : طريقة التحضير",
                                    fontSize = 18.sp,
                                    fontFamily = libertinus_serif_bold
                                )
                            }
                            OutlinedTextField(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 10.dp),
                                value = method,
                                onValueChange = { method = it },
                                label = { Text(text = "") },
                                textStyle = TextStyle(
                                    textDirection = TextDirection.ContentOrRtl
                                )
                            )
                        }
                    }
                }

                VerticalDivider()
                LazyColumn(
                    modifier = Modifier
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(listOfNothing) {
                        Column(
                            modifier = Modifier.shadow(
                                elevation = 1.dp,
                                spotColor = black,
                                ambientColor = black
                            ),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp),
                                text = " : العناصر",
                                fontSize = 18.sp,
                                fontFamily = libertinus_serif_bold
                            )
                        }
                        OutlinedTextField(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp),
                            value = tools,
                            onValueChange = { tools = it },
                            label = { Text(text = "") },
                            textStyle = TextStyle(
                                textDirection = TextDirection.ContentOrRtl
                            )
                        )
                    }
                }


            }

        }
        Medium_SaveButton(
            modifier = Modifier.align(Alignment.BottomStart),
        ) {
            if ((title.isNotEmpty() && method.isNotEmpty()) || (title.isNotEmpty() && tools.isNotEmpty())) {
                viewModel.upsertData(
                    model = Model(
                        title = title,
                        tools = tools,
                        method = method,
                        imagePath = ShareData.imagePath,
                    )
                )
                ShareData.imagePath = ""
                navController.navigate("medium_home") {
                    popUpTo("medium_home") {
                        inclusive = true
                    }
                }
            } else {
                Toast.makeText(context, "متنساش اسم الوصفة و طريقة التحضير", Toast.LENGTH_LONG)
                    .show()
            }
        }
    }
}

@Composable
private fun Medium_AddImage(
    viewModel: MyViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var imageSelected by remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            scope.launch {
                val path = viewModel.saveImageToInternalStorage(context, it)
                ShareData.imagePath = path
                imageSelected = true
            }
        }
    }

    IconButton(
        modifier = modifier
            .padding(end = 14.dp)
            .shadow(
                elevation = 1.dp,
            ),
        onClick = {
            launcher.launch("image/*")
        }
    ) {
        if (!imageSelected) {
            Row(modifier = Modifier.padding(12.dp)) {
                Icon(
                    imageVector = Icons.Outlined.Add,
                    contentDescription = "add"
                )
                Text(text = "صورة الوصفة")
            }
        } else {
            Image(
                modifier = Modifier.size(160.dp),
                painter = rememberAsyncImagePainter(File(ShareData.imagePath)),
                contentDescription = null,
                contentScale = ContentScale.Crop
            )
        }
    }
}

@Composable
private fun Medium_SaveButton(
    modifier: Modifier = Modifier,
    onTheClick: () -> Unit
) {
    FloatingActionButton(
        modifier = modifier
            .padding(8.dp),
        onClick = {
            onTheClick()
        },
        contentColor = green,
        containerColor = sky_blue
    ) {
        Icon(
            imageVector = Icons.Default.Check,
            contentDescription = "save"
        )
    }
}

