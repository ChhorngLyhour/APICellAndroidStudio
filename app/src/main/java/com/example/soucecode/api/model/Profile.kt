package com.example.soucecode.model

data class ProfileModel(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val profileImage: String,
    val coverImage: String
) {
    fun getFullName(): String {
        return "$firstName $lastName"
    }
}
