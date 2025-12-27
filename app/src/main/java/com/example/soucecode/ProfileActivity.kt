package com.example.soucecode

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.soucecode.adapter.ActivityPlaceAdapter
import com.example.soucecode.api.model.Place
import com.example.soucecode.api.service.ApiService
import com.example.soucecode.databinding.ActivityProfileBinding
import com.squareup.picasso.Picasso
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding
    private var name: String = "Ly Hour"
    private var allPlaces = emptyList<Place>() // Store ALL activities from API
    private var isGridView = false
    private var selectedYear = 1
    private lateinit var adapter: ActivityPlaceAdapter

    private val activityLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val newName = result.data?.getStringExtra("New-name")
                if (newName != null) {
                    name = newName
                    binding.username.text = newName
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()

        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
        loadAndDisplayProfile()
        loadAndDisplayActivityPlace()
    }

    private fun setupClickListeners() {
        // Edit profile button
        binding.editPfBtn.setOnClickListener {
            openEditProfileActivity()
        }

        // Year filter chips
        binding.chipYear1.setOnClickListener {
            filterByYear(1)
        }
        binding.chipYear2.setOnClickListener {
            filterByYear(2)
        }
        binding.chipYear3.setOnClickListener {
            filterByYear(3)
        }
        binding.chipYear3b.setOnClickListener {
            filterByYear(3)
        }

        // Toggle grid/list view
        binding.toggleViewBtn.setOnClickListener {
            isGridView = !isGridView
            updateLayoutManager()
             // Optional: Change icon based on current view
            // binding.toggleViewBtn.setImageResource( 
               //  if (isGridView) R.drawable.ic_list else R.drawable.ic_grid
            // )
        }
    }

    private fun filterByYear(year: Int) {
        selectedYear = year
        val filteredPlaces = allPlaces.filter { it.year == year }
        adapter.dataSet = filteredPlaces
    }

    private fun updateLayoutManager() {
        val layoutManager = if (isGridView) {
            GridLayoutManager(this, 2)
        } else {
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        }
        binding.activitiesRecyclerView.layoutManager = layoutManager
    }

    private fun openEditProfileActivity() {
        val intent = Intent(this, EditProfileActivity::class.java)
        intent.putExtra("name", name)
        activityLauncher.launch(intent)
    }

    private fun loadAndDisplayProfile() {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://smlp-pub.s3.ap-southeast-1.amazonaws.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(ApiService::class.java)

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val profile = apiService.getProfile()

                withContext(Dispatchers.Main) {
                    binding.username.text = profile.getFullName()

                    Picasso.get()
                        .load(profile.profileImage)
                        .into(binding.profileImage)

                    Picasso.get()
                        .load(profile.coverImage)
                        .into(binding.coverImage)
                }

            } catch (e: Exception) {
                Log.e("ProfileActivity", "Load profile error", e)
            }
        }
    }

    private fun loadAndDisplayActivityPlace() {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://smlp-pub.s3.ap-southeast-1.amazonaws.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(ApiService::class.java)

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val places = apiService.getActivityPlaces()
                allPlaces = places

                withContext(Dispatchers.Main) {
                    displayPlaces(places.filter { it.year == selectedYear })
                }
            } catch (e: Exception) {
                Log.e("ProfileActivity", "Load activities error", e)
            }
        }
    }

    private fun displayPlaces(places: List<Place>) {
        adapter = ActivityPlaceAdapter { place -> // Create adapter with click listener
            // Handle item click - open detail activity
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("title", place.title)
            intent.putExtra("date", place.date)
            intent.putExtra("year", place.year)
            intent.putExtra("imageUrl", place.imageUrl)
            intent.putExtra("description", place.description)
            startActivity(intent)
        }

        adapter.dataSet = places
        binding.activitiesRecyclerView.adapter = adapter

        updateLayoutManager()
    }
}