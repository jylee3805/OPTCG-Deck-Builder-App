package com.example.optcgtracker.pages

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.optcgtracker.AppViewModelProvider
import com.example.optcgtracker.R
import com.example.optcgtracker.data.Cards
import androidx.compose.ui.platform.LocalContext


@Composable
fun CardInfo(
    cardId:String,
    windowSize: WindowWidthSizeClass,
    onButtonClicked: () -> Unit,
    modifier:Modifier,
    viewModel: CardInfoViewModel = viewModel(factory = AppViewModelProvider.Factory)
){

    viewModel.updateCardI(cardId)

    Column(
        modifier = modifier
            .padding(bottom = 30.dp)
            .background(color = MaterialTheme.colorScheme.secondaryContainer)
    ){
        when (windowSize) {
            WindowWidthSizeClass.Compact -> {
                topTitle(
                    onClicked = { onButtonClicked() },
                    title = viewModel.cardI.cardName.replace(Regex("\\([^)]*\\)"), ""),
                    modifier = Modifier
                )
                content(card = viewModel.cardI, modifier = Modifier)
                desc(viewModel.cardI)
                Rarity(viewModel.cardI)
                pricetrends(viewModel.cardI)
            }

            WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> {
                topTitle(
                    onClicked = { onButtonClicked() },
                    title = viewModel.cardI.cardName.replace(Regex("\\([^)]*\\)"), ""),
                    modifier = Modifier
                )
                Row{
                    content(card = viewModel.cardI, modifier = Modifier.weight(3f))
                    Column(Modifier.weight(2f)){
                        desc(viewModel.cardI)
                        Rarity(viewModel.cardI)
                        pricetrends(viewModel.cardI)
                    }

                }

            }
        }
    }



}

@Composable
fun desc(
    card: Cards
){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(MaterialTheme.colorScheme.background,shape = RoundedCornerShape(4.dp))
            .padding(10.dp)
    ) {
        Icon(
            painter = painterResource(R.drawable.descriptionicon),
            contentDescription = "Filter",
            modifier = Modifier
                .padding(end = 5.dp)
                .size(20.dp),

            )
        Text(
            text = card.cardText?:"N/A",
            modifier = Modifier,

            style = MaterialTheme.typography.bodyMedium
        )
    }


}

@Composable
fun Rarity(
    card: Cards,
){
    val rarityText: String? = when {
        card.cardName.contains("(Manga)") -> "MANGA"
        card.cardName.contains("(Wanted Poster)") -> "WANTED POSTER"
        card.cardName.contains("(SP)") -> "(SP) SPECIAL RARE"
        card.cardName.contains("(TR)") -> "(TR) TREASURE RARE"
        card.cardName.contains("(Alternate Art)") || card.cardName.contains("(Parallel)") -> "ALTERNATE ART"
        else -> null
    }

    rarityText?.let {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 8.dp, end = 8.dp)
                .background(MaterialTheme.colorScheme.background,shape = RoundedCornerShape(4.dp))
                .padding(10.dp)
        ){
            Icon(
                painter = painterResource(R.drawable.pricetrendicon),
                contentDescription = "Filter",
                modifier = Modifier
                    .padding(end = 10.dp)
                    .size(20.dp),

                )
            Text(
                text = rarityText,
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.tertiaryContainer,shape = RoundedCornerShape(4.dp))
                    .padding(5.dp),
                style = MaterialTheme.typography.bodySmall
            )

        }
    }

}
@Composable
fun content(
    card: Cards,
    modifier:Modifier
){
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min) // 👈 makes children equal height
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)

    ){
        cardHolder(
            card = card,
            modifier = Modifier
            .weight(3f)
            .aspectRatio(63f / 88f)
            .fillMaxHeight()
        )
        Column(
            modifier=Modifier
                .weight(2f)
                .fillMaxHeight()
                .background(color = MaterialTheme.colorScheme.background,shape = RoundedCornerShape(4.dp))
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ){
            Text(text =  card.cardName.replace(Regex("\\([^)]*\\)"), "").trim(), textAlign = TextAlign.Center, style = MaterialTheme.typography.labelMedium)
            Text(text = card.cardSetId,style = MaterialTheme.typography.labelSmall , modifier = Modifier.background(MaterialTheme.colorScheme.tertiaryContainer,shape = RoundedCornerShape(4.dp)).padding(6.dp))
            Text(text = card.cardType,style = MaterialTheme.typography.bodyMedium)
            Text(text = "TYPE:",style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(top = 15.dp))
            Text(text = card.subTypes?:"NULL",textAlign = TextAlign.Center,style = MaterialTheme.typography.bodySmall)
            Text(text = "POWER:",style = MaterialTheme.typography.labelSmall,modifier = Modifier.padding(top = 5.dp))
            Text(text = card.cardPower?:"0",style = MaterialTheme.typography.bodySmall)
            Text(text = "COUNTER:",style = MaterialTheme.typography.labelSmall,modifier = Modifier.padding(top = 5.dp))
            Text(text = card.counterAmount.toString(),style = MaterialTheme.typography.bodySmall)
            Spacer(Modifier.weight(1f))
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(30.dp) // fixed circle size
                        .background(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(20.dp)
                        ),
                    contentAlignment = Alignment.Center // center the text inside
                ) {
                    Text(
                        text = if (card.cardType == "Leader") card.life.toString() else card.cardCost.toString(),
                        style = MaterialTheme.typography.labelSmall,
                        textAlign = TextAlign.Center,
                    )
                }
                Spacer(Modifier.weight(1f))
                Text(
                    text = card.rarity?:"N/A",
                    style = MaterialTheme.typography.labelMedium,
                    textAlign = TextAlign.Center,
                )
                Spacer(Modifier.weight(1f))
                Box(
                    modifier = Modifier
                        .size(30.dp), // fixed circle size

                    contentAlignment = Alignment.Center // center the text inside
                ) {
                    Image(
                        painter = painterResource(R.drawable.range),
                        contentDescription = "Filter",
                        modifier = Modifier
                            .padding(start = 4.dp)

                    )
                }
            }
        }
    }
}

