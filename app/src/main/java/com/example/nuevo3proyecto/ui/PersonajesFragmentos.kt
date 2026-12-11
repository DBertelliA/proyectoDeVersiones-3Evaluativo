package com.example.nuevo3proyecto.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nuevo3proyecto.MainActivity
import com.example.nuevo3proyecto.databinding.ActInicioBinding
import com.example.nuevo3proyecto.ui.controlador.Controlador

/**
 * Este es el molde de los personajes que contendra la infroamcion de cada personaje
 */
class PersonajesFragmentos: Fragment() {
    lateinit var controlador : Controlador

    lateinit var bind : ActInicioBinding


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        bind = ActInicioBinding.inflate(inflater,container,false)
        return bind.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        init()
    }

    private fun init(){
        initRecyclerView()
        controlador = Controlador(this, requireContext() as MainActivity)
        controlador.setAdapter()
    }

    private fun initRecyclerView() {
        bind.reclidorNecesario.layoutManager = LinearLayoutManager(requireContext())
    }

}