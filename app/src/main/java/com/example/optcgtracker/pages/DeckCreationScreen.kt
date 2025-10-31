package com.example.optcgtracker.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.request.CachePolicy
import com.example.optcgtracker.R
import com.example.optcgtracker.data.Deck
import com.example.optcgtracker.data.DeckCards

@Composable
fun DeckCreation(
    deckID: Int,
    windowSize: WindowWidthSizeClass,
    viewModel: DeckCreationViewModel,
    navController:NavController,
    modifier: Modifier = Modifier,
){
    if (viewModel.saved){
        viewModel.updateDeckI(deckID)
    }
    var showExitSheet by remember { mutableStateOf(false) }
    Column(
        modifier = modifier
            .background(MaterialTheme.colorScheme.background)
            .padding(bottom = 30.dp)
    ) {
        when (windowSize) {
            WindowWidthSizeClass.Compact -> {
                topDeckTitle(navController,title = "Deck Creation",viewModel = viewModel){showExitSheet = it}
                Row(
                    modifier = Modifier
                        .fillMaxWidth() // 👈 makes children equal height
                        .padding(top = 10.dp, bottom = 30 .dp, start = 40.dp, end = 40.dp)
                ) {
                    LeaderImage(viewModel = viewModel, navController = navController, Modifier.width(150.dp))
                    Spacer(Modifier.weight(1f))
                    DeckTopInfo(viewModel, Modifier.width(150.dp))
                }
                cardDisplay(navController,viewModel)
                ExitBottomSheet(
                    showExitSheet,
                    {showExitSheet = it},
                    {   showExitSheet = false
                        navController.popBackStack()
                        viewModel.updateDeck(Deck())})
            }

            WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> {
                topDeckTitle(navController,title = "Deck Creation",viewModel = viewModel) {showExitSheet = it}
                Row(Modifier.fillMaxSize()){
                    Column(Modifier.fillMaxHeight().padding(start=20.dp, end=20.dp)){
                        LeaderImage(viewModel = viewModel, navController = navController, Modifier.width(180.dp).padding(bottom = 20.dp))
                        DeckTopInfo(viewModel, Modifier.width(180.dp))
                    }
                    cardDisplay(navController,viewModel)
                    ExitBottomSheet(
                        showExitSheet,
                        {showExitSheet = it},
                        {   showExitSheet = false
                            navController.popBackStack()
                            viewModel.updateDeck(Deck())})
                }
            }

        }

    }


}


@Composable
fun LeaderImage(
    viewModel: DeckCreationViewModel,
    navController:NavController,
    modifier: Modifier = Modifier
){
    val leader = viewModel.deckTemp.leader
    if(leader!=null){
        cardHolder(
            leader,
            modifier = modifier
                .aspectRatio(63f / 88f)
        )
    }else{
        Box(
            modifier = modifier
                .aspectRatio(63f / 88f)
                .background(color= MaterialTheme.colorScheme.tertiaryContainer,shape = RoundedCornerShape(12.dp))
                .clickable { navController.navigate("search/findleader") },

            contentAlignment = Alignment.Center,
        ) {
            Icon(imageVector = Icons.Default.Add, contentDescription = "ADD")
        }
    }
}

