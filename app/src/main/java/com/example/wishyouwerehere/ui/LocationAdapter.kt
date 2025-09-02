package com.example.wishyouwerehere.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.wishyouwerehere.databinding.ItemLocationBinding
import com.example.wishyouwerehere.model.LocationSpot

// RecyclerView adapter for the grid
// onClick is a function we pass in from MainActivity to open the detail screen
class LocationAdapter(
    private val items: List<LocationSpot>,
    private val onClick: (LocationSpot) -> Unit
) : RecyclerView.Adapter<LocationAdapter.VH>() {

    // view holder holds the binding so we can access the views
    inner class VH(val binding: ItemLocationBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemLocationBinding.inflate(inflater, parent, false)
        return VH(binding)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val spot = items[position]

        // fill the views with data for this row
        holder.binding.apply {
            image.setImageResource(spot.imageResId)
            title.text = spot.name
            rating.rating = spot.rating

            // handle click on the whole card – tell MainActivity which item
            root.setOnClickListener { onClick(spot) }
        }
    }
}