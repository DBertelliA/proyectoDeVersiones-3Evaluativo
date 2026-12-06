package com.example.nuevo3proyecto.ui.adaptadores

import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.nuevo3proyecto.databinding.MoldeParaCardBinding
import com.example.nuevo3proyecto.model.DeltaruneCharacter

class ViewHolderPersonajes(
    var binding : MoldeParaCardBinding,
    var delete : (Int) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    //Osea, no solo mapeador, tambien, seteador de valores
    fun mapeador(deltaP : DeltaruneCharacter){
        binding.nombre.text = deltaP.nombre
        binding.Genero.text = deltaP.genero
        binding.Genero.text = deltaP.edad.toString()
        binding.Genero.text = deltaP.tipo
        binding.poder.text = deltaP.poder
        binding.autor.text = deltaP.creador
        binding.Descipcion.text = deltaP.descripcion

        Glide
            .with(itemView.context)
            .load(deltaP.imagen)
            .centerCrop()
            .into(binding.imageView)

        setIconClickListener()
    }

    fun setIconClickListener(){
        binding.borrarB.setOnClickListener {
            var pos =bindingAdapterPosition

            if(pos != RecyclerView.NO_POSITION){
                delete(pos)
            }
        }
    }

}