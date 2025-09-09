package com.example.mytraveljournal.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.mytraveljournal.R
import com.example.mytraveljournal.data.SpotRepository
import com.example.mytraveljournal.databinding.ActivityMainBinding
import com.example.mytraveljournal.model.LocationSpot
import com.google.android.material.snackbar.Snackbar

/**
 * First screen: shows a 2-column grid of spots.
 * Clicking a card opens the detail form for editing.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: LocationAdapter

    // This launcher opens the detail form and receives the edited result.
    private val editLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == DetailActivity.RESULT_UPDATED && result.data != null) {
            // Which position was edited
            val pos = result.data!!.getIntExtra(DetailActivity.EXTRA_POSITION, -1)

            // The updated object coming back from DetailActivity
            val updated: LocationSpot? = if (android.os.Build.VERSION.SDK_INT >= 33) {
                result.data!!.getParcelableExtra(DetailActivity.EXTRA_SPOT, LocationSpot::class.java)
            } else {
                @Suppress("DEPRECATION")
                result.data!!.getParcelableExtra(DetailActivity.EXTRA_SPOT)
            }

            if (pos != -1 && updated != null) {
                // Save into the shared in-memory list
                SpotRepository.updateAt(pos, updated)

                // Tell the adapter that one row changed
                adapter.notifyItemChanged(pos)

                // Build a message listing all the new values
                val changesMsg = buildString {
                    append("Updated: ${updated.name}")
                    append(" • Place: ${updated.place}")
                    append(" • Date: ${updated.lastVisited}")
                    append(" • Rating: ${"%.1f".format(updated.rating)}")
                    append(" • Visited: ${if (updated.visitedBefore) "Yes" else "No"}")
                }

                // When user presses Back, I show a Snackbar at the bottom.
                // It lists all the new values they just entered so they get feedback
                // that their edit was saved successfully.
                Snackbar.make(
                    binding.root,
                    changesMsg,
                    Snackbar.LENGTH_LONG
                ).show()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Use the shared list from the repository (not a copy)
        val items = SpotRepository.spots()

        // Set up RecyclerView in a 2-column grid
        binding.recycler.apply {
            layoutManager = GridLayoutManager(this@MainActivity, 2)
            adapter = LocationAdapter(items) { position ->
                openDetails(position)
            }
        }

        // Keep a reference so we can call notifyItemChanged later
        adapter = binding.recycler.adapter as LocationAdapter
    }

    // Opens the detail screen for the tapped position
    private fun openDetails(position: Int) {
        // Fetch the freshest data for this row
        val fresh = SpotRepository.spots()[position]

        // Build intent with the item and its position
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_SPOT, fresh)
            putExtra(DetailActivity.EXTRA_POSITION, position)
        }

        // Launch and wait for result
        editLauncher.launch(intent)
    }
}