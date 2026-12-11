package com.example.nuevo3proyecto.model

//Mi clase de deltarune character, sin misterio
class DeltaruneCharacter (
    var nombre: String,
    var descripcion: String,
    var poder: String,
    var edad: String,
    var genero: String,
    var imagen: String,
    var creador: String,
    var tipo : String
){
    override fun toString(): String {
        return "Personaje:\n nombre='$nombre', descripcion='$descripcion', poder='$poder', " +
                "edad=$edad, genero='$genero', imagen='$imagen', creador='$creador', tipo='$tipo'"
    }


}