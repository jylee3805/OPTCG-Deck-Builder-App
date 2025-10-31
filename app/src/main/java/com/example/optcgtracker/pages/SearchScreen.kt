@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.optcgtracker.pages
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.optcgtracker.data.Cards
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.request.CachePolicy
import com.example.optcgtracker.AppViewModelProvider
import com.example.optcgtracker.R


@Composable
fun Search(
    mode:String,
    navController: NavController,
    deckVM : DeckCreationViewModel,
    viewModel: SearchScreenViewModel = viewModel(factory = AppViewModelProvider.Factory),
    modifier: Modifier
) {
    if (mode == "findleader"){
        viewModel.updateSpecifics("Leader")
    }else if(mode == "findcharacter") {
        viewModel.updateSpecifics("Character Event", deckVM.deckTemp.leader?.cardColor?:"")
    }
    val cards by viewModel.filteredCards.collectAsState(initial = emptyList())
    val selectedS by viewModel.sortType.collectAsState()

    var showBottomSheet by remember { mutableStateOf(false) }
    var showFilterSheet by remember { mutableStateOf(false) }
    Column(
        modifier = modifier
            .padding(bottom = 30.dp)
            .background(MaterialTheme.colorScheme.background)
    ) {
        topTitle(onClicked = {navController.popBackStack()},title="Search",modifier = Modifier)
        searchBar(viewModel)
        filterBar(cards.size,onColorChange = { showBottomSheet = it }, onFilterChange = { showFilterSheet = it })
        PhotosGridScreen(mode = mode,cards =cards,deckVM,navController = navController)
        SortBottomSheet(
            tf = showBottomSheet,
            onShowChange = { showBottomSheet = it },
            selectedSort = selectedS,
            onOptionSelected = { sortType ->
                viewModel.onSortSelected(sortType)
                showBottomSheet = false
            }
        )
        FilterBottomSheet(
            mode = mode,
            tf = showFilterSheet,
            onShowChange = { showFilterSheet = it },
            viewModel =  viewModel
        )

    }
}


@Composable
fun topTitle(
    onClicked: () -> Unit,
    title:String,
    modifier: Modifier
){
    TopAppBar(
        modifier = Modifier.windowInsetsPadding(WindowInsets(0)),
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.displayMedium,

            )},
        navigationIcon = {
            IconButton(onClick = {onClicked()},modifier=Modifier.size(35.dp)) {
                Icon(Icons.Default.KeyboardArrowLeft, contentDescription = null)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
            titleContentColor = MaterialTheme.colorScheme.onSurface,      // title text color
            navigationIconContentColor = MaterialTheme.colorScheme.onSurface,// background color
        ),
        windowInsets = WindowInsets(0),


    )
}

@Composable
fun searchBar(
    viewModel: SearchScreenViewModel
){
    val searchQuery by viewModel.search.collectAsState()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 10.dp, end = 10.dp, bottom = 5.dp)
            .background(color = MaterialTheme.colorScheme.tertiaryContainer, shape = RoundedCornerShape(4.dp))
            .padding(4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)

    ) {
        Icon(
            Icons.Default.Search,
            contentDescription = "Search",
            modifier = Modifier.padding(end = 4.dp)
            )
        BasicTextField(
            value = searchQuery,
            onValueChange = {it:String-> viewModel.updateSearchQuery(it) },
            modifier = Modifier
                .weight(1f),
            textStyle =  MaterialTheme.typography.bodyLarge,
            cursorBrush = SolidColor(MaterialTheme.colorScheme.onSurface),


            )
        Icon(
            Icons.Default.Clear,
            contentDescription = "clear search",
            modifier = Modifier
                .clickable {viewModel.updateSearchQuery("") }
        )
    }

}

