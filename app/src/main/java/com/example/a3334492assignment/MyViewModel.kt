package com.example.a3334492assignment

import android.app.Application
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.AndroidViewModel

class MyViewModel(application: Application) : AndroidViewModel(application) {

    private val db : NoteDatabaseAdapter
    private val _note = MutableLiveData<String> ()
    private val _date = MutableLiveData<String> ()
    private val _allNotes = MutableLiveData<List<SavedNote>> ()
    private val _result = MutableLiveData<MessageTypes> ()

    val alert: MutableLiveData<MessageTypes>
        get() = _result

    val note: MutableLiveData<String>
        get() = _note

    val date: MutableLiveData<String>
        get() = _date

    val notes: MutableLiveData<List<SavedNote>> = _allNotes

    companion object{
        const val VIEW_MODEL = "view model"
    }

    init {
        _result.setValue(MessageTypes.NEUTRAL)
        db = NoteDatabaseAdapter(application)
        db.open()
        listAllNotes()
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
                listAllNotes()
            }
        }
        else{
            alert.setValue(MessageTypes.INVALID)
        }
    }

    fun listAllNotes() {
        notes.setValue(db.getAllNotes())
        Log.d(VIEW_MODEL, "All notes Size : " + db.getAllNotes().size.toString())
    }

    fun deleteNote(id: Long) {
       val isDeleted = db.deleteNote(id)
        if(isDeleted){
            listAllNotes()
        }
        else{
            Log.e(VIEW_MODEL, "The note with ID : $id, could not be deleted")
        }
    }

    override fun onCleared() {
        super.onCleared()
        db.close()
    }

    }
