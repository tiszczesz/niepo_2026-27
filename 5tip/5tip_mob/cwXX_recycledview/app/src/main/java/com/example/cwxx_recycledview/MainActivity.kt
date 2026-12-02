package com.example.cwxx_recycledview

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Date

class MainActivity : AppCompatActivity() {
    private val tasks = mutableListOf<ToDo>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (savedInstanceState == null) {
            resources.getStringArray(R.array.example_tasks).forEach { content ->
                tasks.add(ToDo(content, false, Date()))
            }
        } else {
            val contents = savedInstanceState.getStringArrayList("contents")
            val checked = savedInstanceState.getBooleanArray("checked")
            val dates = savedInstanceState.getLongArray("dates")
            if (contents != null && checked != null && dates != null) {
                for (i in contents.indices) {
                    tasks.add(ToDo(contents[i], checked[i], Date(dates[i])))
                }
            }
        }

        val adapter = ToDoAdapter(tasks)
        findViewById<RecyclerView>(R.id.task_list).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            this.adapter = adapter
        }

        val content = findViewById<EditText>(R.id.task_content)
        findViewById<Button>(R.id.add_task).setOnClickListener {
            val text = content.text.toString().trim()
            if (text.isEmpty()) {
                content.error = getString(R.string.task_content_required)
            } else {
                tasks.add(ToDo(text, false, Date()))
                adapter.notifyItemInserted(tasks.lastIndex)
                content.text.clear()
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putStringArrayList("contents", ArrayList(tasks.map { it.content }))
        outState.putBooleanArray("checked", tasks.map { it.isChecked }.toBooleanArray())
        outState.putLongArray("dates", tasks.map { it.data.time }.toLongArray())
    }
}