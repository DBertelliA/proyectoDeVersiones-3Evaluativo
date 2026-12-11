package com.example.nuevo3proyecto.fragmentos

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.nuevo3proyecto.R
import com.example.nuevo3proyecto.databinding.FragmentSegundoBinding
import java.util.Locale
import kotlin.math.floor

/**
 * Esta es una clase dedicada a la creacion de la zona de chistes
 * (Esta clase pertenece a uno de los trabajos que hice con anterioridad)
 * Ademas, será usada como un fragmento que se mostrará en el main al igual que su original
 */
class PlaceHolderInitCopy : Fragment() {
    private lateinit var binding : FragmentSegundoBinding

    private lateinit var textToSpeech: TextToSpeech
    private val TOUCH_MAX_TIME = 500
    private var touchLastTime: Long = 0

    private var touchNumber = 0
    private lateinit var handler: Handler
    val MYTAG = "LOGCAT"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentSegundoBinding.inflate(inflater,container,false)

//        ViewCompat.setOnApplyWindowInsetsListener(imagen.root) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
        configureTextToSpeech()
        initHander()
        initEvent()
        return binding.root
    }

    //Da funcion a su unico boton disponible
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.Personajes.setOnClickListener {
            speakMeDescription(" ")
            findNavController().navigate(R.id.action_segundo_to_primero)
        }

    }
    /**
     * El init Hander, inicializa una secuencia de eventos que van desde:
     *
     * La desaparicion y aparicion de unos botones con la intencion de aparentar una carga de datos y ejecucuion de un progressBar para dar el la ilusion
     * Luego de eso, se ejecuta un hilo que hace reaparecer lso objetos y quita el progressbar y cuenta con
     * una voz sintetica una frase preseleccionada
     *
     */
    private fun initHander() {
        handler = Handler(Looper.getMainLooper())
        binding.progressBar.visibility = View.VISIBLE
        binding.btnExample.visibility = View.GONE
        binding.grupoChiste.visibility = View.GONE

        Thread{
            Thread.sleep(3000)
            handler.post{
                binding.progressBar.visibility = View.GONE
                val description = getString(R.string.describe).toString()
                speakMeDescription(description)
                binding.btnExample.visibility = View.VISIBLE
                binding.grupoChiste.visibility = View.VISIBLE
            }
        }.start()
    }


    /**
     * Este metodo es por asi decirlo el contructor de la voz sintetica que permite a android reproducir una
     * pista de audio de un texto escrito
     */
    private fun configureTextToSpeech() {
        textToSpeech = TextToSpeech(requireContext(), TextToSpeech.OnInitListener {
            if(it != TextToSpeech.ERROR){
                textToSpeech.language = Locale.getDefault()
            }else{
                Log.i(MYTAG,"Error")
            }
        })
    }

    /**
     * Este metodo tiene la funcion de llamar a un chiste si el boton que se muestra en pantalla se pulsa dos veces seguidas, en
     * caso contrario, soltará una frase que te aviusará de pulsar dos veces
     *
     * Una vez pulsado dos veces, dependiendo de que radioButton tengas elegido, se activará un evento en donde se contará un chiste aleatorio
     * en caso de estar en el radioButton aleatorio, o uno en concreto en caso de haber seleccionado uno de los radios con un chiste
     */
    private fun initEvent() {
        var selec = "Aleatorio"
        binding.grupoChiste.check(R.id.radioButton11)

        binding.btnExample.setOnClickListener{
            binding.grupoChiste.setOnCheckedChangeListener { group, checkedId ->
                selec = resources.getResourceEntryName(checkedId)
                //Toast.makeText(this, seleccionado.text.toString(), Toast.LENGTH_LONG).show()
            }

            val chiste = numeroAleConChiste(selec)

            val currentTime = System.currentTimeMillis()

            if (currentTime - touchLastTime < TOUCH_MAX_TIME){

                executorDoubleTouch(chiste)
                Log.i(MYTAG,"Escuchamos el chiste")
            }
            else{
                Log.i(MYTAG,"Hemos pulsado 1 vez.")
                speakMeDescription("Presiona dos veces el boton, esto no va dirigido a un ciego")
            }

            touchLastTime = currentTime
        }
    }


    /**
     * Esta es la funcion usada para que todo lo que se pase de texto sañga en pista de audio
     */
    private fun speakMeDescription(s: String) {
        textToSpeech.speak(s, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    /**
     * Este metodo tiene la finalidad de devolver o un chiste aleatorio en caso de pasarle la palabra aleatorio
     * o un chiste en concreto en caso de pasarle una palabra chistex en concreto
     */
    private fun numeroAleConChiste(seleccion : String): String{
        Toast.makeText(requireContext(), seleccion, Toast.LENGTH_LONG).show()
        if(seleccion != "Aleatorio"){
            when(seleccion) {
                "chiste1" -> return resources.getString(R.string.chiste1);
                "chiste2" -> return resources.getString(R.string.chiste2);
                "chiste3" -> return resources.getString(R.string.chiste3);
                "chiste4" -> return resources.getString(R.string.chiste4);
                "chiste5" -> return resources.getString(R.string.chiste5);
                "chiste6" -> return resources.getString(R.string.chiste6);
                "chiste7" -> return resources.getString(R.string.chiste7);
                "chiste8" -> return resources.getString(R.string.chiste8);
                "chiste9" -> return resources.getString(R.string.chiste9);
                "chiste10" -> return resources.getString(R.string.chiste10);
            }
        }else {
            var i: Int = (floor(Math.random() * 10)).toInt()

            when (i) {
                0 -> return resources.getString(R.string.chiste1);
                1 -> return resources.getString(R.string.chiste2);
                2 -> return resources.getString(R.string.chiste3);
                3 -> return resources.getString(R.string.chiste4);
                4 -> return resources.getString(R.string.chiste5);
                5 -> return resources.getString(R.string.chiste6);
                6 -> return resources.getString(R.string.chiste7);
                7 -> return resources.getString(R.string.chiste8);
                8 -> return resources.getString(R.string.chiste9);
                9 -> return resources.getString(R.string.chiste10);
            }
        }
        return "Error en el chiste"
    }

    /**
     * Este es el metodo que se va a llamar una vez que se detecten en el metodo principal dos toques
     * en un periodo determinado
     */
    private fun executorDoubleTouch(chiste: String) {
        speakMeDescription(chiste)
    }

    override fun onDestroy() {
        if (::textToSpeech.isInitialized){
            textToSpeech.stop()
            textToSpeech.shutdown()

        }
        super.onDestroy()
    }
}