package com.example.a3334492assignment

import androidx.fragment.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider

class Page3Fragment : Fragment() {
    lateinit var viewModel: MyViewModel
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        viewModel = activity?.run { ViewModelProvider(this)[MyViewModel::class.java]
        } ?: throw Exception("Invalid Activity")
        val v = inflater.inflate(R.layout.page3_fragment, container, false)
        val valueView = v.findViewById<TextView>(R.id.textView)
        val dateView = v.findViewById<TextView>(R.id.dateView)
        val valueObserver = Observer<String> { newValue ->
            valueView.text = newValue.toString()
        }
        val dateObserver = Observer<String>{ newValue ->
            dateView.text = newValue.toString()
        }
        viewModel.value.observe(viewLifecycleOwner, valueObserver)
        viewModel.date.observe(viewLifecycleOwner, dateObserver)
        return v;
    }
}