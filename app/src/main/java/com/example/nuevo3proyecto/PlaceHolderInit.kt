package com.example.nuevo3proyecto

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.nuevo3proyecto.databinding.MainEveryBinding

class PlaceHolderInit : AppCompatActivity() {
    private lateinit var imagen : MainEveryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        imagen = MainEveryBinding.inflate(layoutInflater)
        setContentView(imagen.root)

        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(imagen.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}