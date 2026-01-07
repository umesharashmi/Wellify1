package com.example.wellify

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.wellify.Adapter.HabitAdapter
import com.example.wellify.models.Habit
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HabitFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: HabitAdapter
    private lateinit var fabAdd: FloatingActionButton
    private var habits = mutableListOf<Habit>()

    // Progress tracking
    private lateinit var progressBar: ProgressBar
    private lateinit var txtProgress: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_habit, container, false)

        recyclerView = view.findViewById(R.id.recyclerHabits)
        fabAdd = view.findViewById(R.id.fabAdd)
        progressBar = view.findViewById(R.id.progressBar)
        txtProgress = view.findViewById(R.id.txtProgress)

        // Load saved habits
        habits = PrefHelper.loadHabits(requireContext())

        // Initialize adapter with progress callback
        adapter = HabitAdapter(
            habits,
            onDelete = { habit ->
                habits.remove(habit)
                saveHabits()
                adapter.notifyDataSetChanged()
                updateProgress()
            },
            onUpdate = { habit ->
                showUpdateDialog(habit)
            },
            onProgressChange = {
                updateProgress() // when a checkbox (done/undone) is clicked
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        fabAdd.setOnClickListener {
            showAddHabitDialog()
        }

        // Show progress on start
        updateProgress()

        return view
    }

    private fun showAddHabitDialog() {
        val input = EditText(requireContext())
        AlertDialog.Builder(requireContext())
            .setTitle("Add New Habit")
            .setView(input)
            .setPositiveButton("Add") { _, _ ->
                val habitName = input.text.toString()
                if (habitName.isNotEmpty()) {
                    val newHabit = Habit(habitName, false)
                    habits.add(newHabit)
                    saveHabits()
                    adapter.notifyDataSetChanged()
                    updateProgress()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showUpdateDialog(habit: Habit) {
        val input = EditText(requireContext())
        input.setText(habit.habitname)

        AlertDialog.Builder(requireContext())
            .setTitle("Update Habit")
            .setView(input)
            .setPositiveButton("Update") { _, _ ->
                val updatedName = input.text.toString()
                if (updatedName.isNotEmpty()) {
                    habit.habitname = updatedName
                    saveHabits()
                    adapter.notifyDataSetChanged()
                    updateProgress()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun saveHabits() {
        PrefHelper.saveHabits(requireContext(), habits)
    }

    // Update progress bar and text
    private fun updateProgress() {
        if (habits.isEmpty()) {
            progressBar.progress = 0
            txtProgress.text = "Progress: 0%"
            return
        }

        val completed = habits.count { it.isComplete }
        val progress = (completed * 100) / habits.size

        progressBar.progress = progress
        txtProgress.text = "Progress: $progress% ($completed / ${habits.size})"
    }
}
