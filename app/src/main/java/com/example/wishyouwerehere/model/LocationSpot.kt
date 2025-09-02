package com.example.wishyouwerehere.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

// data class that we pass between screens
// @Parcelize makes it easy to put into Intent extras
@Parcelize
data class LocationSpot(
    val id: Int,
    val name: String,        // the title we show
    val place: String,       // city / country text
    val lastVisited: String, // simple string date is fine for this task
    val rating: Float,       // 0..5 for RatingBar
    val visitedBefore: Boolean, // this drives the Switch on the detail screen
    val imageResId: Int      // drawable resource for the image
) : Parcelable