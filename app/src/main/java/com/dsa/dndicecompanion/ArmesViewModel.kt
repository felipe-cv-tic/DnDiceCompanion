package com.dsa.dndicecompanion

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ArmesViewModel : ViewModel() {

    private val llistaCompleta = mutableListOf<ArmaItem>()
    private var textFiltre = ""

    private val _armes = MutableLiveData<List<ArmaItem>>(emptyList())
    val armes: LiveData<List<ArmaItem>> = _armes

    fun carregar(inicials: List<ArmaItem>) {
        if (llistaCompleta.isEmpty()) {
            llistaCompleta.addAll(inicials)
            aplicarFiltre()
        }
    }

    fun total(): Int = llistaCompleta.size

    fun afegir(arma: ArmaItem) {
        llistaCompleta.add(arma)
        aplicarFiltre()
    }

    fun eliminar(arma: ArmaItem) {
        llistaCompleta.remove(arma)
        aplicarFiltre()
    }

    fun modificar(arma: ArmaItem, nouNom: String) {
        arma.name = nouNom
        aplicarFiltre()
    }

    fun filtrar(text: String) {
        textFiltre = text.trim()
        aplicarFiltre()
    }

    private fun aplicarFiltre() {
        _armes.value = llistaCompleta.filter {
            it.name.contains(textFiltre, ignoreCase = true) ||
                    it.type.contains(textFiltre, ignoreCase = true)
        }
    }
}
