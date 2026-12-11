package com.example.nuevo3proyecto

import android.content.Context
import androidx.navigation.fragment.findNavController
import android.content.Intent
import android.content.SharedPreferences
import android.inputmethodservice.InputMethodService
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.findNavController
import com.example.nuevo3proyecto.databinding.LoginBinding
import com.example.nuevo3proyecto.fragmentos.PlaceHolderInit
import com.example.nuevo3proyecto.funciones.comprobar
import java.lang.Thread

/**
 * Este es el metodo login y actua como su nombre indica, funciona junto con el archivo candado
 * meduiante comparacion de contraseñas y una validacion del metodo comprobar alojado en el archivo candado, el login de te
 * dejará acceder al contenido en caso de que las contraseñas y usuarios del archivo compartido, coincidan con el puesto en los campo
 * (Cosa importante documentada en codigo)
 */
class MainActivity : AppCompatActivity() {
    private lateinit var confB : LoginBinding

    private lateinit var handler: Handler

    private lateinit var listaUsers : MutableList<String>

    /**
     * Clase que devuelve los estados de los botones y pantalla del login
     */
    fun noMostrarNav() {
        confB.usuarioIntro.visibility = View.VISIBLE
        confB.contraIntro.visibility = View.VISIBLE
        confB.logIn.visibility = View.VISIBLE
        confB.crearInter.visibility = View.VISIBLE
        confB.navHost.visibility = View.GONE
    }

    /**
     * Este metodo tiene como intencion la incorporacion de la lista del fichero compartido
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        confB = LoginBinding.inflate(layoutInflater)
        setContentView(confB.root)

        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(confB.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var sharef : SharedPreferences = getSharedPreferences(getString(R.string.sharePref),
            MODE_PRIVATE
        )
        listaUsers = sharef.getString(getString(R.string.userList),"")?.split(",")?.toMutableList() ?: mutableListOf()
        listaUsers = listaUsers.toString().replace(Regex("[\\[\\]]"),"")?.split(",")?.toMutableList() ?: mutableListOf()

        Log.d("--Lista obtenida--", listaUsers.toString())
        handler = Handler(Looper.getMainLooper())

        start()
    }

    /**
     * Este metodo obtiene los datos de los campos, para luego compararlos,
     * en caso de coincidan con el patron que llevo documentando en otras clases,
     * el login desbloqueará el contenido, en caso contrarion solo te mostrará un mensaje informando de que algo es incorrecto
     */
    fun start(){
        confB.logIn.setOnClickListener {
            var nombre = confB.usuarioIntro.text.toString()
            var contra = confB.contraIntro.text.toString()

            if((nombre.isNotEmpty() && contra.isNotEmpty()) && comprobar(
                    nombre,
                    contra,
                    listaUsers
                )
            ){
                //PARTE IMPORTANTE!!
                /**
                 * Puesto que he implmentado un container de fragmentos en el propio mainActivity
                 * el login actua como capa que cubre el contenido, por lo que para primero obtenerlo
                 * he tenido que realizar aqui la busqueda del controlador del navegador
                 * y usarlo aqui, por lo que ahora login requerira de cambios de estado para poder permitirte
                 * ver el contenido
                 */
                //Esto es para bajar el teclado en caso de que se quede visible
                val inm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                inm.hideSoftInputFromWindow(currentFocus?.windowToken, 0)

                val navController = findNavController(R.id.nav_host)
                navController.navigate(R.id.primero)
                confB.progressBar2.visibility = View.VISIBLE

                confB.usuarioIntro.visibility = View.GONE
                confB.contraIntro.visibility = View.GONE
                confB.logIn.visibility = View.GONE
                confB.crearInter.visibility = View.GONE

                Thread{
                    Thread.sleep(3000)
                    handler.post{
                        confB.progressBar2.visibility = View.GONE
                        confB.navHost.visibility = View.VISIBLE
                    }
                }.start()


            }else{
                Toast.makeText(this, "Alguno de los campos es incorrecto", Toast.LENGTH_LONG).show()
            }

        }
        confB.crearInter.setOnClickListener {
            var intencion = Intent(this, CreadorUser::class.java).apply {
                putExtra("Back",false)
                addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP and Intent.FLAG_ACTIVITY_SINGLE_TOP)
            }
            startActivity(intencion)
        }
        //Log.d("//Bolea", intent.getBooleanExtra("Back",true).toString())
    }
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
    }
}