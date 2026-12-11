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

/**
 * Esta clase tiene como finalidad el control de la mayoria de la logica del programa
 * abarcando principalmente la logica de los botones, hasta del control de donde van los objetos
 * y personajes, adaptandolos al formato necesitado y seteandolos al molde
 */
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

    /**
     * Este metodo tiene la intencion de setear las funciones de cada boton dentro de
     * un fragmento
     */
    private fun initOnClickListener(){
        var myActivity = fragment as PersonajesFragmentos
        myActivity.bind.button.setOnClickListener {
            addPersonaje()
        }
        myActivity.bind.botonAtras.setOnClickListener {
            mainActivity.noMostrarNav()
        }
    }

    /**
     * Este adaptador tiene la intencion de proporcionar funcionalidad a los botones
     * sobre la lista de persobajes seleccionada
     * Es decir, las funciones actuarán sobre el objeto de la lista del fragmento
     */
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

    /**
     * Este metodo tiene la intencion de llamar al fragmento constructor de nuevos personajes para capturar
     * la informacion y agregarla a la lista visible
     */
    fun addPersonaje(){
        Toast.makeText(fragment.requireContext(), "Cual personaje quieres añadir", Toast.LENGTH_LONG).show()
        var dialog = AddOption(){ per ->
            okOnNewPer(per)
        }
        dialog.show(fragment.parentFragmentManager, "Añadimos un nuevo personaje")
    }

    /**
     * Este metodo tiene la intencion de llamar a un AlertDialog que tiene la funcion de
     * accionar el evento de eliminacion luego de recoger la posicion o no
     */
    fun delPersonaje(pos : Int){
        var dialog = DeleteOption(
            pos,
            listPersonajes.get(pos).nombre
        ) {posicion ->
            okOnDeletePer(posicion)
        }
        dialog.show(fragment.parentFragmentManager, "Borraremos el personaje de posición $pos")
    }

    /**
     * Este metodo tiene la intencion de llamar a una clase que recupera la informacion de la posicion
     * y simular que estas editando un personaje, para luego aqui, eliminarlo, recrearlo con los mismos datos
     * y setearle la misma posicion que tenia con anterioridad
     */
    fun editPer(pos: Int){
        var editDialog = EditField(listPersonajes.get(pos)){editP ->
            okOnEditPer(editP,pos)
        }
        editDialog.show(fragment.parentFragmentManager, "Editamos un personaje")
    }

    /**
     * Estos tres metodos tienen el objetivo de hacer una funcion que modifique la lista en ese momento
     * siendo que comparten una estructura muy similifar que abarca desde el agregado de un nuevo personaje
     * La eliminacion de un personaje
     * Y la edicion de un personaje
     * Compoartiendo todos la misma estructura:
     * Uno hace su funcion ej: lista listPersonajes.add((personaje), posicion (Siempre el ultimo)) o listPersonajes.removeAt(posicion recogida)
     * Luego en todos, se notifica al adaparador de que se acaba de agregar/eliminar/editar un personaje en tal posicion
     * Por ultimo, dependiendo de la funcion, se setea/notifica una nueva posicion o la lista simplemente hace el trabajo de eliminar la posicion con una animacion
     */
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