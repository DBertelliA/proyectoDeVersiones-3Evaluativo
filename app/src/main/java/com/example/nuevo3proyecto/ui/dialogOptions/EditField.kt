package com.example.nuevo3proyecto.ui.dialogOptions

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.example.nuevo3proyecto.R
import com.example.nuevo3proyecto.databinding.ConstructorBinding
import com.example.nuevo3proyecto.model.Argumentos
import com.example.nuevo3proyecto.model.DeltaruneCharacter

/**
 * Esta clase tiene como funcion la edicion de objetos de la lista
 * Este funciona de tal manera en la que simula la llamada del constructor de caracteristicas, pero
 * este recupera primero los datos de dicho personaje y luego aplica la logica
 * de eliminacion y agregado de personajes
 */

class EditField (
    var personajeDelta : DeltaruneCharacter,
    var updatePD : (DeltaruneCharacter) -> Unit
) : DialogFragment(){
    //Todas estas son las referencias del objeto argumento, que se usarán como recuperadores para los datos
    var arg_name : String = Argumentos.args_nombre
    var arg_desc : String = Argumentos.args_desc
    var arg_poder : String = Argumentos.args_poder
    var arg_edad: String = Argumentos.args_edad
    var arg_genero : String = Argumentos.args_genero
    var arg_URL : String = Argumentos.args_URL
    var arg_creador : String = Argumentos.args_creador
    var arg_tipo : String = Argumentos.args_tipo

    init {
        /*
        Prepararo el Bundle para pasárselo al Dialog.
         */
        val args = Bundle().apply {
            putString(arg_name, personajeDelta.nombre)
            putString(arg_desc, personajeDelta.descripcion)
            putString(arg_poder, personajeDelta.poder)
            putString(arg_edad.toString(), personajeDelta.edad)
            putString(arg_genero, personajeDelta.genero)
            putString(arg_URL, personajeDelta.imagen)
            putString(arg_creador, personajeDelta.creador)
            putString(arg_tipo, personajeDelta.tipo)


        }
        this.arguments = args

    }


    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        var builder = AlertDialog.Builder(requireContext())
        var inflater = requireActivity().layoutInflater


        var viewDialogNewPersonaje = inflater.inflate(R.layout.constructor, null)

        //Aqui se prestablecen los datos en el constructor
        setValuesIntoDialog(viewDialogNewPersonaje,arguments)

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
                    updatePD(newPersonaje)
                }

            }
            .setNegativeButton("Cancelar") { dialog, id ->
                dialog.cancel()
            }

        return builder.create()
    }

    //Aqui se obtienen los datos del holder del personaje
    private fun setValuesIntoDialog(viewHolderPersonajes: View, aguments : Bundle?){
        var binding = ConstructorBinding.bind(viewHolderPersonajes)
        if(aguments != null){
            binding.NombreInput.setText(aguments?.getString(arg_name))
            binding.DescipcionInput.setText(aguments?.getString(arg_desc))
            binding.PoderInput.setText(aguments?.getString(arg_poder))
            binding.EdadInput.setText(aguments?.getString(arg_edad))
            binding.GeneroInput.setText(aguments?.getString(arg_genero))
            binding.URLInput.setText(aguments?.getString(arg_URL))
            binding.CreaforInput.setText(aguments?.getString(arg_creador))
            binding.TipoInput.setText(aguments?.getString(arg_tipo))
        }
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