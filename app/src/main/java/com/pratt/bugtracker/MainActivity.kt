package com.pratt.bugtracker

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.pratt.bugtracker.data.AppContainer
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: IssueAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize the app container just in case
        AppContainer.init(applicationContext)

        // Set up the adapter
        adapter = IssueAdapter { issue ->
            // TODO: We will open the edit screen here later!
        }

        // Set up the RecyclerView
        findViewById<RecyclerView>(R.id.recyclerIssues).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }

        // When the user clicks "+ New Issue", we will open the form (we'll build this next)
        findViewById<android.widget.Button>(R.id.btnNewIssue).setOnClickListener {
            // TODO: Open form screen
        }

        // Watch the database for live changes and update the list!
        lifecycleScope.launch {
            AppContainer.repository.allIssues.collect { list ->
                adapter.submit(list)
            }
        }
    }
}