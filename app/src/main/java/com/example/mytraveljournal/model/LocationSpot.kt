package com.example.mytraveljournal.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Data class for one location in my journal.
 * I use @Parcelize so I can pass this object between Activities.
 */
@Parcelize
data class LocationSpot(
    val id: Int,               // unique id (not used much here, but handy)
    val name: String,          // title shown to the user
    val place: String,         // city / country text
    val lastVisited: String,   // simple date string (YYYY-MM-DD)
    val rating: Float,         // 0..5 for RatingBar
    val visitedBefore: Boolean,// used by the checkbox/switch
    val imageResId: Int        // drawable resource id
) : Parcelable