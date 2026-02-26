package org.freedu.roommvvm_mvi.MVVM.Dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import org.freedu.roommvvm_mvi.MVVM.Model.Note

@Dao//Data Access Object
interface NoteDao {

    @Insert//to insert data in the table
    fun insert(note: Note)

    @Update//to Update data in the table
    fun update(note: Note)

    @Delete//to delete data in the table
    fun delete(note: Note)

    //to get data from the table-> select all from table
    @Query("SELECT * FROM notes")
    fun getAllNotes(): List<Note>
}