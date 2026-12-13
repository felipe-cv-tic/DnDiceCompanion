package com.dsa.dndicecompanion

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MagiesViewModel : ViewModel() {

    private val llistaCompleta = mutableListOf<MagiaItem>()
    private var textFiltre = ""
    private var carregat = false

    private val _magies = MutableLiveData<List<MagiaItem>>(emptyList())
    val magies: LiveData<List<MagiaItem>> = _magies

    fun carregar(inicials: List<MagiaItem>) {
        if (!carregat) {
            carregat = true
            llistaCompleta.addAll(inicials)
            aplicarFiltre()
        }
    }

    fun total(): Int = llistaCompleta.size

    fun afegir(magia: MagiaItem) {
        llistaCompleta.add(magia)
        aplicarFiltre()
    }

    fun eliminar(magia: MagiaItem) {
        llistaCompleta.remove(magia)
        aplicarFiltre()
    }

    fun modificar(id: String, nouNom: String) {
        llistaCompleta.find { it.id == id }?.name = nouNom
        aplicarFiltre()
    }

    fun filtrar(text: String) {
        textFiltre = text.trim()
        aplicarFiltre()
    }

    private fun aplicarFiltre() {
        _magies.value = llistaCompleta.filter {
            it.name.contains(textFiltre, ignoreCase = true) ||
                    it.level.contains(textFiltre, ignoreCase = true)
        }
    }
}
