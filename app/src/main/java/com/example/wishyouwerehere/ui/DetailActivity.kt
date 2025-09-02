package com.example.wishyouwerehere.ui

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.wishyouwerehere.R
import com.example.wishyouwerehere.databinding.ActivityDetailBinding
import com.example.wishyouwerehere.model.LocationSpot

/**
 * DetailActivity
 * - Shows a single location with a big image and extra info.
 * - Uses our own MaterialToolbar (since the app theme has NoActionBar).
 * - Reads a LocationSpot from the Intent via Parcelable.
 */
class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_SPOT = "extra_spot"
    }

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ViewBinding for this screen
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Use our toolbar as the ActionBar so we can show a back arrow
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        // Clicking the back arrow should close this screen and return to the list
        binding.toolbar.setNavigationOnClickListener { finish() }

        // Get the Parcelable we passed from MainActivity
        val spot = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra(EXTRA_SPOT, LocationSpot::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<LocationSpot>(EXTRA_SPOT)
        }

        // If there's no data, just leave this screen
        if (spot == null) {
            finish()
            return
        }

        // Put the data into the views
        binding.heroImage.setImageResource(spot.imageResId)
        binding.title.text = spot.name
        binding.place.text = getString(R.string.location_place, spot.place)
        binding.lastVisited.text = getString(R.string.last_visited, spot.lastVisited)

        // Non-TextView widgets: RatingBar + CheckBox
        binding.ratingBar.rating = spot.rating
        binding.visitedCheckbox.isChecked = spot.visitedBefore

        // Show the spot name in the toolbar title too (looks nicer)
        supportActionBar?.title = spot.name
    }
}