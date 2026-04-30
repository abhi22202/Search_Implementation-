package com.example.neso_search.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.neso_search.viewmodel.UiState
import com.example.neso_search.viewmodel.UserViewModel
@Composable
fun Screen (){
    val viewModel : UserViewModel = viewModel()
    val state = viewModel.state.collectAsState()
    Column(
        modifier = Modifier.fillMaxWidth().padding(56.dp)

    ) {
        val queryText = remember { mutableStateOf("") }

        TextField(
            value = queryText.value,
            onValueChange = {
                queryText.value = it
                viewModel.onQueryChange(it)
            },
            label = { Text("Search") }
        )
        when (val result = state.value ){
            is UiState.Loading ->{
                Text("Loading")
            }

            is UiState.Success -> {
                LazyColumn(
                    modifier = Modifier.padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    items(result.data){
                            user-> Text("${user.name} - ${user.email}")
                    }
                }
            }
            is UiState.Error ->{
                Text(result.message)
            }
        }
    }

}

