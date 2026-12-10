package com.example.nuevo3proyecto

import androidx.navigation.fragment.findNavController
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.findNavController
import com.example.nuevo3proyecto.databinding.LoginBinding
import com.example.nuevo3proyecto.fragmentos.PlaceHolderInit
import com.example.nuevo3proyecto.funciones.comprobar

class MainActivity : AppCompatActivity() {
    private lateinit var confB : LoginBinding

    private lateinit var listaUsers : MutableList<String>

    fun noMostrarNav() {
        confB.usuarioIntro.visibility = View.VISIBLE
        confB.contraIntro.visibility = View.VISIBLE
        confB.logIn.visibility = View.VISIBLE
        confB.crearInter.visibility = View.VISIBLE
        confB.navHost.visibility = View.GONE
    }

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

        start()
    }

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
                //supportFragmentManager.commit {
//                    setReorderingAllowed(true)
//                    replace(R.id.personajesFragmentos, PlaceHolderInit())
//                    addToBackStack(null)
//                }

                val navController = findNavController(R.id.nav_host)
                navController.navigate(R.id.primero)

                confB.usuarioIntro.visibility = View.GONE
                confB.contraIntro.visibility = View.GONE
                confB.logIn.visibility = View.GONE
                confB.crearInter.visibility = View.GONE
                confB.navHost.visibility = View.VISIBLE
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