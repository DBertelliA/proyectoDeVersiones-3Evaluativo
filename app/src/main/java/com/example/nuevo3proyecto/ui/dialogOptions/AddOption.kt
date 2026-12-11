package com.example.nuevo3proyecto.ui.dialogOptions

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.example.nuevo3proyecto.R
import com.example.nuevo3proyecto.databinding.ConstructorBinding
import com.example.nuevo3proyecto.model.DeltaruneCharacter

/**
 * Esta clase tiene la funcion de generar el constructor que te va a permitir escribir los datos que se
 * van a mostrar en la siguiente posicion de la lista
 * se abarca desde:
 * nombre, descripcion, genero, tipo, poder, creador, edad e URL de una Imagen
 *
 * si no rellenas todas menos la imagen , el programa te no te va a agregar los datos y por ende el personaje
 */
class AddOption (
    var newPersonaje: (DeltaruneCharacter) -> Unit
): DialogFragment() {
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        var builder = AlertDialog.Builder(requireContext())
        var inflater = requireActivity().layoutInflater


        var viewDialogNewPersonaje = inflater.inflate(R.layout.constructor, null)

        builder
            .setView(viewDialogNewPersonaje)
            .setPositiveButton("Añadir"){ dialog, id ->

                var newPersonaje = recoverDataL(viewDialogNewPersonaje)
                if(
                    newPersonaje.nombre.isNullOrEmpty() ||
                    newPersonaje.descripcion.isNullOrEmpty()||
                    newPersonaje.poder.isNullOrEmpty()||
                    newPersonaje.tipo.isNullOrEmpty()||
                    newPersonaje.genero.isNullOrEmpty()||
                    newPersonaje.creador.isNullOrEmpty()||
                    newPersonaje.edad.isNullOrEmpty()
                ){
                    Toast.makeText(
                        requireContext(),
                        "Algún campo está vacío",
                        Toast.LENGTH_LONG
                    ).show()
                    dialog.cancel()
                }else{
                   newPersonaje(newPersonaje)
                }

            }
            .setNegativeButton("Cancelar") { dialog, id ->
                dialog.cancel()
            }

            return builder.create()
    }

    /**
     * Este metodo tiene la intencion de recuperar los datos introducidos del constructor
     */
    private fun recoverDataL(view : View) : DeltaruneCharacter{
        var binding = ConstructorBinding.bind(view)
        return DeltaruneCharacter(
            binding.NombreInput.text.toString(),
            binding.DescipcionInput.text.toString(),
            binding.PoderInput.text.toString(),
            binding.EdadInput.text.toString(),
            binding.GeneroInput.text.toString(),
            binding.URLInput.text.toString(),
            binding.CreaforInput.text.toString(),
            binding.TipoInput.text.toString(),

        )

    }



}