@Composable
fun DeckTopInfo(
    viewModel: DeckCreationViewModel,
    modifier: Modifier = Modifier
){
    Column(
        modifier=modifier
            .aspectRatio(63f / 88f)
            .background(color= MaterialTheme.colorScheme.secondaryContainer,shape = RoundedCornerShape(12.dp))
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ){
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = MaterialTheme.colorScheme.background, shape = RoundedCornerShape(4.dp))
                .padding(start = 8.dp, end = 8.dp, top = 4.dp, bottom = 4.dp)
        ){
            BasicTextField(
                modifier = Modifier.fillMaxWidth(),
                value = viewModel.deckTemp.name?:"",
                singleLine = true,
                onValueChange = {
                    if(it.length<=20)
                        viewModel.updateDeckName(it)
                },
                textStyle =  MaterialTheme.typography.bodyMedium.copy( textAlign = TextAlign.Center),
                cursorBrush = SolidColor(MaterialTheme.colorScheme.onSurface),
                decorationBox = { innerTextField ->
                    if (viewModel.deckTemp.name==null || viewModel.deckTemp.name=="") {
                        Text(
                            text = "Deck Name",
                            style = MaterialTheme.typography.bodyMedium.copy(color = Color.Gray,fontStyle = FontStyle.Italic),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    innerTextField() // draw the actual text on top
                },

                )
        }
        val tempLeader = viewModel.deckTemp. leader
        if(tempLeader!=null){
            val totalPrice by viewModel.totalPrice.collectAsState()
            Text(text = "Leader",style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center,modifier = Modifier.padding(top = 1.dp))
            Text(text = tempLeader.cardName.replace(Regex("\\([^)]*\\)"), "").trim(),style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.5.sp), textAlign = TextAlign.Center)
            Text(text = tempLeader.subTypes?:"",textAlign = TextAlign.Center,style = MaterialTheme.typography.bodySmall.copy(fontSize = 8.sp))
            Text(text = tempLeader.cardSetId,style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp) , modifier = Modifier.background(MaterialTheme.colorScheme.tertiaryContainer,shape = RoundedCornerShape(4.dp)).padding(4.dp))
            val rarityText: String? = when {
                tempLeader.cardName.contains("(Manga)") -> "MANGA"
                tempLeader.cardName.contains("(Wanted Poster)") -> "WANTED POSTER"
                tempLeader.cardName.contains("(SP)") -> "(SP) SPECIAL RARE"
                tempLeader.cardName.contains("(TR)") -> "(TR) TREASURE RARE"
                tempLeader.cardName.contains("(Alternate Art)") || tempLeader.cardName.contains("(Parallel)") -> "ALTERNATE ART"
                else -> null
            }
            rarityText?.let {
                Text(text = rarityText,style = MaterialTheme.typography.bodySmall.copy(fontSize = 8.sp) , modifier = Modifier.background(MaterialTheme.colorScheme.background,shape = RoundedCornerShape(4.dp)).padding(4.dp))
            }
            viewModel.findCardPrice()
            Text(text = "Price: $%.2f".format(totalPrice),textAlign = TextAlign.Center,style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontStyle = FontStyle.Italic),modifier = Modifier.background(MaterialTheme.colorScheme.background,shape = RoundedCornerShape(4.dp)).padding(4.dp))
            Spacer(Modifier.weight(1f))
            Row(
                modifier = Modifier.fillMaxWidth()
            ){
                Spacer(Modifier.weight(1f))
                val total = viewModel.deckTemp.cardEntries
                    .sumOf { it.amount }
                Text(
                    text = "$total / 50",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.background,shape = RoundedCornerShape(4.dp))
                        .padding(4.dp)
                )
            }

        }

    }
}

@Composable
fun cardDisplay(
    navController: NavController,
    viewModel: DeckCreationViewModel,
    modifier: Modifier = Modifier,
){
    Box{
        LazyVerticalGrid(
            columns = GridCells.Adaptive(120.dp),
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.secondaryContainer),
            ) {
            items(viewModel.deckTemp.cardEntries){card ->
                cardDeckDisplay(
                    card = card,
                    onClick = { viewModel.deleteCard(card.imgID)},
                    modifier = modifier
                        .padding(8.dp)
                        .fillMaxWidth()
                        .aspectRatio(63f / 88f)
                        .clickable { navController.navigate("CardInfo/" + card.imgID)},
                )
            }

        }
        val tempLeader = viewModel.deckTemp.leader
        if(tempLeader!=null){
            FloatingActionButton(
                onClick = { navController.navigate("search/findcharacter")},
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(20.dp)
            ) {
                Icon(Icons.Filled.Add, "Floating action button.")
            }
        }

    }



}

