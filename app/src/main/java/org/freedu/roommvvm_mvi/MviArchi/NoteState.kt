package org.freedu.roommvvm_mvi.MviArchi

import org.freedu.roommvvm_mvi.MVVM.Model.Note

data class NoteState(

    val notes: List<Note> = emptyList(),

    val isLoading: Boolean = false,

    val error: String? = null
)