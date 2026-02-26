package org.freedu.roommvvm_mvi.MVVM.View

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import org.freedu.roommvvm_mvi.MVVM.Model.Note
import org.freedu.roommvvm_mvi.MviArchi.NoteIntent
import org.freedu.roommvvm_mvi.MVVM.ViewModel.NoteViewModel
import org.freedu.roommvvm_mvi.databinding.ActivityAddBinding

class AddActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddBinding
    private lateinit var viewModel: NoteViewModel
    private var noteid = -1

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Initialize Binding
        enableEdgeToEdge()
        binding = ActivityAddBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 2. Handle System Bar Padding (prevents UI overlap with status bar)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 3. Initialize ViewModel
        viewModel = ViewModelProvider(this)[NoteViewModel::class.java]

        // 4. Check if we are Editing or Adding
        noteid = intent.getIntExtra("id", -1)

        if (noteid != -1) {
            // UPDATE MODE: Fill fields and change UI labels
            binding.title.text = "Update Note"
            binding.subtitle.text = "Modify the contact details below"
            binding.btnSave.text = "Update Note"

            binding.nameET.setText(intent.getStringExtra("name"))
            binding.addressET.setText(intent.getStringExtra("address"))
            binding.phoneET.setText(intent.getStringExtra("phone"))
        } else {
            // ADD MODE: Ensure labels are set correctly
            binding.title.text = "Add Note"
            binding.subtitle.text = "Fill in the contact details below"
            binding.btnSave.text = "Save Note"
        }

        // 5. Save/Update Button Logic
        binding.btnSave.setOnClickListener {
            val name = binding.nameET.text.toString().trim()
            val address = binding.addressET.text.toString().trim()
            val phone = binding.phoneET.text.toString().trim()

            // Basic validation
            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Please fill in Name and Phone", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (noteid == -1) {
                // INSERT NEW NOTE
                viewModel.processIntent(
                    NoteIntent.Insert(
                    Note(name = name, address = address, phone = phone)
                ))
            } else {
                // UPDATE EXISTING NOTE
                viewModel.processIntent(
                    NoteIntent.Update(
                    Note(id = noteid, name = name, address = address, phone = phone)
                ))
            }

            Toast.makeText(this, "Data saved successfully", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}