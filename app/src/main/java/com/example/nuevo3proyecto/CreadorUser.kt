package com.example.nuevo3proyecto

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.nuevo3proyecto.databinding.CreateBinding
import com.example.nuevo3proyecto.model.User

/**
 * Esta clase tiene la intencion de actuar como creador de usuario de una manera muy simple,
 * funciona tal que recorre los campos en orden, poniendo en las posiciones los nombres y las contraseñas en las impares
 * cada que lo agreges, las casillas se limpian, sumado a eso, la clase dispone de un boton para ir al login
 * y otro para borrar los datos, ademas esta será la primera pantalla que te encontrarás al abrir la aplicacion
 * y lo seguirá siendo si no tienes usuarios
 */
class CreadorUser : AppCompatActivity(){
    private lateinit var confB : CreateBinding
    private lateinit var shareF : SharedPreferences
    private var holderList : MutableList<String> = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        confB = CreateBinding.inflate(layoutInflater)
        setContentView(confB.root)


        enableEdgeToEdge()
        initShare()
        //Esto es para limpiar la lista de usuarios y evitar problemas con los corchetes en el fichero compartido
        holderList.addAll(readerList().replace(Regex("[\\[\\]]"),"").split(","))
        if(holderList.get(0) == ""){
            holderList.clear()
        }
        candado()
        start()
    }

    /**
     * Aqui se setean las funciones de los botones, cada uno hará una cosa distinta, desde agregar usuario hasta
     * eliminar los datos
     * Eso si, es aqui donde la logica del cambio de pantalla se aplica, en caso de no tener usuario guardados en fichero
     * la aplicacion sacará un aviso explicando que si usuario, no puedes acceder al login y por ende al contenido
     * lo mismo con el boton de volver que te llevar al login
     */
    fun start(){
        if (holderList.size > 1 && intent.getBooleanExtra("Back",true)){
            var intencion = Intent(this, MainActivity::class.java).apply {
                putExtra(getString(R.string.userList),holderList.toString())
                addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP and Intent.FLAG_ACTIVITY_SINGLE_TOP)
            }
            startActivity(intencion)
        }
        confB.botonCrear.setOnClickListener {
            addUserList()
            confB.crearUser.setText("")
            confB.crearCon.setText("")
            confB.repiteCon.setText("")
        }
        confB.botonBorrar.setOnClickListener {
            borrarLista()
        }
        confB.botonVolver.setOnClickListener {
            if (holderList.isNotEmpty()) {
                var intencion = Intent(this, MainActivity::class.java).apply {
                    putExtra("Back", true)
                    putExtra(getString(R.string.userList), holderList.toString())
                    addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP and Intent.FLAG_ACTIVITY_SINGLE_TOP)
                }
                startActivity(intencion)
            }else{
                Toast.makeText(this, "Necesitas al menos un usuario", Toast.LENGTH_LONG).show()
            }
        }
        //Log.d("//Bolea", intent.getBooleanExtra("Back",false).toString())
    }

    /**
     * Este metodo tienen la intencion de crear el usuario en la lista y comparar antes de nada si las contraseñas
     * introducidas son iguales o no, en caso de no serlo, no se te permitirá el guardado del usuario, que lo son, se te permitirá
     */
    fun addUserList(){
        var name = confB.crearUser.text.toString()
        var pass1 = confB.crearCon.text.toString()
        var pass2 = confB.repiteCon.text.toString()
        if(name.isNotEmpty() && pass1.isNotEmpty()){
        if (pass1.equals(pass2)){
            //cleaning()
            holderList.add(User(name, pass1).toString())

            writeThings(holderList.toString())

            Log.d("--Lista que holdea el holder--", holderList.toString())


        }else{
            Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_LONG).show()
        }}else{
            Toast.makeText(this, "Que haces?", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Metodo que elimina los datos del fichero compartido
     */
    fun cleaning(){
        var name = getString(R.string.sharePref);
        getSharedPreferences(name, MODE_PRIVATE).edit().remove(getString(R.string.userList)).apply()
    }

    /**
     * Metodo que inicializa el fichero compartido
     */
    fun initShare(){
        var name = getString(R.string.sharePref)
        this.shareF = getSharedPreferences(name, MODE_PRIVATE)
    }

    /**
     * Metodo que escribe datos en el fichero compartido
     */
    fun writeThings(valorS : String){
        var name = getString(R.string.sharePref)

        //El hecho de añadir una lista a esats preferencias, me va a obligar a hacer piruetas para sacar el usuario de uno en uno si lo meto como string
        getSharedPreferences(name, MODE_PRIVATE).edit().putString(getString(R.string.userList), valorS).apply()
        Toast.makeText(this, "Añadido el usuario", Toast.LENGTH_LONG).show()
    }

    /**
     * Metodo de testeo que lee los usuario en la lista
     */
    fun readerList(): String {
        var userP = shareF.getString(getString(R.string.userList),"")
        Log.d("---Lista la que está---", userP.toString())
        return userP.toString()
    }

    /**
     * Metodo que ejecuta el eliminador de la lista compartida y local
     */
    fun borrarLista(){
        holderList.clear()
        cleaning()
        readerList()
        Toast.makeText(this,"Usuarios eliminados", Toast.LENGTH_LONG).show()
    }

    /**
     * Metodo que sirve como candado en caso de que no haya datos
     */
    fun candado(){
        var llave = intent.getBooleanExtra("Back",false)
        if(llave){
            intent.removeExtra("Back")
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        candado()

    }
}