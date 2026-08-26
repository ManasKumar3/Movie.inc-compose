package com.example.movieinc.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.movieinc.R
import com.example.movieinc.api.CastCombined
import com.example.movieinc.api.Constants
import com.example.movieinc.api.PersonDetailsResponse
import com.example.movieinc.api.Profile
import com.example.movieinc.utils.formatReleaseDate

@Composable
fun PersonPageContent(modifier: Modifier = Modifier, personDetails: PersonDetailsResponse?, personCredits: List<CastCombined?>, personImages: List<Profile?>, onItemClicked: (type: String, id: Int) -> Unit) {
    var isExpanded by remember { mutableStateOf(false) }
    var showReadMore by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
    ) {
        if(personDetails?.profile_path == null || personDetails.profile_path == "") {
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
                model = Constants.imageBaseUrl + "w500" + personDetails.profile_path,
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
        personDetails?.name?.let {
            Text(
                text = it,
                fontSize = 24.sp,
                color = Color.White,
                textAlign = TextAlign.Start
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
        Text(
            text = "Born: ${formatReleaseDate(personDetails?.birthday)}",
            fontSize = 16.sp,
            color = Color.LightGray,
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Popularity: ${personDetails?.popularity}",
            fontSize = 16.sp,
            color = Color.LightGray,
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(16.dp))
        
        personDetails?.biography?.let { biography ->
            if (biography.isNotEmpty()) {
                Text(
                    text = "Biography",
                    fontSize = 18.sp,
                    color = Color.White,
                    textAlign = TextAlign.Start
                )
                Spacer(modifier = Modifier.height(8.dp))
                Column {
                    Text(
                        text = biography,
                        fontSize = 16.sp,
                        color = Color.White,
                        textAlign = TextAlign.Start,
                        maxLines = if (isExpanded) Int.MAX_VALUE else 5,
                        overflow = TextOverflow.Ellipsis,
                        onTextLayout = { textLayoutResult ->
                            if (!isExpanded && textLayoutResult.hasVisualOverflow) {
                                showReadMore = true
                            }
                        }
                    )
                    if (showReadMore) {
                        Text(
                            text = if (isExpanded) "Read Less" else "Read More",
                            color = Color.Gray,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .padding(top = 4.dp)
                                .clickable { isExpanded = !isExpanded }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        if(personCredits.isNotEmpty()) {
            Text(
                text = "Known For",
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
                items(items = personCredits) {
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
                        url = it?.poster_path,
                        name = if(it?.media_type == "tv") it.original_name else it?.original_title,
                        year = null,
                        character = it?.character,
                        onClick =  {
                            onItemClicked(it?.media_type.toString(), it?.id ?: 0)
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
        if (personImages.isNotEmpty()) {
            Text(
                text = "Images",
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
                items(items = personImages) {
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
                        url = it?.file_path,
                        name = null,
                        year = null,
                        character = null,
                        onClick =  {

                        }
                    )
                }
            }
        }
    }
}
