package com.wachira.firebasebackend.ui.theme.screen.products

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import com.wachira.firebasebackend.data.ProductViewModel
import com.wachira.firebasebackend.models.Product
import com.wachira.firebasebackend.navigation.ROUTE_UPDATE_PRODUCT
import com.wachira.firebasebackend.ui.theme.FirebasebackendTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewProductsScreen(navController: NavHostController) {
    val context = LocalContext.current
    val productRepository = ProductViewModel(navController, context)
    val emptyProductState = remember { mutableStateOf(Product("", "", "", "", "")) }
    val emptyProductsListState = remember { mutableStateListOf<Product>() }

    val products = productRepository.allProducts(emptyProductState, emptyProductsListState)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Product List", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Red,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LazyColumn {
                items(products) { product ->
                    ProductItem(
                        product = product,
                        navController = navController,
                        productRepository = productRepository
                    )
                }
            }
        }
    }
}

@Composable
fun ProductItem(
    product: Product,
    navController: NavHostController,
    productRepository: ProductViewModel
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = rememberAsyncImagePainter(product.imageUrl),
                contentDescription = null,
                modifier = Modifier
                    .size(80.dp)
                    .padding(end = 16.dp),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.weight(1f)) {
                Text(text = product.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(text = "Qty: ${product.quantity}", color = Color.Gray)
                Text(text = "Price: ${product.price}", color = Color.Red, fontWeight = FontWeight.Medium)
            }

            IconButton(onClick = {
                navController.navigate("$ROUTE_UPDATE_PRODUCT/${product.id}")
            }) {
                Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.Blue)
            }

            IconButton(onClick = {
                productRepository.deleteProduct(product.id)
            }) {
                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ViewProductsScreenPreview() {
    FirebasebackendTheme {
        ViewProductsScreen(rememberNavController())
    }
}
