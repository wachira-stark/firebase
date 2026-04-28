package com.wachira.firebasebackend.data

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.wachira.firebasebackend.models.User
//import com.wachira.firebasebackend.models.user
import com.wachira.firebasebackend.navigation.ROUTE_LOGIN

class AuthViewModel(var navController: NavHostController, var context: Context) {
    var mAuth: FirebaseAuth
    init {
        mAuth= FirebaseAuth.getInstance()
    }
    fun signup(fullname: String, email: String, password: String) {
        if (fullname.isBlank()||email.isBlank() || password.isBlank()) {

            Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()}
    else{
        mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener {
            if (it.isSuccessful) {
                val Userdata = User(fullname, email, password, userid = mAuth.currentUser!!.uid)
                val regRef = FirebaseDatabase.getInstance().getReference()
                    .child("Users/" + mAuth.currentUser!!.uid)
                regRef.setValue(Userdata).addOnCompleteListener {
                    if (it.isSuccessful) {
                        Toast.makeText(context, "Registration Successful", Toast.LENGTH_SHORT)
                            .show()
                        navController.navigate(ROUTE_LOGIN)
                    } else {
                        Toast.makeText(context, "Registration Failed" + it.exception!!.message, Toast.LENGTH_SHORT)
                            .show()
                    }
                }
                    }
                }
            }
        }
    }


//    private var mAuth: FirebaseAuth = FirebaseAuth.getInstance()
//
//    fun isLoggedIn(): Boolean {
//        return mAuth.currentUser != null
//    }
//
//    fun logout() {
//        mAuth.signOut()
//        navController.navigate(ROUTE_LOGIN)
//    }

