package com.example.nuevo3proyecto.ui.adaptadores

import android.util.Log
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.nuevo3proyecto.R
import com.example.nuevo3proyecto.databinding.MoldeParaCardBinding
import com.example.nuevo3proyecto.model.DeltaruneCharacter

/**
 * Esta es, implicitamente, la clase que captura y tranforman los objetos obtenidos del constructor
 * para los holders, que ademas es aquel que setea las funciones de los botones
 */
class ViewHolderPersonajes(
    var binding : MoldeParaCardBinding,
    var delete : (Int) -> Unit,
    var edit : (Int) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    //Osea, no solo mapeador, tambien, seteador de valores
    fun mapeador(deltaP : DeltaruneCharacter){
        //Aqui se setean los datos para ser mostrados en el fragmento
        Log.d("//Imagen//", deltaP.imagen)
        binding.nombre.text = "Nombre: " + deltaP.nombre
        binding.Genero.text = "Genero: " + deltaP.genero
        binding.edad.text = "Edad: " + deltaP.edad.toString()
        binding.tipo.text = "Tipo: " + deltaP.tipo
        binding.poder.text = "Poder: " + deltaP.poder
        binding.autor.text = "Creador: " + deltaP.creador
        binding.Descipcion.text = "Descripcion: " + deltaP.descripcion

        //En caso de que no haya imagen, en vez de mostrarse en blanco, se mostrar con una imagen preestablecida
        if(deltaP.imagen.isNotEmpty()) {
            Glide
                .with(itemView.context)
                .load(deltaP.imagen)
                .centerCrop()
                .fitCenter()
                .into(binding.imageView)
        }else{
            Glide
                .with(itemView.context)
                .load(R.drawable.soul)
                .centerCrop()
                .fitCenter()
                .into(binding.imageView)
        }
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