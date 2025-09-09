package com.example.mytraveljournal.data

import com.example.mytraveljournal.R
import com.example.mytraveljournal.model.LocationSpot

/**
 * Simple in-memory store.
 * I keep a shared mutable list so edits stick while the app is running.
 * The brief says "do not use persistent data", so memory is fine.
 */
object SpotRepository {

    // I keep the actual list here so both screens read/write the same data.
    private val _spots = mutableListOf(
        LocationSpot(1, "Airbus A380", "Dubai, United Arab Emirates", "2024-08-13", 3.6f, true, R.drawable.spot1),
        LocationSpot(2, "Anfield Stadium", "Liverpool, England", "2024-02-29", 4.8f, true, R.drawable.spot2),
        LocationSpot(3, "Bosphorus", "Istanbul, Turkiye", "2024-08-27", 5.0f, true, R.drawable.spot3),
        LocationSpot(4, "The Kop, Anfield", "Liverpool, England", "2024-02-29", 4.8f, true, R.drawable.spot4)
    )

    // Return the shared list (not a copy) so updates are visible.
    fun spots(): MutableList<LocationSpot> = _spots

    // Replace the item at a position after editing in the form.
    fun updateAt(position: Int, updated: LocationSpot) {
        if (position in _spots.indices) {
            _spots[position] = updated
        }
    }
}