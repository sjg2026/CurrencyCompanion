

package com.example.currencycompanion.data.firebase

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

object FirebaseManager {

    // Firebase Authentication
    private val auth: FirebaseAuth by lazy {
        FirebaseAuth.getInstance()
    }

    // Cloud Firestore
    val firestore: FirebaseFirestore by lazy {
        FirebaseFirestore.getInstance()
    }

    // Sign in anonymously and get the user's ID
    suspend fun signInAnonymously(): String {

        val currentUser = auth.currentUser

        if (currentUser != null) {
            return currentUser.uid
        }

        val result = auth.signInAnonymously().await()

        return result.user?.uid
            ?: throw Exception("Anonymous sign-in failed")
    }
}

