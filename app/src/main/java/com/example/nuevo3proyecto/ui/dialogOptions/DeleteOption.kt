package com.example.nuevo3proyecto.ui.dialogOptions

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment

/**
 * Este metodo tiene la intencion de simplemente cosntruir el alertDialog que triguerea
 * el metodo de eliminar la posicion, en caso contrario, no se accionara
 */
class DeleteOption (var pos : Int,
            var name : String,
            var onDeletePD : (Int) -> Unit
) : DialogFragment(){
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        var builder = AlertDialog.Builder(requireContext()).setTitle("¿Eliminar personaje?")

            .setPositiveButton("si"){ dialog, id ->
                onDeletePD(pos)
            }

            .setNegativeButton("no"){ dialog, id ->
                dialog.dismiss()
            }
        return builder.create()
    }
}