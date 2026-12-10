package com.example.nuevo3proyecto.fragmentos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.nuevo3proyecto.R
import com.example.nuevo3proyecto.databinding.FragmentPrimeroBinding
import com.example.nuevo3proyecto.databinding.FragmentSegundoBinding

class PlaceHolderInitCopy : Fragment() {
    private lateinit var imagen : FragmentSegundoBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        imagen = FragmentSegundoBinding.inflate(inflater,container,false)

//        ViewCompat.setOnApplyWindowInsetsListener(imagen.root) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
        return imagen.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        imagen.Personajes.setOnClickListener {
            findNavController().navigate(R.id.action_segundo_to_primero)
        }

    }
}