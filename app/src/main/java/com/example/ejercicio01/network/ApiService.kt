package com.example.ejercicio01.network

import com.example.ejercicio01.model.Usuario
import retrofit2.http.GET

interface ApiService {
    @GET("usuarios")
    suspend fun getUsuarios(): List<Usuario>
}
