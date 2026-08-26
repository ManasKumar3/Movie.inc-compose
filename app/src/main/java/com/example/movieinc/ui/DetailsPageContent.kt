package com.example.movieinc.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.movieinc.R
import com.example.movieinc.api.Cast
import com.example.movieinc.api.Constants
import com.example.movieinc.utils.formatReleaseDate

@Composable
fun DetailsPageContent(modifier: Modifier = Modifier, posterPath: String?, title: String?, releaseDate: String?, imdbRating: Double?, genres: String?, tagLine: String?, summary: String?, castList: List<Cast?>, onItemClicked: (type: String, id: Int) -> Unit) {
    Column(
        modifier = modifier
    ) {
        if(posterPath == null || posterPath == "") {
            Image(
                painter = painterResource(id = R.drawable.ic_poster_placeholder),
                contentDescription = null,
                modifier = Modifier
                    .border(
                        width = 2.dp,
                        color = Color.Transparent,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .height(450.dp)
                    .clip(RoundedCornerShape(16.dp)),
                alignment = Alignment.Center
            )
        } else {
            AsyncImage(
                model = Constants.imageBaseUrl + "w500" + posterPath,
                contentDescription = null,
                modifier = Modifier
                    .border(
                        width = 2.dp,
                        color = Color.Transparent,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .height(450.dp)
                    .clip(RoundedCornerShape(16.dp)),
                alignment = Alignment.Center
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        title?.let {
            Text(
                text = it,
                fontSize = 24.sp,
                color = Color.White,
                textAlign = TextAlign.Start
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
        Text(
            text = formatReleaseDate(releaseDate),
            fontSize = 16.sp,
            color = Color.LightGray,
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "IMDB Rating: ${String.format("%.1f", imdbRating)}",
            fontSize = 16.sp,
            color = Color.LightGray,
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = genres.toString(),
            fontSize = 16.sp,
            color = Color.LightGray,
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Summary",
            fontSize = 18.sp,
            color = Color.White,
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(8.dp))
        tagLine.let {
            Text(
                text = "\"$it\"",
                fontSize = 18.sp,
                color = Color.White,
                textAlign = TextAlign.Start
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
        Text(
            text = summary.toString(),
            fontSize = 16.sp,
            color = Color.White,
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(16.dp))
        if(castList.isNotEmpty()) {
            Text(
                text = "Cast",
                fontSize = 18.sp,
                color = Color.White,
                textAlign = TextAlign.Start
            )
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(
                modifier = Modifier
                        .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(items = castList) { item ->
                    ItemCard(
                        modifier = Modifier
                            .width(150.dp),
                        imageModifier = Modifier
                            .border(
                                width = 1.dp,
                                color = Color.Transparent,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .width(150.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        url = item?.profile_path,
                        name = item?.name,
                        year = null,
                        character = item?.character,
                        onClick =  {
                            item?.id?.let { id ->
                                onItemClicked("person", id)
                            }
                        }
                    )
                }
            }
        }
    }
}
