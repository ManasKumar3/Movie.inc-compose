package com.example.movieinc.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomePageBottomBar(modifier: Modifier = Modifier, contentList: List<String>, currentItem: Int, onClick : (Int) -> Unit) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.Top
    ) {
        contentList.forEachIndexed { index, content ->
            Column(
                modifier = Modifier.clickable(
                    onClick = {
                        if (index != currentItem) {
                            onClick(index)
                        }
                    }
                )
            ) {
                // TODO: Add icons
                Text(
                    text = content,
                    color = if (index == currentItem) Color.White else Color.Gray,
                    textAlign = TextAlign.Center,
                    fontSize = 24.sp
                )
            }

        }

    }
}