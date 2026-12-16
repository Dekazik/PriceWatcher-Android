package com.example.pricewatcher_android.ui.products

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProductsScreen(productsViewModel: ProductsViewModel) {
    val products by productsViewModel.products.collectAsState()

    LazyColumn (
        modifier = Modifier.padding(top = 24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) { items(products){ product ->
        Card {
            Column(modifier = Modifier.padding(8.dp)) {
                Text("Name: ${ product.name }")
                Text("Price: ${product.price} €")
                Text("TargetPrice: ${product.targetPrice} €")
            }

        }

    } }
}
