package com.example.nuevo3proyecto.repositorio

import com.example.nuevo3proyecto.interfaz.InterfaceDao
import com.example.nuevo3proyecto.model.DeltaruneCharacter

//Toda esta estructura es para conseguir una lista unica de los personajes, siendo que si no existe, se creará y todas las variables apuntarán a la misma zona de memoria
//si se le setea la lista a mas de 1 variable
class DaoPersonajes private constructor(): InterfaceDao{

    companion object{
        val DaoP : DaoPersonajes by lazy {
            DaoPersonajes()
        }
    }

    override fun getPersonajes(): List<DeltaruneCharacter> {
        return Repositorio.listaPersonajes
    }

}