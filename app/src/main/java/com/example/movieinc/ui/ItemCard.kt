package com.example.movieinc.ui

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.movieinc.R
import com.example.movieinc.api.Constants

@Composable
fun ItemCard(modifier: Modifier = Modifier,imageModifier: Modifier = Modifier, url: String?, name: String?, year: String?,character: String?, onClick: () -> Unit) {
    Column(
        modifier = modifier
            .clickable(
                onClick = {
                    Log.d("ItemCard", "Clicked on item: $name")
                    onClick()
                }
            ),
        horizontalAlignment = Alignment.Start
    ) {
        if (url == "" || url == null) {
            Image(
                painter = painterResource(id = R.drawable.ic_poster_placeholder),
                contentDescription = null,
                modifier = imageModifier,
                alignment = Alignment.Center
            )
        } else {
            AsyncImage(
                model = Constants.imageBaseUrl + "w500" + url,
                contentDescription = null,
                modifier = imageModifier,
                alignment = Alignment.Center
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        if (name != null) {
            Text(
                text = name,
                fontSize = 18.sp,
                color = Color.White,
                textAlign = TextAlign.Start
            )
            Spacer(modifier = Modifier.height(4.dp))
        }

        if (year != null) {
            Text(
                text = year,
                fontSize = 16.sp,
                color = Color.Gray,
                textAlign = TextAlign.Start
            )
            Spacer(modifier = Modifier.height(4.dp))
        }

        if(character != null) {
            Text(
                text = character,
                fontSize = 16.sp,
                color = Color.Gray,
                textAlign = TextAlign.Start
            )
            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}