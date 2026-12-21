package com.example.pricewatcher_android.ui.products

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun ProductsScreen(productsViewModel: ProductsViewModel) {
    val products by productsViewModel.products.collectAsState()
    var showDialog by remember {
        mutableStateOf(false)
    }
    var productName by remember { mutableStateOf("") }
    var productPrice by remember { mutableStateOf("") }
    var productTargetPrice by remember { mutableStateOf("") }
    var hasError by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var showEditDialog by remember { mutableStateOf(false) }
    var productId by remember { mutableStateOf<Int?>(null) }
    var editPrice by remember { mutableStateOf("")}


    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 24.dp)
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            Button(
                onClick = {
                    showDialog = true
                },
            ){
                Text("Add Product")
            }

            LazyColumn (
                modifier = Modifier
                    .weight(1f)
                    .padding(top = 24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) { items(
                items = products,
                key = { product -> product.id }
            )
            { product ->
                Card {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Text("Name: ${ product.name }")
                        Text("Price: ${product.price} €")
                        Text("TargetPrice: ${product.targetPrice} €")
                        Row(horizontalArrangement = Arrangement.SpaceBetween) {
                            Button(onClick = {
                                productId = product.id
                                editPrice = product.price.toString()
                                showEditDialog = true
                            }) {
                                Text("Edit")
                            }
                            Button(onClick = { productsViewModel.deleteProduct(product.id)}) {
                                Text("Delete")
                            }

                        }
                    }

                }

            } }
        }
    }


    if (showEditDialog){
        AlertDialog(
            onDismissRequest = {
                showEditDialog = false
            },
            title = {
                Text("Edit product")
            },
            text = {
                OutlinedTextField(
                    value = editPrice,
                    onValueChange = {
                        editPrice = it
                        hasError = false
                    },
                    label = { Text("New price") },

                    isError = hasError && editPrice.toDoubleOrNull() == null
                )
            },
            confirmButton = {
                Button(onClick = {
                    val newPrice = editPrice.toDoubleOrNull()
                    if(newPrice == null) {

                        hasError = true

                        scope.launch {
                            snackbarHostState.showSnackbar("Enter valid price")
                        }
                    }else{
                        productId?.let { id ->
                            productsViewModel.updatePrice(id, newPrice)
                        }
                        showEditDialog = false
                    }
                }){
                    Text("Save")
                }




            }
        )
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = {
                showDialog = false
            },
            title = {
                Text("Add new product")
            },
            text = {
                Column {

                    OutlinedTextField(
                        value = productName,
                        onValueChange = {
                            productName = it
                            hasError = false
                        },
                        label = { Text("Product name") },
                        isError = hasError && productName.isBlank()
                    )
                    OutlinedTextField(
                        value = productPrice,
                        onValueChange = {
                            productPrice = it
                            hasError = false
                        },
                        label = { Text("Product price") },
                        isError = hasError && productPrice.toDoubleOrNull() == null
                    )
                    OutlinedTextField(
                        value = productTargetPrice,
                        onValueChange = {
                            productTargetPrice = it
                            hasError = false
                        },
                        label = { Text("Product target price") },
                        isError = hasError && productTargetPrice.toDoubleOrNull() == null
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val price = productPrice.toDoubleOrNull()
                        val targetPrice = productTargetPrice.toDoubleOrNull()
                        if(price == null || targetPrice == null || productName.isBlank()){
                            scope.launch {
                                snackbarHostState
                                    .showSnackbar("Please enter valid product information")
                            }
                            hasError = true
                        } else{
                            productsViewModel.addProduct(
                                productName = productName,
                                productPrice = price,
                                productTargetPrice = targetPrice
                            )

                            productName = ""
                            productPrice = ""
                            productTargetPrice = ""
                            hasError = false
                            showDialog = false
                        }
                    }) {
                    Text("Add Product")
                }
            }
        )
    }
}
