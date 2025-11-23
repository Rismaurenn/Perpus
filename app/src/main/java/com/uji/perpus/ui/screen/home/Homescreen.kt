package com.uji.perpus.ui.screen.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.uji.perpus.R
import com.uji.perpus.ui.theme.PerpusTheme

@Composable
fun HomeScreen(
    homeViewModel: HomeViewModel = viewModel()
) {
    val state by homeViewModel.state.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        SearchBar(
            query = state.searchQuery,
            onQueryChange = { newQuery ->
                homeViewModel.onEvent(HomeEvent.OnSearchQueryChange(newQuery))
            },
            onSearch = {
                homeViewModel.onEvent(HomeEvent.OnSubmitSearch)
            }
        )
        // TODO: Tampilkan hasil pencarian atau konten beranda lainnya di sini
    }
}

@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    modifier: Modifier = Modifier
) {
    val keyboardController = LocalSoftwareKeyboardController.current

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        TextField(
            value = query,
            onValueChange = onQueryChange, // Hubungkan dengan event
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Cari buku favoritmu...") },
            leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = null) },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                disabledContainerColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
            ),
            singleLine = true,
            // Tambahkan keyboard options untuk menampilkan tombol search
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            // Aksi saat tombol search ditekan
            keyboardActions = KeyboardActions(onSearch = {
                onSearch()
                keyboardController?.hide() // Sembunyikan keyboard
            })
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopNavigation() {
    TopAppBar(
        title = {
            Image(
                painter = painterResource(id = R.drawable.logo_persigma),
                contentDescription = "Logo",
                modifier = Modifier.height(32.dp),
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
    )
}


