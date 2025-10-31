package com.example.optcgtracker.pages


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.optcgtracker.AppViewModelProvider
import com.example.optcgtracker.R
import com.example.optcgtracker.data.Cards
import com.example.optcgtracker.data.Deck


@Composable
fun DecksPage(
    modifier: Modifier = Modifier,
    viewModel: DecksViewModel = viewModel(factory = AppViewModelProvider.Factory),
    navController: NavController,
) {

    val deckUiState by viewModel.deckUiState.collectAsState()
    Column(
        modifier = modifier
            .background(MaterialTheme.colorScheme.secondaryContainer)
    )
    {
        topbar()
        DeckLists(deckUiState.deckList, modifier = modifier,navController,viewModel)

    }

}

@Composable
fun topbar(

) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = MaterialTheme.colorScheme.background)
            .padding(top = 5.dp,bottom = 15.dp, start = 15.dp, end = 15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painter = painterResource(R.drawable.appiconofficial2), contentDescription = "Icon", modifier = Modifier.size(30.dp).scale(1.2f))
        Spacer(Modifier.weight(1f))
        Text(text = "OPTCG DECKS")
        Spacer(Modifier.weight(1f))
        Icon(imageVector = Icons.Default.Star, contentDescription = "Icon")

    }
}

@Composable
fun DeckLists(deckList:List<Deck>, modifier: Modifier = Modifier, navController: NavController, viewModel: DecksViewModel){
    Box(
          modifier = Modifier

    ){
        LazyVerticalGrid(
            columns = GridCells.Adaptive(300.dp),
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.secondaryContainer)
                .padding(start = 6.dp, end = 6.dp),
            contentPadding = PaddingValues(
                top = 16.dp,
                bottom = 80.dp // extra scrollable space at the bottom
            )
        ) {
            items(deckList) { deck ->
                DeckCard(
                    modifier =  Modifier
                        .fillMaxWidth()
                        .height(130.dp)
                        .padding(bottom = 10.dp, start = 10.dp, end = 10.dp),
                    viewModel = viewModel,
                    deck = deck,
                    navController
                )
            }


        }
        FloatingActionButton(
            onClick = { navController.navigate("deck_creation/-1")},
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp),
            containerColor = MaterialTheme.colorScheme.background
        ) {
            Icon(Icons.Filled.Add, "Floating action button.")
        }

    }



}

@Composable
fun DeckCard(modifier: Modifier = Modifier, viewModel: DecksViewModel, deck:Deck, navController: NavController){
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable {  navController.navigate("deck_creation/${deck.id}") },
        colors = CardColors(containerColor = MaterialTheme.colorScheme.background, contentColor = MaterialTheme.colorScheme.background, disabledContentColor = MaterialTheme.colorScheme.background, disabledContainerColor = MaterialTheme.colorScheme.background),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
    )
    {
        Row(
            modifier = Modifier
                .padding(8.dp)
                .background(color = MaterialTheme.colorScheme.background)

        )
        {
            cardHolder(
                card = deck.leader?: Cards("","","","","","","","","","","",0,"","",0.0,0.0,"","",""),
                modifier = Modifier
                    .fillMaxHeight()
                    .aspectRatio(63f / 88f),
            )
            Column(
                modifier = Modifier
                    .padding(start = 20.dp)
            )
            {
                Text(text = deck.name?:"",style = MaterialTheme.typography.labelSmall.copy(color = MaterialTheme.colorScheme.onSurface, fontSize = 12.sp), textAlign = TextAlign.Center,modifier = Modifier.padding(top = 5.dp, bottom = 10.dp))
                Text(text = deck.leader?.cardName?.replace(Regex("\\([^)]*\\)"), "")?.trim()?:" unknown", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold, fontSize = 10.sp), modifier = Modifier.padding(bottom = 4.dp))
                Text(text = deck.leader?.cardSetId?:"",style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp,color = MaterialTheme.colorScheme.onSurface) , modifier = Modifier.background(MaterialTheme.colorScheme.tertiaryContainer,shape = RoundedCornerShape(4.dp)).padding(4.dp))
                var totalPrice by remember { mutableStateOf(0.0) }
                viewModel.findCardPrice(deck) { price ->
                    totalPrice = price
                }
                Text(text = "Price: $%.2f".format(totalPrice),textAlign = TextAlign.Center,style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontStyle = FontStyle.Italic,color = MaterialTheme.colorScheme.onSurface), modifier = Modifier.padding(top = 4.dp))
                Row{
                    Spacer(Modifier.weight(1f))
                    val total = deck.cardEntries
                        .sumOf { it.amount }
                    Text(
                        text = "$total / 50",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurface),
                        modifier = Modifier
                            .background(MaterialTheme.colorScheme.tertiaryContainer,shape = RoundedCornerShape(4.dp))
                            .padding(4.dp)
                    )
                }
            }

        }
    }

}








