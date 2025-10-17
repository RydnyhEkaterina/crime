package com.example.criminalintent

import android.os.Bundle
import android.support.design.widget.FloatingActionButton
import android.support.design.widget.Snackbar
import android.support.v4.app.Fragment
import android.text.Editable
import android.text.TextWatcher
import android.text.format.DateFormat
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import java.util.*

class CrimeFragment : Fragment() {

    private lateinit var crime: Crime
    private lateinit var titleField: EditText
    private lateinit var dateTextView: TextView
    private lateinit var solvedCheckBox: CheckBox
    private lateinit var saveFab: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        crime = Crime()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.activity_crime_fragment, container, false)

        titleField = view.findViewById(R.id.crime_title)
        dateTextView = view.findViewById(R.id.crime_date)
        solvedCheckBox = view.findViewById(R.id.crime_solved)
        saveFab = view.findViewById(R.id.save_fab)

        // Локализованный формат даты
        updateDateText()

        return view
    }

    override fun onStart() {
        super.onStart()

        val titleWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                crime.title = s.toString()
            }
            override fun afterTextChanged(s: Editable?) {}
        }
        titleField.addTextChangedListener(titleWatcher)

        solvedCheckBox.setOnCheckedChangeListener { _, isChecked ->
            crime.isSolved = isChecked
            showSnackbar(
                if (isChecked) getString(R.string.crime_solved_message)
                else getString(R.string.crime_unsolved_message)
            )
        }

        saveFab.setOnClickListener {
            showSnackbar(getString(R.string.crime_saved_message))
        }
    }

    private fun updateDateText() {
        val formattedDate = formatDateAlternative(crime.date)
        dateTextView.text = formattedDate
    }

    private fun formatDateAlternative(date: Date): String {
        return DateFormat.format("EEEE, MMMM d, yyyy HH:mm", date).toString()
    }

    private fun showSnackbar(message: String) {
        view?.let {
            Snackbar.make(it, message, Snackbar.LENGTH_SHORT)
                .setAction(getString(R.string.ok)) { }
                .show()
        }
    }
}