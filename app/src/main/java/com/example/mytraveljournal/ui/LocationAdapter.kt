package com.example.mytraveljournal.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mytraveljournal.databinding.ItemLocationBinding
import com.example.mytraveljournal.model.LocationSpot

/**
 * Simple RecyclerView adapter for the grid.
 * I pass the click callback the adapter position only.
 * This lets the Activity fetch the freshest copy from the repository.
 */
class LocationAdapter(
    private val items: List<LocationSpot>,
    private val onItemClick: (Int) -> Unit // pass position only
) : RecyclerView.Adapter<LocationAdapter.VH>() {

    inner class VH(val binding: ItemLocationBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemLocationBinding.inflate(inflater, parent, false)
        return VH(binding)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val spot = items[position]
        holder.binding.apply {
            image.setImageResource(spot.imageResId)
            title.text = spot.name
            rating.rating = spot.rating

            // When user taps a card I send the adapter position.
            // Activity will open the detail screen using the latest data.
            root.setOnClickListener { onItemClick(holder.bindingAdapterPosition) }
        }
    }
}