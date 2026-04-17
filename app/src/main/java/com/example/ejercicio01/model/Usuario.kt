package com.example.ejercicio01.model

import com.google.gson.annotations.SerializedName

data class Usuario(
    @SerializedName("id")
    val id: String,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("email")
    val email: String
)
