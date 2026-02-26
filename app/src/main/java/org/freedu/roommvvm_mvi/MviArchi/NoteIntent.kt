package org.freedu.roommvvm_mvi.MviArchi

import org.freedu.roommvvm_mvi.MVVM.Model.Note

sealed class NoteIntent {

    object LoadNotes : NoteIntent()

    data class Insert(val note: Note) : NoteIntent()

    data class Update(val note: Note) : NoteIntent()

    data class Delete(val note: Note) : NoteIntent()
}