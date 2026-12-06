package com.example.nuevo3proyecto

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.nuevo3proyecto.databinding.ActInicioBinding

class PlaceHolderInit : AppCompatActivity() {
    private lateinit var imagen : ActInicioBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        imagen = ActInicioBinding.inflate(layoutInflater)
        setContentView(imagen.root)

        enableEdgeToEdge()
    }
}