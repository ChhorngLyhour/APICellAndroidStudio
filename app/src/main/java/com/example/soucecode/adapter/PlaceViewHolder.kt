package com.example.soucecode.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.soucecode.api.model.Place
import com.example.soucecode.databinding.ViewHolderActivityBinding
import com.squareup.picasso.Picasso

class PlaceViewHolder(val binding: ViewHolderActivityBinding): RecyclerView.ViewHolder(binding.root) {

    fun display(place: Place){

        binding.activityTitle.text = place.title
        binding.activityDate.text = place.date
        Picasso.get().load(place.imageUrl).into(binding.activityImage)
    }
}