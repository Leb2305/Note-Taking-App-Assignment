package com.example.a3334492assignment

import android.app.Application
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.AndroidViewModel

class MyViewModel(application: Application) : AndroidViewModel(application) {

    private lateinit var db : NoteDatabaseAdapter
    private val _value = MutableLiveData<String> ()
    private val _date = MutableLiveData<String> ()

    init {
        db = NoteDatabaseAdapter(application)
        db.open()
    }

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