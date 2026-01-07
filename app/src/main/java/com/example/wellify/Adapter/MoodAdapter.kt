package com.example.wellify.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.wellify.R
import com.example.wellify.models.Mood

class MoodAdapter(
    private val moods: MutableList<Mood>,
    private val onDeleteClick: (Int) -> Unit // lambda for delete action
) : RecyclerView.Adapter<MoodAdapter.MoodViewHolder>() {

    class MoodViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val emojiText: TextView = itemView.findViewById(R.id.emojiText)
        val noteText: TextView = itemView.findViewById(R.id.noteText)
        val dateTimeText: TextView = itemView.findViewById(R.id.dateTimeText)
        val deleteBtn: ImageButton = itemView.findViewById(R.id.deleteBtn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MoodViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mood, parent, false)
        return MoodViewHolder(view)
    }

    override fun onBindViewHolder(holder: MoodViewHolder, position: Int) {
        val mood = moods[position]
        holder.emojiText.text = mood.emoji
        holder.noteText.text = mood.note
        holder.dateTimeText.text = mood.dateTime

        // Delete button click
        holder.deleteBtn.setOnClickListener {
            onDeleteClick(position)
        }
    }

    override fun getItemCount(): Int = moods.size
}
