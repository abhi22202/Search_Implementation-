package com.example.neso_search.viewmodel

import androidx.lifecycle.ViewModel
import com.example.neso_search.data.User
import com.example.neso_search.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch

sealed class UiState{
    object Loading: UiState()
    data class Success (val data : List<User>) : UiState()
    data class Error (val message : String): UiState()
}


class UserViewModel: ViewModel() {
    private val userRepo = UserRepository()

    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state : StateFlow<UiState> = _state

    private val query = MutableStateFlow("")
    private var fullList : List<User> = emptyList()

    init {
        observeSearch()
        fetchUsers()
    }

    @OptIn(FlowPreview::class)
    private fun observeSearch(){
    viewModelScope.launch {
        query
            .debounce(300)
            .collect {
                text -> filterList(text)
            }
    }
    }

    fun onQueryChange(text:String){
        query.value = text
    }

    fun fetchUsers() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
               fullList = userRepo.getUsers()
                _state.value = UiState.Success(fullList)
            }catch (e: Exception){
                _state.value = UiState.Error("failed to fetch")
            }
        }
    }

    private fun filterList(query: String){
        val filtered = fullList.filter{
            it.name.contains(query,ignoreCase = true)
        }
        _state.value = UiState.Success(filtered)
    }

}


