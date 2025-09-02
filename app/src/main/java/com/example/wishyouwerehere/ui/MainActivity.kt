package com.example.wishyouwerehere.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.wishyouwerehere.data.SpotRepository
import com.example.wishyouwerehere.databinding.ActivityMainBinding
import com.example.wishyouwerehere.model.LocationSpot

// MainActivity is the first screen of the app
// It shows a grid of locations with image, title and rating
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // set up view binding so we can use views without findViewById
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // get the list of locations from the repository
        val items = SpotRepository.spots()

        // set up the RecyclerView as a 2-column grid
        binding.recycler.apply {
            layoutManager = GridLayoutManager(this@MainActivity, 2)
            adapter = LocationAdapter(items, ::openDetails)
        }
    }

    // when a card is clicked, this function starts DetailActivity
    // we pass the LocationSpot object using Parcelable
    private fun openDetails(spot: LocationSpot) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_SPOT, spot)
        }
        startActivity(intent)
    }
}