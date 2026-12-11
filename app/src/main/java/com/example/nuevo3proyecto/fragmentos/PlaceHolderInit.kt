package com.example.nuevo3proyecto.fragmentos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.nuevo3proyecto.R
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.example.nuevo3proyecto.databinding.FragmentPrimeroBinding

/**
 * Metodo que carga el contenido del fragmento del navigation, que luego se contendra en un conteiner que está en el main
 */
class PlaceHolderInit : Fragment() {
    private lateinit var imagen : FragmentPrimeroBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        imagen = FragmentPrimeroBinding.inflate(inflater,container,false)
//
//        ViewCompat.setOnApplyWindowInsetsListener(imagen.root) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
        return imagen.root
    }

    //Da funcion a su unico boton disponible
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        imagen.chistes.setOnClickListener {
            findNavController().navigate(R.id.action_primero_to_segundo)
        }

    }
}