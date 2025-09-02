package com.example.wishyouwerehere.data

import com.example.wishyouwerehere.R
import com.example.wishyouwerehere.model.LocationSpot

// simple in-memory list for the assignment (no disk/db as required)
object SpotRepository {
    fun spots(): List<LocationSpot> = listOf(
        LocationSpot(
            id = 1,
            name = "Airbus A380",
            place = "Dubai, United Arab Emirates",
            lastVisited = "2024-08-13",
            rating = 3.6f,
            visitedBefore = true,
            imageResId = R.drawable.spot1
        ),
        LocationSpot(
            id = 2,
            name = "Anfield Stadium",
            place = "Liverpool, England",
            lastVisited = "2024-02-29",
            rating = 4.8f,
            visitedBefore = true,
            imageResId = R.drawable.spot2
        ),
        LocationSpot(
            id = 3,
            name = "Bosphorus",
            place = "Istanbul, Turkiye",
            lastVisited = "2024-08-27",
            rating = 5.0f,
            visitedBefore = true,
            imageResId = R.drawable.spot3
        ),
        LocationSpot(
            id = 4,
            name = "The Kop, Anfield",
            place = "Liverpool, England",
            lastVisited = "2024-02-29",
            rating = 4.8f,
            visitedBefore = true,
            imageResId = R.drawable.spot4
        )
    )
}