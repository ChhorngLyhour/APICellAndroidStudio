package com.example.soucecode

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.GridLayout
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
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding
    private var name: String = "Ly Hour"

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

        binding.editPfBtn.setOnClickListener {
            openEditProfileActivity()
        }

        loadAndDisplayProfile()
        loadAndDisplayActivityPlace()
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
    private  fun loadAndDisplayActivityPlace(){
        // Load from API
        val retrofit = Retrofit.Builder()
            .baseUrl("https://smlp-pub.s3.ap-southeast-1.amazonaws.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(ApiService::class.java)
        GlobalScope.launch {
            val places = apiService.getActivityPlaces()
            withContext(Dispatchers.Main){

                displayPlaces(places)
            }
        }
    }
    private fun displayPlaces(place: List<Place>){

        val adapter = ActivityPlaceAdapter()
        adapter.dataSet = place
        binding.activitiesRecyclerView.adapter = adapter

        //val  layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        val layoutManager = GridLayoutManager(this, 2)
        binding.activitiesRecyclerView.layoutManager = layoutManager
    }
}
