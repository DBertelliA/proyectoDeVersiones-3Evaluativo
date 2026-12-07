package com.example.nuevo3proyecto.ui.dialogOptions

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment

class DeleteOption (var pos : Int,
            var name : String,
            var onDeletePD : (Int) -> Unit
) : DialogFragment(){
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        var builder = AlertDialog.Builder(requireContext())

            .setPositiveButton("si"){ dialog, id ->
                onDeletePD(pos)
            }

            .setNegativeButton("no"){ dialog, id ->
                dialog.dismiss()
            }
        return builder.create()
    }
}