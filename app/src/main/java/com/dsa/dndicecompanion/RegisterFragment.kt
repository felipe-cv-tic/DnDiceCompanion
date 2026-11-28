package com.dsa.dndicecompanion

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class RegisterFragment : Fragment(R.layout.register) {

    private val viewModel: RegisterViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tilUsuari = view.findViewById<TextInputLayout>(R.id.til_usuari)
        val tilEmail = view.findViewById<TextInputLayout>(R.id.til_email)
        val tilTelefon = view.findViewById<TextInputLayout>(R.id.til_telefon)
        val tilContrasenya = view.findViewById<TextInputLayout>(R.id.til_contrasenya)
        val tilConfirmar = view.findViewById<TextInputLayout>(R.id.til_confirmar_contrasenya)
        val etUsuari = view.findViewById<TextInputEditText>(R.id.et_usuari)
        val etEmail = view.findViewById<TextInputEditText>(R.id.et_email)
        val etTelefon = view.findViewById<TextInputEditText>(R.id.et_telefon)
        val etContrasenya = view.findViewById<TextInputEditText>(R.id.et_contrasenya)
        val etConfirmar = view.findViewById<TextInputEditText>(R.id.et_confirmar_contrasenya)

        viewModel.errors.observe(viewLifecycleOwner) { errors ->
            tilUsuari.error = errors.usuari?.let { getString(it) }
            tilEmail.error = errors.email?.let { getString(it) }
            tilTelefon.error = errors.telefon?.let { getString(it) }
            tilContrasenya.error = errors.contrasenya?.let { getString(it) }
            tilConfirmar.error = errors.confirmarContrasenya?.let { getString(it) }
        }

        viewModel.registreCorrecte.observe(viewLifecycleOwner) { correcte ->
            if (correcte) {
                Toast.makeText(requireContext(), R.string.toast_compte_creat, Toast.LENGTH_SHORT).show()
                parentFragmentManager.popBackStack()
            }
        }

        view.findViewById<MaterialButton>(R.id.btn_registre).setOnClickListener {
            viewModel.registrar(
                etUsuari.text.toString(),
                etEmail.text.toString(),
                etTelefon.text.toString(),
                etContrasenya.text.toString(),
                etConfirmar.text.toString()
            )
        }

        view.findViewById<MaterialButton>(R.id.btn_entrar).setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        view.findViewById<View>(R.id.noLogin).setOnClickListener {
            (requireActivity() as MainActivity).mostrarPersonatges()
        }

        view.findViewById<View>(R.id.btn_preferencies).setOnClickListener {
            (requireActivity() as MainActivity).obrirPantalla(SettingsFragment())
        }
    }
}
