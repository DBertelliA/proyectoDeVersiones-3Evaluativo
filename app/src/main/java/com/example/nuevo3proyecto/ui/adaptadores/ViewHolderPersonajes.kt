package com.example.nuevo3proyecto.ui.adaptadores

import android.util.Log
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.nuevo3proyecto.databinding.MoldeParaCardBinding
import com.example.nuevo3proyecto.model.DeltaruneCharacter

class ViewHolderPersonajes(
    var binding : MoldeParaCardBinding,
    var delete : (Int) -> Unit,
    var edit : (Int) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    //Osea, no solo mapeador, tambien, seteador de valores
    fun mapeador(deltaP : DeltaruneCharacter){
        Log.d("//Imagen//", deltaP.imagen)
        binding.nombre.text = "Nombre: " + deltaP.nombre
        binding.Genero.text = "Genero: " + deltaP.genero
        binding.edad.text = "Edad: " + deltaP.edad.toString()
        binding.tipo.text = "Tipo: " + deltaP.tipo
        binding.poder.text = "Poder: " + deltaP.poder
        binding.autor.text = "Creador: " + deltaP.creador
        binding.Descipcion.text = "Descripcion: " + deltaP.descripcion

        Glide
            .with(itemView.context)
            .load(deltaP.imagen)
            .centerCrop()
            .fitCenter()
            .into(binding.imageView)

        setIconClickListener()
    }

    fun setIconClickListener(){

        binding.editB.setOnClickListener {
            var pos = bindingAdapterPosition

            if(pos != RecyclerView.NO_POSITION){
                edit(pos)
            }
        }


        binding.borrarB.setOnClickListener {
            var pos =bindingAdapterPosition

            if(pos != RecyclerView.NO_POSITION){
                delete(pos)
            }
        }
    }

}