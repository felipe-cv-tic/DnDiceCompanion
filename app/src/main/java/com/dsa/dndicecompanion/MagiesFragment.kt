package com.dsa.dndicecompanion

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.TextInputEditText

class MagiesFragment : Fragment(R.layout.fragment_magies) {

    private val viewModel: MagiesViewModel by activityViewModels()

    private lateinit var adapter: MagiaAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.carregar(
            listOf(
                MagiaItem("1", getString(R.string.magia_bola_nom), getString(R.string.magia_bola_stats), getString(R.string.magia_bola_nivell), getString(R.string.magia_bola_desc)),
                MagiaItem("2", getString(R.string.magia_gel_nom), getString(R.string.magia_gel_stats), getString(R.string.magia_gel_nivell), getString(R.string.magia_gel_desc)),
                MagiaItem("3", getString(R.string.magia_curacio_nom), getString(R.string.magia_curacio_stats), getString(R.string.magia_curacio_nivell), getString(R.string.magia_curacio_desc))
            )
        )

        val recyclerView = view.findViewById<RecyclerView>(R.id.rv_magies)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        adapter = MagiaAdapter(
            items = emptyList(),
            onItemClick = { item ->
                Log.d("MagiesFragment", "Seleccionada màgia: ${item.name}")
            },
            onEditClick = { item ->
                DialegModificar.newInstance(item.id, item.name).show(childFragmentManager, "DialegModificar")
            },
            onDeleteClick = { item ->
                viewModel.eliminar(item)
                Log.d("MagiesFragment", "Eliminada màgia: ${item.name}")
                Toast.makeText(requireContext(), getString(R.string.toast_eliminada, item.name), Toast.LENGTH_SHORT).show()
            }
        )

        recyclerView.adapter = adapter

        childFragmentManager.setFragmentResultListener(DialegModificar.RESULTAT, viewLifecycleOwner) { _, resultat ->
            val id = resultat.getString("id") ?: return@setFragmentResultListener
            val nouNom = resultat.getString("nom") ?: return@setFragmentResultListener
            viewModel.modificar(id, nouNom)
            Log.d("MagiesFragment", "Modificada màgia: $nouNom")
            Toast.makeText(requireContext(), getString(R.string.toast_modificada, nouNom), Toast.LENGTH_SHORT).show()
        }

        viewModel.magies.observe(viewLifecycleOwner) { magies ->
            adapter.updateList(magies)
        }

        viewModel.filtrar("")
        view.findViewById<TextInputEditText>(R.id.et_search_magies).doOnTextChanged { text, _, _, _ ->
            viewModel.filtrar(text.toString())
        }

        view.findViewById<FloatingActionButton>(R.id.AddMagic)?.setOnClickListener {
            val newMagic = MagiaItem(
                "${System.currentTimeMillis()}",
                getString(R.string.nova_magia_nom, viewModel.total() + 1),
                getString(R.string.nova_magia_stats),
                getString(R.string.nova_magia_nivell),
                getString(R.string.nova_magia_desc)
            )
            viewModel.afegir(newMagic)
            Log.d("MagiesFragment", "Afegida màgia: ${newMagic.name}")
            Toast.makeText(requireContext(), getString(R.string.toast_afegida, newMagic.name), Toast.LENGTH_SHORT).show()
        }
    }
}
