package org.freedu.roommvvm_mvi.MVVM.View

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import org.freedu.roommvvm_mvi.MviArchi.NoteIntent
import org.freedu.roommvvm_mvi.R
import org.freedu.roommvvm_mvi.MVVM.ViewModel.NoteViewModel
import org.freedu.roommvvm_mvi.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding

    private lateinit var viewModel : NoteViewModel

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAdd.setOnClickListener {
            startActivity(Intent(this, AddActivity::class.java))
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel = ViewModelProvider(this)[NoteViewModel::class.java] //what is viewModel Provider

        viewModel.state.observe(this) { state ->

            val list = state.notes

            binding.countBtn.text = "Total Notes : ${list.size}"

            val adapter = NoteAdapter(
                list,
                onEdit = { note ->

                    val intent = Intent(this, AddActivity::class.java)
                    intent.putExtra("id", note.id)
                    intent.putExtra("name", note.name)
                    intent.putExtra("address", note.address)
                    intent.putExtra("phone", note.phone)
                    startActivity(intent)
                },
                onDelete = { note ->

                    val view = layoutInflater.inflate(R.layout.dialog_delete, null)

                    val dialog = MaterialAlertDialogBuilder(this)
                        .setView(view)
                        .create()

                    view.findViewById<Button>(R.id.btnConfirmDelete).setOnClickListener {

                        viewModel.processIntent(NoteIntent.Delete(note))

                        dialog.dismiss()
                    }

                    dialog.show()
                }
            )

            binding.recyclerView.adapter = adapter
        }
    }
    override fun onResume() {
        super.onResume()
        viewModel.processIntent(NoteIntent.LoadNotes)
    }
}