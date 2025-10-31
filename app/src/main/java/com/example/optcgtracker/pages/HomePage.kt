@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.optcgtracker.pages
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.optcgtracker.R


@Composable
fun HomePage(
    onButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    ActualHome(onButtonClicked, modifier = Modifier.background(MaterialTheme.colorScheme.background))
}



@Composable
fun ActualHome(
    onButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
){
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally){
        Spacer(Modifier.weight(2.5f))
        Row(
            modifier = Modifier.padding(bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),

        ){

            Image(painter = painterResource(R.drawable.appiconofficial2),contentDescription = null,
                contentScale = ContentScale.Crop, modifier = Modifier.size(50.dp))
            Text("OPDECKS")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 10.dp, end = 10.dp, bottom = 16.dp)
                .background(color = Color.LightGray, shape = RoundedCornerShape(8.dp))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)

        ) {
            Icon(
                Icons.Default.Search,
                contentDescription = "Search",
                )

            Text(
                text = "Search One Piece TCG",
                textAlign = TextAlign.Start,
                modifier = Modifier
                    .weight(1f)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null, // disable ripple effect
                        onClick = {onButtonClicked()}
                    ),
                color = Color.Gray
            )

        }
        Spacer(Modifier.weight(5f))



    }


}

