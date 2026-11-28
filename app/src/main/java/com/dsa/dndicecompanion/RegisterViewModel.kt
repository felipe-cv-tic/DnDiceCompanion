package com.dsa.dndicecompanion

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

data class ErrorsRegistre(
    val usuari: Int? = null,
    val email: Int? = null,
    val telefon: Int? = null,
    val contrasenya: Int? = null,
    val confirmarContrasenya: Int? = null
)

class RegisterViewModel : ViewModel() {

    private val _errors = MutableLiveData(ErrorsRegistre())
    val errors: LiveData<ErrorsRegistre> = _errors

    private val _registreCorrecte = MutableLiveData(false)
    val registreCorrecte: LiveData<Boolean> = _registreCorrecte

    fun registrar(
        usuari: String,
        email: String,
        telefon: String,
        contrasenya: String,
        confirmarContrasenya: String
    ) {
        val nousErrors = ErrorsRegistre(
            usuari = validarUsuari(usuari.trim()),
            email = validarEmail(email.trim()),
            telefon = validarTelefon(telefon.trim()),
            contrasenya = validarContrasenya(contrasenya),
            confirmarContrasenya = validarConfirmacio(contrasenya, confirmarContrasenya)
        )
        _errors.value = nousErrors
        _registreCorrecte.value = nousErrors == ErrorsRegistre()
    }

    private fun validarUsuari(usuari: String): Int? =
        if (usuari.isEmpty()) R.string.error_camp_buit else null

    private fun validarEmail(email: String): Int? = when {
        email.isEmpty() -> R.string.error_camp_buit
        !email.esEmailValid -> R.string.error_email
        else -> null
    }

    private fun validarTelefon(telefon: String): Int? = when {
        telefon.isEmpty() -> R.string.error_camp_buit
        !telefon.esTelefonValid -> R.string.error_telefon
        else -> null
    }

    private fun validarContrasenya(contrasenya: String): Int? = when {
        contrasenya.isEmpty() -> R.string.error_camp_buit
        !contrasenya.esContrasenyaValida -> R.string.error_contrasenya
        else -> null
    }

    private fun validarConfirmacio(contrasenya: String, confirmarContrasenya: String): Int? = when {
        confirmarContrasenya.isEmpty() -> R.string.error_camp_buit
        confirmarContrasenya != contrasenya -> R.string.error_contrasenyes
        else -> null
    }
}
