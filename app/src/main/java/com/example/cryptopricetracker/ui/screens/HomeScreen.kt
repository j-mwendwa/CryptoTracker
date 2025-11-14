package com.example.cryptopricetracker.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.cryptopricetracker.ui.viewmodel.CryptoviewModel

@Composable
fun HomeScreen(viewModel: CryptoviewModel = viewModel()){
    val cryptos =viewModel.cryptoState.collectAsState()
    val loading = viewModel.loading.collectAsState()
    val error = viewModel.error.collectAsState()

    when {
        loading.value -> {
            CircularProgressIndicator()
        }
        error.value != null -> {
            Text(text = error.value!!)
        }
        else -> {
            LazyColumn {
                items(cryptos.value){coin ->
                    Row (modifier = Modifier.fillMaxWidth()) {
                        AsyncImage(
                            model = coin.image,
                            contentDescription = null,
                            modifier = Modifier.size(40.dp)
                        )
                        Spacer(Modifier.width(16.dp))

                        Column{
                            Text(coin.name)
                            Text("${coin.current_price} USD")
                        }
                    }
                }
            }
        }
    }
}