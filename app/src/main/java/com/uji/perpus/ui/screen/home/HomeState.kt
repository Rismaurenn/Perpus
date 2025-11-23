package com.uji.perpus.ui.screen.home


// State untuk HomeScreen
data class HomeState(    val searchQuery: String = "", // State untuk teks di SearchBar
                         val searchResults: List<String> = emptyList(), // Contoh hasil pencarian
                         val isLoading: Boolean = false
)

// Event dari HomeScreen
sealed class HomeEvent {
    // Event saat teks di SearchBar berubah
    data class OnSearchQueryChange(val query: String) : HomeEvent()
    // Event saat tombol search di keyboard ditekan
    object OnSubmitSearch : HomeEvent()
}
