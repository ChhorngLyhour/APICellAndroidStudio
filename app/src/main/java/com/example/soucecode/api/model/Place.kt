package com.example.soucecode.api.model

import android.accessibilityservice.GestureDescription
import androidx.appcompat.widget.DialogTitle
import java.sql.Date
import java.time.Year

data class Place(
    val id: Int,
    val title: String,
    val date: String,
    val year: Int,
    val imageUrl: String,
    val description: String
)
