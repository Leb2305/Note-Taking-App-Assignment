package com.example.a3334492assignment

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MyViewModel : ViewModel() {
    private val _value = MutableLiveData<String> ()
    private val _date = MutableLiveData<String> ()

    val value: MutableLiveData<String>
        get() = _value
    init {
        _value.value = "default"
    }

    val date: MutableLiveData<String>
        get() = _date
    init {
        _date.value
    }


}