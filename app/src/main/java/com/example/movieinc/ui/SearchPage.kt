package com.example.movieinc.ui

import android.R
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movieinc.api.TmdbViewModel

@Composable
fun SearchPage(viewModel: TmdbViewModel, onBackButtonClick: () -> Unit, onItemClick: (type: String, id: Int) -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    val searchResult by viewModel.multiSearchResult.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.clearSearch()
    }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TextField(
                value = searchQuery,
                onValueChange = {
                    searchQuery = it
                    viewModel.fetchMultiSearchResults(it)
                                },
                modifier = Modifier
                    .padding(top = 16.dp)
                    .padding(16.dp)
                    .fillMaxWidth(),
                singleLine = true,
                placeholder = { Text("Search", color = Color.White, fontSize = 16.sp) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        modifier = Modifier.size(40.dp),
                        tint = Color.White
                    )
                },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = null,
                        modifier = Modifier
                            .clickable(onClick = {
                                if (searchQuery != "") {
                                    searchQuery = ""
                                    viewModel.clearSearch()
                                } else {
                                    onBackButtonClick()
                                }
                            })
                            .size(40.dp),
                        tint = Color.White
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.DarkGray,
                    unfocusedContainerColor = Color.DarkGray,
                    disabledContainerColor = Color.DarkGray,
                    cursorColor = Color.White,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                shape = RoundedCornerShape(16.dp)
            )
        },
        containerColor = Color.Black,
    ) { innerPadding ->
        val isLoading = searchQuery != "" && searchResult.isEmpty()
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if(isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = Color.White
                )
            } else {
                if(searchResult.isNotEmpty()) {
                    Column(modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                    ) {
                        Text(
                            text = "RESULTS",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(3),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(searchResult.sortedByDescending { it?.popularity }) { result ->
                                ItemCard(
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    imageModifier = Modifier
                                        .fillMaxWidth()
                                        .height(180.dp)
                                        .clip(RoundedCornerShape(8.dp)),
                                    url = result?.poster_path,
                                    name = result?.title ?: result?.name,
                                    year = null,
                                    onClick = { onItemClick(result?.media_type.toString(),
                                        result?.id ?: 0
                                    ) },
                                    character = null
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}