@Composable
fun cardDeckDisplay(
    card: DeckCards,
    onClick: () -> Unit,
    modifier: Modifier
){
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = ImageRequest.Builder(context = LocalContext.current)
                .data(card.img)
                .diskCachePolicy(CachePolicy.ENABLED)   // ✅ ensure caching
                .memoryCachePolicy(CachePolicy.ENABLED) // ✅ keep in RAM if possible
                .crossfade(true)
                .build(),
            contentDescription = "card image",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth(),
        )

        Text(
            text = card.amount.toString(),
            modifier = Modifier
                .size(25.dp)
                .align(Alignment.TopEnd)
                .background(color = MaterialTheme.colorScheme.background.copy(alpha = 0.75f), shape = RoundedCornerShape(20.dp))
                .padding(4.dp)
            ,
            style = MaterialTheme.typography.labelMedium,
            textAlign = TextAlign.Center,
        )
        Icon(
            painter = painterResource(R.drawable.trashicon),
            contentDescription = "trash icon",
            modifier = Modifier
                .size(25.dp)
                .align(Alignment.TopStart)
                .background(color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.95f), shape = RoundedCornerShape(20.dp))
                .padding(4.dp)
                .clickable {
                    onClick()
                }

        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun topDeckTitle(
    navController: NavController,
    title:String,
    viewModel: DeckCreationViewModel,
    onShowChange: (Boolean) -> Unit,
){
    TopAppBar(
        modifier = Modifier.windowInsetsPadding(WindowInsets(0)),
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.displayMedium,

                )},
        navigationIcon = {
            IconButton(
                onClick = {
                    if (viewModel.deckTemp.leader!= null && viewModel.deckTemp.name!= null && viewModel.deckTemp.name!="" && !viewModel.saved)
                        onShowChange(true)
                    else{
                        navController.popBackStack()
                        viewModel.updateDeck(Deck())
                    }
                    },
                modifier=Modifier.size(35.dp)

            ) {
                Icon(Icons.Default.KeyboardArrowLeft, contentDescription = null)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
            titleContentColor = MaterialTheme.colorScheme.onSurface,      // title text color
            navigationIconContentColor = MaterialTheme.colorScheme.onSurface,// background color
        ),
        windowInsets = WindowInsets(0),
        actions = {
            if (viewModel.deckTemp.leader!= null && viewModel.deckTemp.name!= null && viewModel.deckTemp.name!=""){
                if (viewModel.deckTemp.id!=0){
                    IconButton(
                        onClick = {
                            viewModel.deleteDeck()
                            navController.popBackStack()
                            viewModel.updateDeck(Deck())
                        },
                        modifier=Modifier
                            .padding(15.dp)
                            .size(35.dp)


                    ) {
                        Icon(painter = painterResource(R.drawable.trashicon), contentDescription = null)
                    }
                }
                IconButton(
                    onClick = {
                        viewModel.uploadDeck()
                        navController.popBackStack()
                        viewModel.updateDeck(Deck())
                              },
                    modifier=Modifier.size(35.dp)

                ) {
                    Icon(Icons.Default.Done, contentDescription = null)
                }
            }

        }
    )
}

@OptIn( ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ExitBottomSheet(
    tf: Boolean,
    onShowChange: (Boolean) -> Unit,
    onYesClicked: () -> Unit,
) {
    if (tf) {
        ModalBottomSheet(
            onDismissRequest = {
                onShowChange(false)
            },
            Modifier.fillMaxWidth()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(start = 15.dp, end = 15.dp, top = 10.dp).fillMaxWidth(),

            ) {
                Text(text = "Possible unsaved data, Exit without saving?", style = MaterialTheme.typography.labelMedium, textAlign = TextAlign.Center)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                    modifier = Modifier.padding(top = 20.dp, bottom = 20.dp)
                ){
                    Button(
                        onClick = { onYesClicked()},
                        modifier = Modifier
                            .height(30.dp)
                            .width(50.dp),
                        shape = RoundedCornerShape(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer,   // background color
                            contentColor = Color.White            // text and icon color
                        ),
                        contentPadding = PaddingValues(
                            start = 2.dp,
                            top = 2.dp,
                            end = 2.dp,
                            bottom = 2.dp
                        ),
                    )
                    {
                        Text(
                            text = "YES",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                            textAlign = TextAlign.Center
                        )
                    }

                    Button(
                        onClick = {onShowChange(false)},
                        modifier = Modifier
                            .height(30.dp)
                            .width(50.dp),
                        shape = RoundedCornerShape(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,   // background color
                            contentColor = Color.White            // text and icon color
                        ),
                        contentPadding = PaddingValues(
                            start = 2.dp,
                            top = 2.dp,
                            end = 2.dp,
                            bottom = 2.dp
                        ),
                    )
                    {
                        Text(
                            text = "NO",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                            textAlign = TextAlign.Center
                        )
                    }
                }

            }
        }
    }
}

