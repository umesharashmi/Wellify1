package com.example.wellify

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.wellify.Adapter.MoodAdapter
import com.example.wellify.models.Mood
import java.text.SimpleDateFormat
import java.util.*

class MoodFragment : Fragment() {

    private lateinit var moodList: MutableList<Mood>
    private lateinit var adapter: MoodAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_mood, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Find views
        val noteEditText = view.findViewById<EditText>(R.id.noteEditText)
        val btnHappy = view.findViewById<Button>(R.id.btnHappy)
        val btnSad = view.findViewById<Button>(R.id.btnSad)
        val btnAngry = view.findViewById<Button>(R.id.btnAngry)
        val btnLove = view.findViewById<Button>(R.id.btnLove)
        val moodRecycler = view.findViewById<RecyclerView>(R.id.moodRecycler)

        // Load moods safely
        moodList = try {
            PrefHelper.loadMoods(requireContext())
        } catch (e: Exception) {
            mutableListOf()
        }

        // Setup RecyclerView with delete listener
        adapter = MoodAdapter(moodList) { position ->
            // Remove mood at clicked position
            moodList.removeAt(position)
            PrefHelper.saveMoods(requireContext(), moodList)
            adapter.notifyDataSetChanged()
        }
        moodRecycler.layoutManager = LinearLayoutManager(requireContext())
        moodRecycler.adapter = adapter

        // Emoji buttons click listeners
        btnHappy.setOnClickListener { addMood("😊", noteEditText) }
        btnSad.setOnClickListener { addMood("😢", noteEditText) }
        btnAngry.setOnClickListener { addMood("😡", noteEditText) }
        btnLove.setOnClickListener { addMood("😍", noteEditText) }
    }

    private fun addMood(emoji: String, noteEditText: EditText) {
        val note = noteEditText.text.toString()
        val dateTime = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
        val mood = Mood(emoji, note, dateTime)

        moodList.add(0, mood) // newest on top
        PrefHelper.saveMoods(requireContext(), moodList)
        adapter.notifyDataSetChanged()
        noteEditText.text.clear()
    }
}
