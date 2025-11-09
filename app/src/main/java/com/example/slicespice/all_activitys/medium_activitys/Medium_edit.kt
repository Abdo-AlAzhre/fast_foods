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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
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
import com.example.slicespice.ui.theme.red
import com.example.slicespice.ui.theme.sky_blue
import kotlinx.coroutines.launch
import java.io.File

@Composable
fun Medium_EditUserInformation(
    navController: NavHostController,
    itemIndex: Int,
    viewModel: MyViewModel
) {
    val listOfNewItems = viewModel.getAllData().observeAsState(emptyList())
    if (itemIndex in listOfNewItems.value.indices) {
        val item = listOfNewItems.value[itemIndex]
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .navigationBarsPadding(),
            topBar = {
                Medium_EditTopBar(
                    navController = navController,
                    item,
                    viewModel,
                    itemIndex
                )
            },
            bottomBar = {

            }
        ) { innerPadding ->
            Medium_EditBody(
                modifier = Modifier.padding(innerPadding),
                item,
                itemIndex,
                viewModel,
                navController
            )
        }

    }
}


@Composable
private fun Medium_EditTopBar(
    navController: NavHostController,
    item: Model,
    viewModel: MyViewModel,
    itemIndex: Int,
) {

    var showDialog by remember {
        mutableStateOf(false)
    }
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp)
    ) {
        IconButton(
            modifier = Modifier.align(Alignment.CenterStart),
            onClick = {
                navController.navigate("medium_userinformation/$itemIndex") {
                    popUpTo("medium_userinformation/$itemIndex") {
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
            modifier = Modifier.align(Alignment.CenterEnd),
            onClick = {
                showDialog = true
            }
        ) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "delete",
                tint = red
            )
        }

        if (showDialog) {
            AlertDialog(
                title = { Text("هل انت متاكد من حذف الوصفة") },
                text = {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                            Text(
                                modifier = Modifier.padding(horizontal = 6.dp),
                                text = item.title,
                                fontFamily = libertinus_serif_bold,
                                fontSize = 18.sp
                            )
                        }
                    }
                },
                onDismissRequest = {
                    showDialog = false
                },
                dismissButton = {
                    Button(
                        onClick = {
                            showDialog = false
                        }
                    ) {
                        Text("الغاء")
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.deleteData(item)
                            Toast.makeText(context, "الوصفة اتحذفت", Toast.LENGTH_LONG).show()
                            navController.navigate("medium_home") {
                                popUpTo("medium_home") {
                                    inclusive = true
                                }
                            }
                        }
                    ) {
                        Text("حذف")
                    }
                }
            )
        }

    }
}

@Composable
private fun Medium_EditBody(
    modifier: Modifier = Modifier,
    item: Model,
    itemIndex: Int,
    viewModel: MyViewModel,
    navController: NavHostController
) {

    val context = LocalContext.current
    var title by remember {
        mutableStateOf(item.title)
    }
    var method by remember {
        mutableStateOf(item.method)
    }
    var tools by remember {
        mutableStateOf(item.tools)
    }
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(4.dp)
            .systemBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.End
            ) {
                Medium_EditImage(viewModel = viewModel, modifier = Modifier, item)
            }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),

                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Column(
                        modifier = Modifier.shadow(
                            elevation = 1.dp,
                            spotColor = black,
                            ambientColor = black
                        )
                    ) {

                        Text(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp),
                            text = ": اسم الوصفة",
                            fontSize = 18.sp,
                            fontFamily = libertinus_serif_bold
                        )
                    }
                }
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp),
                    value = title,
                    onValueChange = { title = it },
                    label = { },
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
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .padding(vertical = 8.dp, horizontal = 6.dp)
                        .shadow(
                            elevation = 1.dp,
                            spotColor = sky_blue
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally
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
                                    ,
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
                                    .padding(horizontal = 0.dp),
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
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .padding(vertical = 8.dp, horizontal = 6.dp)
                        .shadow(
                            elevation = 1.dp,
                            spotColor = sky_blue
                        ),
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
                                text = ": المكونات",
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
        Medium_SaveEditButton(modifier = Modifier.align(Alignment.BottomStart)) {
            if ((title.isNotEmpty() && method.isNotEmpty()) || (title.isNotEmpty() && tools.isNotEmpty())) {

//                if (item.imagePath.isNotEmpty()) {
//                    ShareData.imagePath = item.imagePath
//                }
                viewModel.upsertData(
                    model = Model(
                        title = title,
                        tools = tools,
                        method = method,
                        imagePath = ShareData.imagePath,
                        id = item.id
                    )
                )
                ShareData.imagePath = ""
                navController.navigate("medium_userinformation/$itemIndex") {
                    popUpTo("medium_userinformation/$itemIndex") {
                        inclusive = true
                    }
                }

            } else {
                Toast.makeText(context, "متنساش اسم الوصفة وطريقة تحضرها", Toast.LENGTH_LONG).show()
            }
        }
    }
}


@Composable
private fun Medium_EditImage(
    viewModel: MyViewModel,
    modifier: Modifier = Modifier,
    item: Model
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

    androidx.compose.material.IconButton(
        modifier = modifier
            .padding(end = 14.dp, top = 16.dp),
        onClick = {
            launcher.launch("image/*")
        }
    ) {
        if (!imageSelected) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "add",
                    tint = green
                )
                Image(
                    modifier = Modifier.size(height = 180.dp, width = 220.dp),
                    painter = rememberAsyncImagePainter(File(item.imagePath)),
                    contentDescription = null,
                    contentScale = ContentScale.Crop
                )
            }
        } else {
            Image(
                modifier = Modifier.size(height = 180.dp, width = 220.dp),
                painter = rememberAsyncImagePainter(File(ShareData.imagePath)),
                contentDescription = null,
                contentScale = ContentScale.Crop
            )
        }
    }
}

@Composable
private fun Medium_SaveEditButton(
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

