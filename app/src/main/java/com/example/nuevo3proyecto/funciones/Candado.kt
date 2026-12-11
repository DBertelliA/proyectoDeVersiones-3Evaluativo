package com.example.nuevo3proyecto.funciones

import android.util.Log

/**
 * Esta clase tiene la intencion de ofrecer un true o false dependiendo de los digitos pasados
 * funciona de manera en la que si tu le pasas un usuario y contraseña, la clase la compara
 * con la lista del documento compartido, la cual tiene una estructura en la que las posiciones
 * pares empezando por el 0 son el nombre de ususario y las clases impares son la contraseña,
 * es decir, que el nombre (posicion 0), tiene de contraseña (posicion 1),
 * si se encuentra una casualidad en una posicion par del nombre, la clase lo comparará con su siguiente posicion
 * indicando true o false en caso de coincidir o no
 */
fun comprobar(name : String, pass : String, lista : MutableList<String>) : Boolean{
    var keyU = false
    var keyP = false;
    var posi = 0;
    Log.d("--Lista en la comprobacion--", lista.toString())



    for(i in 0..lista.size - 1){
        if(i %2 == 0){
            if(lista[i].trim() == name){
                keyU = true
                posi = i
                break;
            }
        }
    }

    if(lista[posi+1].trim() == pass){
        keyP = true
    }

    return keyU && keyP
}

