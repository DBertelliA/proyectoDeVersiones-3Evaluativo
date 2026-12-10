package com.example.nuevo3proyecto.fragmentos

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.nuevo3proyecto.databinding.FragmentSegundoBinding

class PlaceHolderInitCopy : AppCompatActivity() {
    private lateinit var imagen : FragmentSegundoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        imagen = FragmentSegundoBinding.inflate(layoutInflater)
        setContentView(imagen.root)

        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(imagen.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}