@Composable
fun pricetrends(
    card: Cards,
){
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(MaterialTheme.colorScheme.background,shape = RoundedCornerShape(4.dp))
            .padding(10.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.pricetrendicon),
                contentDescription = "Filter",
                modifier = Modifier
                    .padding(end = 5.dp)
                    .size(20.dp),

                )
            Text(text = "Price Trends", style = MaterialTheme.typography.bodyMedium)
        }

        Row(
            modifier = Modifier
                .padding(start = 25.dp, end = 25.dp)
        ){
            Column(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.tertiaryContainer,shape = RoundedCornerShape(4.dp))
                    .padding(12.dp)
                    .weight(1f)
            ) {
                val marketPrice = card.marketPrice
                val inventoryPrice = card.inventoryPrice
                Row(Modifier.padding(bottom = 3.dp)){
                    Text(
                        text = "Market Price:",
                        style = MaterialTheme.typography.labelSmall,
                    )
                    Spacer(Modifier.weight(1f))
                    Text(
                        text = "$$marketPrice",
                        style = MaterialTheme.typography.labelSmall,
                    )
                }
                Row{
                    Text(
                        text = "Inventory Price:",
                        style = MaterialTheme.typography.labelSmall,
                    )
                    Spacer(Modifier.weight(1f))
                    Text(
                        text = "$$inventoryPrice",
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }

           // Spacer(Modifier.weight(1f))
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(start = 10.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.ebay_logo),
                    contentDescription = "Filter",
                    modifier = Modifier
                        .width(65.dp)
                        .height(23.dp)

                        .border(BorderStroke(.5.dp, MaterialTheme.colorScheme.onSurface), RoundedCornerShape(4.dp))
                        .clickable {  }
                        .padding(4.dp)
                        .clickable{
                            val url = "https://www.ebay.com/sch/i.html?_nkw=${Uri.encode(card.cardName)}+${Uri.encode(card.cardSetId)}"
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                        }
                    )
                Image(
                    painter = painterResource(R.drawable.tcgp),
                    contentDescription = "Filter",
                    modifier = Modifier
                        .width(65.dp)
                        .height(23.dp)
                        .border(BorderStroke(.5.dp, MaterialTheme.colorScheme.onSurface), RoundedCornerShape(4.dp))
                        .clickable {
                            val url = "https://www.tcgplayer.com/search/all/product?q=${Uri.encode(card.cardName)}+${Uri.encode(card.cardSetId)}"
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                        }
                        .padding(4.dp),

                    )
            }


        }


    }


}


