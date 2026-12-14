
package com.example.currencycompanion.data.repository

import com.example.currencycompanion.data.firebase.FirebaseManager
import com.example.currencycompanion.data.model.Trip
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class TravelRepository(
    private val db: FirebaseFirestore = FirebaseManager.firestore
) {

    // Save a trip to Firestore
    suspend fun saveTrip(userId: String, trip: Trip): String {
        val document = db.collection("users")
            .document(userId)
            .collection("trips")
            .document()

        val tripToSave = trip.copy(tripId = document.id)

        document.set(tripToSave).await()

        return document.id
    }

    // Retrieve trips from Firestore
    suspend fun getTrips(userId: String): List<Trip> {
        val snapshot = db.collection("users")
            .document(userId)
            .collection("trips")
            .get()
            .await()

        return snapshot.documents.mapNotNull { document ->
            document.toObject(Trip::class.java)
        }
    }
}
