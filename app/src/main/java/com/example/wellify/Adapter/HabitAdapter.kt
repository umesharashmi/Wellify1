package com.example.wellify.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import androidx.recyclerview.widget.RecyclerView
import com.example.wellify.PrefHelper
import com.example.wellify.R
import com.example.wellify.models.Habit

class HabitAdapter(
    private val habits: MutableList<Habit>,
    private val onDelete: (Habit) -> Unit,
    private val onUpdate: (Habit) -> Unit,
    private val onProgressChange: () -> Unit //
) : RecyclerView.Adapter<HabitAdapter.HabitViewHolder>() {

    inner class HabitViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val checkbox: CheckBox = view.findViewById(R.id.checkHabit)
        val deletebtn: ImageButton = view.findViewById(R.id.btnDeleteHabit)
        val btnUpdate: ImageButton = view.findViewById(R.id.btnUpdateHabit)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HabitViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_habit, parent, false)
        return HabitViewHolder(view)
    }

    override fun getItemCount(): Int = habits.size

    override fun onBindViewHolder(holder: HabitViewHolder, position: Int) {
        val habit = habits[position]
        holder.checkbox.text = habit.habitname
        holder.checkbox.isChecked = habit.isComplete

        // Update habit completion + progress
        holder.checkbox.setOnCheckedChangeListener { _, isChecked ->
            habit.isComplete = isChecked
            PrefHelper.saveHabits(holder.itemView.context, habits) // save changes
            onProgressChange() // 🟢 notify fragment to update progress bar
        }

        // 🗑 Delete habit
        holder.deletebtn.setOnClickListener {
            onDelete(habit)
        }

        // ✏ Update habit
        holder.btnUpdate.setOnClickListener {
            onUpdate(habit)
        }
    }
}
