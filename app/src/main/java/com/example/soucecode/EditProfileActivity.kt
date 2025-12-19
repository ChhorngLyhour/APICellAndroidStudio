package com.example.soucecode

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.soucecode.databinding.ActivityEditProfileBinding


class EditProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()

        binding= ActivityEditProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //setup event listener

        binding.saveEditBtn.setOnClickListener {
            saveToProfile()
        }

        // load and display data
        val name =intent.getStringExtra("name")
        binding.usernameInput.setText(name)
    }

       private fun saveToProfile(){
           val intent = Intent()
           val name =binding.usernameInput.text.toString()
           intent.putExtra("New-name",name)
           setResult(RESULT_OK,intent)
           finish()
       }
}