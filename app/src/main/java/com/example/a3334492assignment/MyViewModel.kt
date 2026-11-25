package com.example.a3334492assignment

import android.app.Application
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.AndroidViewModel

class MyViewModel(application: Application) : AndroidViewModel(application) {

    private val db : NoteDatabaseAdapter
    private val _note = MutableLiveData<String> ()
    private val _date = MutableLiveData<String> ()
    private val _allNotes = MutableLiveData<ArrayList<String>> ()
    private val _result = MutableLiveData<MessageTypes> ()

    val alert: MutableLiveData<MessageTypes>
        get() = _result

    val note: MutableLiveData<String>
        get() = _note

    val date: MutableLiveData<String>
        get() = _date

    val notes: MutableLiveData<ArrayList<String>> = _allNotes

    init {
        alert.setValue(MessageTypes.NEUTRAL)
        db = NoteDatabaseAdapter(application)
        db.open()
    }

    fun saveNote() {
        if (!_date.getValue().isNullOrEmpty() && !_note.getValue().isNullOrBlank()) {
            val id = db.insertNote(_date.getValue(), _note.getValue())
            if (id == (-1).toLong()) {
                alert.setValue(MessageTypes.FAILED)
            } else {
                alert.setValue(MessageTypes.SUCCESSFUL)
                _date.setValue("")
                _note.setValue("")
            }
        }
        else{
            alert.setValue(MessageTypes.INVALID)
        }
    }

    override fun onCleared() {
        super.onCleared()
        db.close()
    }

    }
