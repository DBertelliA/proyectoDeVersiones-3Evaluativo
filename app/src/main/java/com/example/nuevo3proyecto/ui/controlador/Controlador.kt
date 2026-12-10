package com.example.nuevo3proyecto.ui.controlador

import android.view.View
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nuevo3proyecto.MainActivity
import com.example.nuevo3proyecto.model.DeltaruneCharacter
import com.example.nuevo3proyecto.repositorio.DaoPersonajes
import com.example.nuevo3proyecto.ui.PersonajesFragmentos
import com.example.nuevo3proyecto.ui.adaptadores.AdaptadorDelPersonaje
import com.example.nuevo3proyecto.ui.dialogOptions.AddOption
import com.example.nuevo3proyecto.ui.dialogOptions.DeleteOption
import com.example.nuevo3proyecto.ui.dialogOptions.EditField

class Controlador (var fragment: PersonajesFragmentos, private val mainActivity: MainActivity) {

    lateinit var listPersonajes : MutableList<DeltaruneCharacter>

    lateinit var adaptadorDelPersonaje: AdaptadorDelPersonaje

    private lateinit var  layoutManager: LinearLayoutManager


    init {
       initData()
    }

    fun initData(){
        setScrollWithOffsetLY()
        listPersonajes = DaoPersonajes.DaoP.getPersonajes().toMutableList()
        initOnClickListener()
    }

    private fun setScrollWithOffsetLY(){
        layoutManager = ((fragment as PersonajesFragmentos)).bind.reclidorNecesario.layoutManager as LinearLayoutManager
    }

    private fun initOnClickListener(){
        var myActivity = fragment as PersonajesFragmentos
        myActivity.bind.button.setOnClickListener {
            addPersonaje()
        }
        myActivity.bind.botonAtras.setOnClickListener {
            mainActivity.noMostrarNav()
        }
    }

    fun setAdapter(){
        var myActivity = fragment as PersonajesFragmentos

        adaptadorDelPersonaje = AdaptadorDelPersonaje(
            listPersonajes,
            { pos ->
                delPersonaje(pos) //Eliminará el Personaje seleccionado
            },
            {pos ->
                editPer(pos) //Edita los personajes seleccionado
            }

        )
        myActivity.bind.reclidorNecesario.adapter = adaptadorDelPersonaje
    }

    fun addPersonaje(){
        Toast.makeText(fragment.requireContext(), "Cual personaje quieres añadir", Toast.LENGTH_LONG).show()
        var dialog = AddOption(){ per ->
            okOnNewPer(per)
        }
        dialog.show(fragment.parentFragmentManager, "Añadimos un nuevo personaje")
    }

    fun delPersonaje(pos : Int){
        var dialog = DeleteOption(
            pos,
            listPersonajes.get(pos).nombre
        ) {posicion ->
            okOnDeletePer(posicion)
        }
        dialog.show(fragment.parentFragmentManager, "Borraremos el personaje de posición $pos")
    }
    fun editPer(pos: Int){
        var editDialog = EditField(listPersonajes.get(pos)){editP ->
            okOnEditPer(editP,pos)
        }
        editDialog.show(fragment.parentFragmentManager, "Editamos un personaje")
    }

    private  fun okOnNewPer(delta : DeltaruneCharacter){
        listPersonajes.add(listPersonajes.size,delta)
        adaptadorDelPersonaje.notifyItemInserted(listPersonajes.lastIndex)
        layoutManager.scrollToPositionWithOffset(listPersonajes.lastIndex, 20)
    }

    private fun okOnDeletePer(pos: Int) {
        listPersonajes.removeAt(pos)
        adaptadorDelPersonaje.notifyItemRemoved(pos)  //Notificamos sólo a esa posición
        Toast.makeText(fragment.requireContext(), "Personaje eliminado", Toast.LENGTH_LONG).show()

    }

    private fun okOnEditPer(editPer: DeltaruneCharacter,pos : Int){
        listPersonajes.removeAt(pos)
        adaptadorDelPersonaje.notifyItemRemoved(pos)
        listPersonajes.add(pos, editPer)
        adaptadorDelPersonaje.notifyItemInserted(pos)
        layoutManager.scrollToPositionWithOffset(pos, 20)
    }









}