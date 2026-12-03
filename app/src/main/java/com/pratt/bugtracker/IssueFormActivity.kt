package com.pratt.bugtracker

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.pratt.bugtracker.data.AppContainer
import com.pratt.bugtracker.data.IssueEntity
import com.pratt.bugtracker.data.IssueStatus
import com.pratt.bugtracker.data.Priority
import kotlinx.coroutines.launch

class IssueFormActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        val edtTitle = findViewById<EditText>(R.id.edtTitle)
        val edtDesc = findViewById<EditText>(R.id.edtDescription)
        val spinner = findViewById<Spinner>(R.id.spinnerPriority)
        val btnSave = findViewById<Button>(R.id.btnSave)

        // Fill the dropdown menu with our priorities (LOW, MEDIUM, HIGH, CRITICAL)
        val priorities = Priority.values()
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, priorities.map { it.name })

        btnSave.setOnClickListener {
            val title = edtTitle.text.toString().trim()

            // Don't let them save an empty title!
            if (title.isBlank()) {
                Toast.makeText(this, "Title is required!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val priority = priorities[spinner.selectedItemPosition]

            // Save to the database in the background
            lifecycleScope.launch {
                AppContainer.repository.createIssue(
                    IssueEntity(
                        title = title,
                        description = edtDesc.text.toString(),
                        priority = priority,
                        status = IssueStatus.OPEN,
                        createdAt = System.currentTimeMillis()
                    )
                )
                finish() // Close the form and go back to the list
            }
        }
    }
}