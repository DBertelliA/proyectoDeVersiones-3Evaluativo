package com.example.nuevo3proyecto.ui.adaptadores

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.nuevo3proyecto.databinding.MoldeParaCardBinding
import com.example.nuevo3proyecto.model.DeltaruneCharacter

/**
 * Esta clase tiene como funcion la adaptacion de los fragmentos que contienen los personajes luego de
 * obtener tanto la lista mutable de dichos personajes como los metodos necesario para la modificacion
 * y eliminacion de estos
 */
class AdaptadorDelPersonaje (
    var listPersonajes : MutableList<DeltaruneCharacter>,
    var deleteClick : (Int) -> Unit,
    var editClick : (Int) -> Unit
    ): RecyclerView.Adapter<ViewHolderPersonajes>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolderPersonajes {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = MoldeParaCardBinding.inflate(layoutInflater,parent,false)

        return ViewHolderPersonajes(
                binding,
                deleteClick,
                editClick
                )
    }

    override fun onBindViewHolder(
        holder: ViewHolderPersonajes,
        position: Int
    ) {
        holder.mapeador(listPersonajes.get(position))
    }

    override fun getItemCount(): Int {
        return listPersonajes.size
    }
}