package com.example.wellify

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

class SettingFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_setting2, container, false)

        val editTextMinutes = view.findViewById<EditText>(R.id.editTextMinutes)
        val btnSetReminder = view.findViewById<Button>(R.id.btnSetReminder)

        btnSetReminder.setOnClickListener {
            val inputText = editTextMinutes.text.toString()

            if (inputText.isNotEmpty()) {
                val delayInMinutes = inputText.toLong()

                // Schedule WorkManager
                val workRequest = OneTimeWorkRequestBuilder<HydrationWorker>()
                    .setInitialDelay(delayInMinutes, TimeUnit.MINUTES)
                    .build()

                WorkManager.getInstance(requireContext()).enqueue(workRequest)

                Toast.makeText(
                    requireContext(),
                    "Hydration reminder set for $delayInMinutes minutes!",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(requireContext(), "Please enter a time in minutes", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }
}