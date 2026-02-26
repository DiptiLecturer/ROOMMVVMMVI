package org.freedu.roommvvm_mvi.MVVM.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import org.freedu.roommvvm_mvi.MVVM.Database.AppDatabase
import org.freedu.roommvvm_mvi.MviArchi.NoteIntent
import org.freedu.roommvvm_mvi.MviArchi.NoteState
import org.freedu.roommvvm_mvi.MVVM.Repository.NoteRepository

class NoteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: NoteRepository

    private val _state = MutableLiveData(NoteState())
    val state: LiveData<NoteState> = _state

    init {
        val dao = AppDatabase.Companion.getDatabase(application).noteDao()
        repository = NoteRepository(dao)

        processIntent(NoteIntent.LoadNotes)
    }

    fun processIntent(intent: NoteIntent) {

        when (intent) {

            is NoteIntent.LoadNotes -> loadNotes()

            is NoteIntent.Insert -> {
                repository.insert(intent.note)
                loadNotes()
            }

            is NoteIntent.Update -> {
                repository.update(intent.note)
                loadNotes()
            }

            is NoteIntent.Delete -> {
                repository.delete(intent.note)
                loadNotes()
            }
        }
    }

    private fun loadNotes() {

        val notesList = repository.getAllNotesFromRepo()

        _state.value = NoteState(
            notes = notesList,
            isLoading = false
        )
    }
}