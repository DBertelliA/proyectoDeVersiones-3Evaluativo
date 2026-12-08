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