package com.example.soucecode.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.soucecode.api.model.Place
import com.example.soucecode.databinding.ViewHolderActivityBinding

class ActivityPlaceAdapter(
    private val onItemClick: (Place) -> Unit
) : RecyclerView.Adapter<PlaceViewHolder>() {

    var dataSet = emptyList<Place>()
        set(value) {
            field = value
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PlaceViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ViewHolderActivityBinding.inflate(layoutInflater, parent, false)
        return PlaceViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: PlaceViewHolder,
        position: Int
    ) {
        val place = dataSet[position]
        holder.display(place)

        // Handle click event
        holder.itemView.setOnClickListener {
            onItemClick(place)
        }
    }

    override fun getItemCount(): Int {
        return dataSet.size
    }
}