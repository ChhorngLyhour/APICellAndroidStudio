package com.example.soucecode

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.soucecode.databinding.ActivityDetailBinding
import com.squareup.picasso.Picasso

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get data from intent
        val title = intent.getStringExtra("title") ?: ""
        val date = intent.getStringExtra("date") ?: ""
        val year = intent.getIntExtra("year", 1)
        val imageUrl = intent.getStringExtra("imageUrl") ?: ""
        val description = intent.getStringExtra("description") ?: ""

        // Display data
        binding.detailTitle.text = title
        binding.detailDate.text = date
        binding.detailYearChip.text = "Year $year"
        binding.detailDescription.text = description

        Picasso.get()
            .load(imageUrl)
            .into(binding.detailImage)

        // Back button
        binding.backButton.setOnClickListener {
            finish()
        }
    }
}