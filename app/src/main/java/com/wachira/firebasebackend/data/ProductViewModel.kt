package com.wachira.firebasebackend.data

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation.NavHostController
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.storage.FirebaseStorage
import com.wachira.firebasebackend.models.Product
import com.wachira.firebasebackend.navigation.ROUTE_LOGIN
import com.wachira.firebasebackend.navigation.ROUTE_VIEW_PRODUCTS

class ProductViewModel(var navController: NavHostController, var context: Context) {
    var authViewModel: AuthViewModel = AuthViewModel(navController, context)

    init {
        if (!authViewModel.isLoggedIn()) {
            navController.navigate(ROUTE_LOGIN)
        }
    }

    fun uploadProduct(name: String, quantity: String, price: String, filePath: Uri) {
        val productId = System.currentTimeMillis().toString()
        val storageRef = FirebaseStorage.getInstance().getReference().child("Products/$productId")

        storageRef.putFile(filePath).addOnCompleteListener {
            if (it.isSuccessful) {
                storageRef.downloadUrl.addOnSuccessListener { uri ->
                    val imageUrl = uri.toString()
                    val product = Product(name, quantity, price, imageUrl, productId)
                    val dbRef = FirebaseDatabase.getInstance().getReference().child("Products/$productId")
                    dbRef.setValue(product).addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(context, "Success", Toast.LENGTH_SHORT).show()
                            navController.navigate(ROUTE_VIEW_PRODUCTS)
                        } else {
                            Toast.makeText(context, "Error", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            } else {
                Toast.makeText(context, "Error", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun allProducts(
        product: MutableState<Product>,
        products: SnapshotStateList<Product>
    ): SnapshotStateList<Product> {
        val ref = FirebaseDatabase.getInstance().getReference().child("Products")
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                products.clear()
                for (snap in snapshot.children) {
                    val retrievedProduct = snap.getValue(Product::class.java)
                    product.value = retrievedProduct!!
                    products.add(retrievedProduct)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, "DB locked", Toast.LENGTH_SHORT).show()
            }
        })
        return products
    }

    fun deleteProduct(productId: String) {
        val ref = FirebaseDatabase.getInstance().getReference().child("Products/$productId")
        ref.removeValue()
        Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show()
    }

    fun updateProduct(name: String, quantity: String, price: String, id: String, imageUrl: String) {
        val updateRef = FirebaseDatabase.getInstance().getReference().child("Products/$id")
        val product = Product(name, quantity, price, imageUrl, id)
        updateRef.setValue(product).addOnCompleteListener {
            if (it.isSuccessful) {
                Toast.makeText(context, "Update successful", Toast.LENGTH_SHORT).show()
                navController.navigate(ROUTE_VIEW_PRODUCTS)
            } else {
                Toast.makeText(context, "Update failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