@Composable
fun filterBar(
    num:Int,
    onColorChange: (Boolean) -> Unit,
    onFilterChange: (Boolean) -> Unit,
){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 10.dp, end = 10.dp, bottom = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ){
        Button(
            onClick = { onFilterChange(true)},
            modifier = Modifier
                .height(30.dp)
                .width(75.dp),
            shape = RoundedCornerShape(4.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,   // background color
                contentColor = Color.White            // text and icon color
            ),
            contentPadding = PaddingValues(
                start = 10.dp,
                top = 4.dp,
                end = 10.dp,
                bottom = 4.dp
            )

        ) {
            Text(text = "Filter", style = MaterialTheme.typography.labelSmall)
            Icon(
                painter = painterResource(R.drawable.filtericon),
                contentDescription = "Filter",
                modifier = Modifier
                    .padding(start = 4.dp)
                    .size(18.dp),

            )
        }

        Button(
            onClick = { onColorChange(true) },
            modifier = Modifier
                .height(30.dp)
                .width(75.dp),
            shape = RoundedCornerShape(4.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,   // background color
                contentColor = Color.White            // text and icon color
            ),
            contentPadding = PaddingValues(
                start = 10.dp,
                top = 4.dp,
                end = 10.dp,
                bottom = 4.dp
            )

        ) {
            Text(text = "Sort", style = MaterialTheme.typography.labelSmall)
            Icon(
                painter = painterResource(R.drawable.sorticon),
                contentDescription = "Sort",
                modifier = Modifier
                    .padding(start = 4.dp)
                    .size(18.dp),

                )
        }

        Spacer(Modifier.weight(1f))
        val numText = if (num >= 999) "999+" else num.toString()

        Text(text = "Matches: $numText", style = MaterialTheme.typography.labelSmall)


    }


}

@Composable
fun PhotosGridScreen(
    mode: String,
    cards: List<Cards>,
    deckVM: DeckCreationViewModel,
    navController: NavController,
    contentPadding: PaddingValues = PaddingValues(4.dp),
    modifier: Modifier=Modifier,
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(120.dp),
        modifier = modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .background(color = MaterialTheme.colorScheme.secondaryContainer),
        contentPadding = contentPadding,
    ) {
        if (mode == "findcharacter"){
            items(cards) { card ->
                val totalCard = deckVM.deckTemp.cardEntries
                    .filter { it.id == card.cardSetId }
                    .sumOf { it.amount }
                val total = deckVM.deckTemp.cardEntries
                    .sumOf { it.amount }

                cardHolderSearch(
                    card = card,
                    totalCard =totalCard,
                    total = total,
                    onClick = { deckVM.updateDeckCards(card)},
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth()
                        .aspectRatio(63f / 88f)
                        .clickable { navController.navigate("CardInfo/" + card.cardImageId)},
                )
            }
        }else {
            items(cards) { card ->
                cardHolder(
                    card = card,
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth()
                        .aspectRatio(63f / 88f)
                        .clickable {
                            when (mode) {
                                "view" -> {
                                    navController.navigate("CardInfo/" + card.cardImageId)
                                }

                                "findleader" -> {
                                    deckVM.updateDeckLeader(card)
                                    navController.popBackStack()
                                }

                            }
                        },
                )
            }
        }
    }
}

@Composable
fun cardHolderSearch(
    card: Cards,
    totalCard: Int,
    total: Int,
    onClick: () -> Unit,
    modifier: Modifier
){
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
        ) {
        AsyncImage(
            model = ImageRequest.Builder(context = LocalContext.current)
                .data(card.cardImage)
                .diskCachePolicy(CachePolicy.ENABLED)   // ✅ ensure caching
                .memoryCachePolicy(CachePolicy.ENABLED) // ✅ keep in RAM if possible
                .crossfade(true)
                .build(),
            contentDescription = "card image",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()

        )
        if (totalCard<4 && total < 50){
            Text(
                text = "ADD",
                modifier = Modifier
                    .align(Alignment.Center)
                    .offset(y = 20.dp)
                    .background(color = MaterialTheme.colorScheme.background.copy(alpha = 0.75f), shape = RoundedCornerShape(4.dp))
                    .padding(8.dp)
                    .clickable{ onClick()},
                style = MaterialTheme.typography.labelMedium,
                textAlign = TextAlign.Center,
                )
        }
        if(totalCard > 0){
            Text(
                text = totalCard.toString(),
                modifier = Modifier
                    .size(25.dp)
                    .align(Alignment.TopEnd)
                    .background(color = MaterialTheme.colorScheme.background.copy(alpha = 0.75f), shape = RoundedCornerShape(20.dp))
                    .padding(4.dp)
                    ,
                style = MaterialTheme.typography.labelMedium,
                textAlign = TextAlign.Center,
                )
        }
    }
}

