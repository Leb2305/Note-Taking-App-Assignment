package com.example.a3334492assignment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider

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
        viewModel.date.observe(viewLifecycleOwner, valueObserver)
        val but = view.findViewById<Button>(R.id.vButton)
        val cbut = view.findViewById<Button>(R.id.cButton)
        val value = view.findViewById<EditText>(R.id.editValue)
        cbut.setOnClickListener {
            value.setText("")
            viewModel.value.setValue(value.getText().toString())
        }
        but.setOnClickListener {
            viewModel.value.setValue(value.getText().toString())
        }
        return view
    }
}