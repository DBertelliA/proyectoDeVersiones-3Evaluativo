package com.example.nuevo3proyecto.interfaz

import com.example.nuevo3proyecto.model.DeltaruneCharacter

//Implementacion de una clase get de personajes
interface InterfaceDao {
    fun getPersonajes(): List<DeltaruneCharacter>
}