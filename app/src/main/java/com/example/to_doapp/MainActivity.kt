package com.example.to_doapp

import android.app.AlertDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTask: EditText
    private lateinit var listView: ListView
    private lateinit var btnAdd: Button

    private val taskList = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTask = findViewById(R.id.editTask)
        listView = findViewById(R.id.listView)
        btnAdd = findViewById(R.id.btnAdd)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            taskList
        )

        listView.adapter = adapter

        // ➕ ADD TASK
        btnAdd.setOnClickListener {
            val task = editTask.text.toString()

            if (task.isNotEmpty()) {
                taskList.add(task)
                adapter.notifyDataSetChanged()
                editTask.text.clear()

                Toast.makeText(this, "Task Added", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Enter task", Toast.LENGTH_SHORT).show()
            }
        }

        // ✏ EDIT TASK
        listView.setOnItemClickListener { _, _, position, _ ->

            val input = EditText(this)
            input.setText(taskList[position])

            AlertDialog.Builder(this)
                .setTitle("Edit Task")
                .setView(input)
                .setPositiveButton("Save") { _, _ ->
                    taskList[position] = input.text.toString()
                    adapter.notifyDataSetChanged()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        // ❌ DELETE TASK
        listView.setOnItemLongClickListener { _, _, position, _ ->
            taskList.removeAt(position)
            adapter.notifyDataSetChanged()
            true
        }
    }
}