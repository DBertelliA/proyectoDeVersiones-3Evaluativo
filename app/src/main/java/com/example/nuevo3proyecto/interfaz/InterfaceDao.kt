package com.example.nuevo3proyecto.interfaz

import com.example.nuevo3proyecto.model.DeltaruneCharacter

interface InterfaceDao {
    fun getPersonajes(): List<DeltaruneCharacter>
}