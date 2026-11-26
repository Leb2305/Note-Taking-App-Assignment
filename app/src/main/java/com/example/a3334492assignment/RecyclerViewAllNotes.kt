package com.example.a3334492assignment

import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RecyclerViewAllNotes() : RecyclerView.Adapter<NoteViewHolder>(){
    var recyclerNotes = listOf<SavedNote>()

    fun replaceListAndRedraw(list : List<SavedNote>){
        recyclerNotes = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NoteViewHolder {
        TODO("Not yet implemented")
    }

    override fun onBindViewHolder(
        holder: NoteViewHolder,
        position: Int
    ) {
        TODO("Not yet implemented")
    }

    override fun getItemCount(): Int {
        TODO("Not yet implemented")
    }

}

class NoteViewHolder (view: View): RecyclerView.ViewHolder(view){
    val date = view.findViewById<TextView>(R.id.noteDate)
    val note = view.findViewById<TextView>(R.id.noteDetails)
}