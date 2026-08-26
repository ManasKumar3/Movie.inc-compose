package com.example.movieinc.ui

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movieinc.api.Movie
import com.example.movieinc.api.Person
import com.example.movieinc.api.SearchResult
import com.example.movieinc.api.TvShow

@Composable
fun Carousel(title: String, rowItems: List<Any?>, onItemClick: (type: String, id: Int) -> Unit) {
    Text(
        text = title,
        fontSize = 24.sp,
        color = Color.White,
        style = MaterialTheme.typography.titleLarge,
    )
    Spacer(modifier = Modifier.height(8.dp))
    LazyRow(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(rowItems) { item ->
            val url: String?
            val name: String?
            val year: String?
            val typeString: String
            val id : Int

            when (item) {
                is Movie -> {
                    url = item.poster_path
                    name = item.title
                    year = item.release_date?.takeIf { it.length >= 4 }?.substring(0, 4)
                    typeString = "movie"
                    id = item.id ?: 0
                }
                is TvShow -> {
                    url = item.poster_path
                    name = item.name
                    year = item.first_air_date?.takeIf { it.length >= 4 }?.substring(0, 4)
                    typeString = "tv"
                    id = item.id ?: 0
                }
                is SearchResult -> {
                    url = item.poster_path ?: item.profile_path
                    name = item.title ?: item.name
                    typeString = item.media_type.toString()
                    year = item.first_air_date?.takeIf { it.length >= 4 }?.substring(0, 4) ?: item.release_date?.takeIf { it.length >= 4 }?.substring(0, 4)
                    id = item.id ?: 0
                }
                is Person -> {
                    url = item.profile_path
                    name = item.name
                    year = null
                    typeString = item.media_type.toString()
                    id = item.id ?: 0
                }
                else -> {
                    url = null
                    name = "Unknown"
                    year = null
                    id = 0
                    typeString = "unknown"
                }
            }
            ItemCard(
                modifier = Modifier
                    .width(200.dp),
                imageModifier = Modifier
                    .width(200.dp)
                    .clip(RoundedCornerShape(8.dp)),
                url = url,
                name = name,
                year = year,
                character = null,
                onClick = {
                    Log.d("ContentRow_ItemCard_onClick", "ItemCard clicked inside ContentRow. Type: $typeString, ID: $id") // Log #1
                    if (id != 0 && typeString != "unknown") {
                        Log.d("ContentRow_Calling_onItemClick", "Calling onItemClick for Type: $typeString, ID: $id") // Log #2
                        onItemClick(typeString, id) // This calls the lambda from HomePage/Nav
                    } else {
                        Log.w("ContentRow_Invalid_Click", "Invalid item for click. Type: $typeString, ID: $id") // Log #3
                    }
                }
            )
        }
    }
    Spacer(modifier = Modifier.height(16.dp))
}