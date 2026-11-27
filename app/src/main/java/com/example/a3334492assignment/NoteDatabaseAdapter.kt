package com.example.a3334492assignment

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.SQLException
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteException
import android.database.sqlite.SQLiteOpenHelper

class NoteDatabaseAdapter (private val dbContext: Context){
    private val DBHelper : DatabaseHelper

    private lateinit var db : SQLiteDatabase

    companion object{
        const val KEY_ID = "id"
        const val KEY_DATE = "date"
        const val KEY_NOTE = "note"
        const val DATABASE_NAME = "saved notes"
        const val DATABASE_TABLE = "notes"
        const val DATABASE_VERSION = 1
    }

    init {
        DBHelper = DatabaseHelper(dbContext)
    }

    private class DatabaseHelper(context : Context?):
        SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION){

            override fun onCreate(db : SQLiteDatabase) {
                db.execSQL(
                    "create table " + DATABASE_TABLE + "(" +
                            "id integer primary key autoincrement," +
                            "date text not null," +
                            "note text not null)"
                )
            }

            override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
                db.execSQL("DROP TABLE IF EXISTS ${DATABASE_TABLE}")
                onCreate(db)
            }
        }

    @Throws(SQLiteException::class)
    fun open(): NoteDatabaseAdapter{
        db = DBHelper.writableDatabase
        return this
    }

    fun close(){
        DBHelper.close()
    }

    fun insertNote(date: String?, note: String?): Long {
        val contentValues = ContentValues()
        contentValues.put(KEY_DATE, date)
        contentValues.put(KEY_NOTE, note)
        return db.insert(DATABASE_TABLE, null, contentValues)
    }

    @Throws(SQLiteException::class)
    fun getAllNotes(): List<SavedNote> {
        val columns = arrayOf(KEY_ID, KEY_DATE, KEY_NOTE)
        val allNotes = mutableListOf<SavedNote>()
        val result = db.query(DATABASE_TABLE, columns, null,null,null,null,KEY_ID,null)
        val id = result.getColumnIndexOrThrow(KEY_ID)
        val date = result.getColumnIndexOrThrow(KEY_DATE)
        val note = result.getColumnIndexOrThrow(KEY_NOTE)
        while (result.moveToNext() == true){
            val noteID = result.getLong(id)
            val noteDate = result.getString(date)
            val noteDetails = result.getString(note)
            val newNote = SavedNote(noteID,noteDate, noteDetails)
            allNotes.add(newNote)
        }
        result.close()
        return allNotes
    }

    fun deleteNote(id: Long): Boolean{
        val where = "$KEY_ID=?"
        return db.delete(DATABASE_TABLE,where , arrayOf(id.toString())) > 0

    }


}