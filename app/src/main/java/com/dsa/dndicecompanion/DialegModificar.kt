package com.dsa.dndicecompanion

import android.app.Dialog
import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.core.os.bundleOf
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.setFragmentResult

/** Mostra un diàleg per canviar el nom d'un element. */
class DialegModificar : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val input = EditText(requireContext())
        input.id = android.R.id.edit
        input.setText(requireArguments().getString("nom"))
        input.hint = getString(R.string.dialeg_modificar_hint)
        input.importantForAutofill = View.IMPORTANT_FOR_AUTOFILL_NO

        return AlertDialog.Builder(requireContext())
            .setTitle(R.string.dialeg_modificar_titol)
            .setView(input)
            .setPositiveButton(android.R.string.ok) { _, _ ->
                val nouNom = input.text.toString().trim()
                if (nouNom.isNotEmpty()) {
                    setFragmentResult(RESULTAT, bundleOf("id" to requireArguments().getString("id"), "nom" to nouNom))
                }
            }
            .setNegativeButton(android.R.string.cancel, null)
            .create()
    }

    companion object {
        const val RESULTAT = "modificar"

        fun newInstance(id: String, nom: String) = DialegModificar().apply {
            arguments = bundleOf("id" to id, "nom" to nom)
        }
    }
}
