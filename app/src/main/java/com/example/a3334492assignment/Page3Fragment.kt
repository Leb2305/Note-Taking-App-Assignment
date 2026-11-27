package com.example.a3334492assignment

import androidx.fragment.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class Page3Fragment : Fragment() {
    lateinit var viewModel: MyViewModel
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        viewModel = activity?.run {
            ViewModelProvider(this)[MyViewModel::class.java]
        } ?: throw Exception("Invalid Activity")
        val v = inflater.inflate(R.layout.page3_fragment, container, false)
        val listView = v.findViewById<RecyclerView>(R.id.viewNotes)
        listView.layoutManager = LinearLayoutManager(requireContext())
        val viewAdapter = RecyclerViewAllNotes() { currentNote ->
            AlertDialog.Builder(requireContext())
                .setTitle("Delete this note?")
                .setMessage("${currentNote.date} - ${currentNote.note}")
                .setPositiveButton("Delete") { _, _ ->
                    viewModel.deleteNote(currentNote.id)
                }.setNegativeButton("Cancel", null)
                    .show()
        }
        listView.adapter = viewAdapter
        val noteObserver = Observer<List<SavedNote>> { newNotes ->
            viewAdapter.replaceListAndRedraw(newNotes)
        }
        viewModel.notes.observe(viewLifecycleOwner, noteObserver)
        return v;
    }
}