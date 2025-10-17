package com.rixosys.game.ui.game

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.materialIcon
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.key.Key.Companion.R
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import gamopedia.game.ui.generated.resources.Res
import gamopedia.game.ui.generated.resources.compose_multiplatform
import gamopedia.game.ui.generated.resources.favorite_24
import gamopedia.game.ui.generated.resources.favourite
import gamopedia.game.ui.generated.resources.favourites
import gamopedia.game.ui.generated.resources.search_ic
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import org.koin.compose.viewmodel.koinViewModel

@Composable
fun GameScreen(modifier: Modifier= Modifier, onFavoriteClicked:()-> Unit, onSearchClicked:()-> Unit){
    val viewModel = koinViewModel<GameViewModel>()
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    GameScreenContent(uiState = uiState.value, modifier = modifier, onFavoriteClicked = onFavoriteClicked, onSearchClicked = onSearchClicked)
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun GameScreenContent(
    uiState: GameScreen.UiState,
    modifier: Modifier= Modifier,
    onFavoriteClicked:()-> Unit,
    onSearchClicked:()-> Unit
){
    Scaffold(
        modifier=modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text("Gamopedia")
                },
                actions = {

                    IconButton(onClick = onSearchClicked) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            modifier = Modifier.size(24.dp),
                            tint = Color.Black
                        )
                    }
                    IconButton(onClick = onFavoriteClicked) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = "Add to Favourites",
                            modifier = Modifier.size(24.dp),
                            tint = Color.Black
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }) {


        if(uiState.isLoading){
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        if(uiState.error.isNotBlank()){
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = uiState.error)
            }
        }

        Column(
            modifier= Modifier.fillMaxSize()
        ) {
            Spacer(modifier= Modifier.height(60.dp))
            uiState.data?.let{data->
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    items(data) {
                        Card (
                            modifier= Modifier.padding(12.dp),
                            shape = RoundedCornerShape(12.dp),
                            ){
                            Box(modifier= Modifier.fillMaxSize()){
                                AsyncImage(
                                    model = it.imageUrl,
                                    contentDescription = null,
                                    modifier= Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                                Box(
                                    modifier= Modifier
                                        .padding(horizontal = 12.dp, vertical = 12.dp)
                                        .background(color = Color.White, shape = RoundedCornerShape(12.dp))
                                        .align(Alignment.BottomCenter)
                                        .fillMaxWidth()
                                )
                                {
                                    Text(
                                        text = it.name ,
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


