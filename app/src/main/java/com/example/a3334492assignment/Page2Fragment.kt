package com.example.a3334492assignment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import kotlin.time.Duration

class Page2Fragment : Fragment() {
    lateinit var viewModel: MyViewModel
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        viewModel = activity?.run {
            ViewModelProvider(this)[MyViewModel::class.java]
        } ?: throw Exception("Invalid Activity")
        val view = inflater.inflate(R.layout.page2_fragment, container, false)
        val selectedDate = view.findViewById<TextView>(R.id.selectedDate)
        val valueObserver = Observer<String> { newValue ->
            selectedDate.text = newValue.toString()
        }
        val alertObserver = Observer<MessageTypes> { newAlert ->
            when(newAlert){
               MessageTypes.SUCCESSFUL -> Toast.makeText(requireContext(), "Saved note to the database", Toast.LENGTH_SHORT).show()
                MessageTypes.FAILED -> Toast.makeText(requireContext(), "Error saving note to the database", Toast.LENGTH_SHORT).show()
                MessageTypes.INVALID -> Toast.makeText(requireContext(), "Either or both date and note were empty or null", Toast.LENGTH_SHORT).show()
                MessageTypes.NEUTRAL -> {"nothing to report"}
                }

            if(newAlert != MessageTypes.NEUTRAL){
                viewModel.alert.setValue(MessageTypes.NEUTRAL)
            }
        }

        viewModel.date.observe(viewLifecycleOwner, valueObserver)
        viewModel.alert.observe(viewLifecycleOwner, alertObserver)
        val but = view.findViewById<Button>(R.id.vButton)
        val cbut = view.findViewById<Button>(R.id.cButton)
        val value = view.findViewById<EditText>(R.id.editValue)
        cbut.setOnClickListener {
            value.setText("")
            Toast.makeText(activity, "Cleared the input text", Toast.LENGTH_SHORT).show()
        }
        but.setOnClickListener {
            viewModel.note.setValue(value.getText().toString())
            viewModel.saveNote()
        }
        return view
    }
}