@Composable
fun cardHolder(
    card: Cards,
    modifier: Modifier
){
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),

        ) {
        AsyncImage(
            model = ImageRequest.Builder(context = LocalContext.current)
                .data(card.cardImage)
                .diskCachePolicy(CachePolicy.ENABLED)   // ✅ ensure caching
                .memoryCachePolicy(CachePolicy.ENABLED) // ✅ keep in RAM if possible
                .crossfade(true)
                .build(),
            contentDescription = "card image",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SortBottomSheet(
    tf: Boolean,
    onShowChange: (Boolean) -> Unit,
    selectedSort: SearchScreenViewModel.SortType,
    onOptionSelected: (SearchScreenViewModel.SortType) -> Unit
){
    if (tf){
        ModalBottomSheet(
            onDismissRequest = {
                onShowChange(false)
            },
        ) {
            val radioOptions = listOf(SearchScreenViewModel.SortType.NAME, SearchScreenViewModel.SortType.DPRICE, SearchScreenViewModel.SortType.APRICE)
            // Note that Modifier.selectableGroup() is essential to ensure correct accessibility behavior
            Column(Modifier.selectableGroup()) {
                radioOptions.forEach { sortType ->
                    val text = when (sortType) {
                        SearchScreenViewModel.SortType.NAME -> "A-Z"
                        SearchScreenViewModel.SortType.DPRICE -> "Price: High to Low"
                        SearchScreenViewModel.SortType.APRICE -> "Price: Low to High"
                    }
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .selectable(
                                selected = (sortType == selectedSort),
                                onClick = { onOptionSelected(sortType) },
                                role = Role.RadioButton
                            )
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (sortType == selectedSort),
                            onClick = null
                        )
                        Text(
                            text = text,
                            style = MaterialTheme.typography.labelMedium,
                            modifier = Modifier.padding(start = 16.dp)
                        )
                    }
                }
            }

        }
    }
}
@OptIn( ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FilterBottomSheet(
    mode: String,
    tf: Boolean,
    onShowChange: (Boolean) -> Unit,
    viewModel: SearchScreenViewModel,
) {
    if (tf) {
        ModalBottomSheet(
            onDismissRequest = {
                onShowChange(false)
            },
        ) {
            Column(
                modifier = Modifier.padding(start = 15.dp, end = 15.dp, top = 10.dp),
            ) {
                if(mode != "findcharacter" && mode != "findleader"){
                    val selectedColors by viewModel.cardC.collectAsState()
                    val selectedTypes by viewModel.cardT.collectAsState()
                    Text(text = "Color", color = MaterialTheme.colorScheme.onSurface, style = MaterialTheme.typography.labelMedium,modifier = Modifier.padding(bottom = 8.dp) )
                    val splitColors = remember(selectedColors) {
                        selectedColors.split(" ").filter { it.isNotBlank() }.toSet()
                    }
                    val colorList = listOf("Red", "Blue", "Green", "Yellow", "Black", "Purple")
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    )
                    {
                        colorList.forEach{color ->
                            val inColors = color in splitColors
                            FilterSquare(
                                text = color,
                                selected = inColors,
                                onClick = { viewModel.toggleColor(color)}
                            )
                        }

                    }
                    Text(text = "Category", color = MaterialTheme.colorScheme.onSurface, style = MaterialTheme.typography.labelMedium,modifier = Modifier.padding(bottom = 8.dp, top = 4.dp) )
                    val categoryList = listOf("Leader", "Character", "Event", "Stage")
                    val splitCategories = remember(selectedTypes) {
                        selectedTypes.split(" ").filter { it.isNotBlank() }.toSet()
                    }
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    )
                    {
                        categoryList.forEach{category ->
                            val inColors = category in splitCategories
                            FilterSquare(
                                text = category,
                                selected = inColors,
                                onClick = {viewModel.toggleType(category) }
                            )
                        }

                    }
                }
                Text(text = "Rarity", color = MaterialTheme.colorScheme.onSurface, style = MaterialTheme.typography.labelMedium,modifier = Modifier.padding(bottom = 8.dp, top = 4.dp) )
                val selectedRarity by viewModel.cardR.collectAsState()
                val splitRarity = remember(selectedRarity) {
                    selectedRarity.split(" ").filter { it.isNotBlank() }.toSet()
                }
                val rarityList = listOf("C", "UC", "R", "L", "SR", "SEC", "TR")
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                )
                {
                    rarityList.forEach{rarity ->
                        val inRarity = rarity in splitRarity
                        FilterSquare(
                            text = rarity,
                            selected = inRarity,
                            onClick = { viewModel.toggleRarity(rarity)}
                        )
                    }

                }

                Text(text = "Set", color = MaterialTheme.colorScheme.onSurface, style = MaterialTheme.typography.labelMedium,modifier = Modifier.padding(bottom = 8.dp, top = 4.dp) )
                val selectedSets by viewModel.cardS.collectAsState()
                val splitSets = remember(selectedSets) {
                    selectedSets.split(" ").filter { it.isNotBlank() }.toSet()
                }
                val setList = listOf("OP-01", "OP-02", "OP-03", "OP-04", "OP-05", "OP-06", "OP-07","EB-01","OP-08","OP-09", "OP-10", "OP-11","EB-02","OP-12")
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                )
                {
                    setList.forEach{set ->
                        val inSet = set in splitSets
                        FilterSquare(
                            text = set,
                            selected = inSet,
                            onClick = { viewModel.toggleSet(set)}
                        )
                    }

                }

            }

        }
    }
}
@Composable
fun FilterSquare(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    val borderColor = if (selected) MaterialTheme.colorScheme.onSurface else Color.Transparent
    val boxColor = when(text){
        "Red" -> Color(0xFFE84A4A)
        "Blue" -> Color(0xBA3499F1)
        "Green" -> Color(0xC64AC54E)
        "Yellow" -> Color(0xFFB0A253)
        "Black" -> Color.Black
        "Purple" -> Color(0xE49E59B0) // Material purple
        else -> MaterialTheme.colorScheme.secondaryContainer
    }
    val boxColorS = when(text){
        "Red" -> Color(0xFFF10505)
        "Blue" -> Color(0xFF3499F1)
        "Green" -> Color(0xFF37C43B)
        "Yellow" -> Color(0xFFE8C725)
        "Black" -> Color.Black
        "Purple" -> Color(0xFF8F25A6) // Material purple
        else -> MaterialTheme.colorScheme.tertiaryContainer
    }
    val textColor = if (selected) MaterialTheme.colorScheme.onSurface else Color(0xFFAFA6A6)
    val background = if (selected) boxColorS else boxColor
    Box(
        modifier = Modifier
            .padding(bottom = 4.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(background)
            .border(2.dp, borderColor, RoundedCornerShape(8.dp))
            .clickable { onClick() }
            .height(35.dp)
            .width(55.dp),

        contentAlignment = Alignment.Center,

    ) {

        Text(text = text, color = textColor, style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp) )
    }
}