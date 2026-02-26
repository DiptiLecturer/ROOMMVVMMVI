package org.freedu.roommvvm_mvi.MVVM.Repository

import org.freedu.roommvvm_mvi.MVVM.Model.Note
import org.freedu.roommvvm_mvi.MVVM.Dao.NoteDao

class NoteRepository(private val noteDao: NoteDao) {


    fun getAllNotesFromRepo(): List<Note>{
        return noteDao.getAllNotes()
    }
    fun insert(note: Note){
        noteDao.insert(note)
    }
    fun update(note: Note){
        noteDao.update(note)
    }
    fun delete(note: Note){
        noteDao.delete(note)
    }

}