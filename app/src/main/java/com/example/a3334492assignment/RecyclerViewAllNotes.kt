package com.example.a3334492assignment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.security.AccessController.getContext

class RecyclerViewAllNotes(private val onClickDeleteNote : (SavedNote) -> Unit) : RecyclerView.Adapter<NoteViewHolder>(){
    var recyclerNotes = listOf<SavedNote>()

    fun replaceListAndRedraw(list : List<SavedNote>){
        recyclerNotes = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NoteViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view = inflater.inflate(R.layout.note_layout, parent, false)
        val newHolder = NoteViewHolder(view)
        return newHolder
    }

    override fun onBindViewHolder(
        holder: NoteViewHolder,
        position: Int
    ) {
        val currentNote = recyclerNotes[position]
        holder.deleteButton.setOnClickListener { onClickDeleteNote(currentNote) }
        holder.date.text = currentNote.date
        holder.note.text = currentNote.note
    }

    override fun getItemCount(): Int {
        return recyclerNotes.size
    }

}

class NoteViewHolder (view: View): RecyclerView.ViewHolder(view){
    val date = view.findViewById<TextView>(R.id.noteDate)
    val note = view.findViewById<TextView>(R.id.noteDetails)
    val deleteButton = view.findViewById<Button>(R.id.dButton)
}