package com.example.mytraveljournal.ui

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import com.example.mytraveljournal.R
import com.example.mytraveljournal.databinding.ActivityDetailBinding
import com.example.mytraveljournal.model.LocationSpot
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.Calendar

/**
 * Second screen: acts like a form.
 * I pre-fill the inputs so editing is easier.
 * Pressing Back saves the form and returns to MainActivity.
 */
class DetailActivity : AppCompatActivity() {

    companion object {
        // Keys used to pass data between screens
        const val EXTRA_SPOT = "extra_spot"
        const val EXTRA_POSITION = "extra_position"
        const val RESULT_UPDATED = 2001
    }

    // ViewBinding for this layout
    private lateinit var binding: ActivityDetailBinding

    // Data being edited on this screen
    private var spot: LocationSpot? = null
    private var position: Int = -1

    // I parse date strings like 2025-09-01
    private val dateFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up a toolbar with a back arrow
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        // Toolbar back should work the same as system back
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Get the object + position sent from MainActivity
        spot = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra(EXTRA_SPOT, LocationSpot::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_SPOT)
        }
        position = intent.getIntExtra(EXTRA_POSITION, -1)

        // If something is wrong, just close this screen
        if (spot == null || position == -1) {
            finish()
            return
        }

        // Pre-fill the form with the current values
        val s = spot!!
        supportActionBar?.title = s.name
        binding.heroImage.setImageResource(s.imageResId)
        binding.nameInput.setText(s.name)
        binding.placeInput.setText(s.place)
        binding.dateInput.setText(s.lastVisited)
        binding.ratingBar.rating = s.rating
        binding.visitedCheckbox.isChecked = s.visitedBefore

        // Open a date picker when tapping the date field
        binding.dateInput.setOnClickListener { openDatePicker(s.lastVisited) }

        // One place to handle any "Back" (system gesture or toolbar)
        onBackPressedDispatcher.addCallback(this) {
            // Try to save; only finish if validation passes
            if (saveAndReturn()) {
                finish()
            }
            // If validation fails, we stay here and show errors
        }
    }

    // Shows a date picker and writes the chosen date into the edit text
    private fun openDatePicker(current: String) {
        val cal = Calendar.getInstance()
        try {
            val parsed = LocalDate.parse(current, dateFmt)
            cal.set(parsed.year, parsed.monthValue - 1, parsed.dayOfMonth)
        } catch (_: Exception) {
            // if parsing fails, I just use today's date
        }

        DatePickerDialog(
            this,
            { _, y, m, d ->
                val picked = LocalDate.of(y, m + 1, d)
                binding.dateInput.setText(picked.format(dateFmt))
            },
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH),
            cal.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    /**
     * Reads values from the form and does simple checks.
     * If valid, I send the updated LocationSpot back using setResult().
     * Returning true means it is safe to close this screen.
     */
    private fun saveAndReturn(): Boolean {
        val name = binding.nameInput.text?.toString()?.trim().orEmpty()
        val place = binding.placeInput.text?.toString()?.trim().orEmpty()
        val dateStr = binding.dateInput.text?.toString()?.trim().orEmpty()
        val rating = binding.ratingBar.rating
        val visited = binding.visitedCheckbox.isChecked

        // Clear old error messages
        binding.nameLayout.error = null
        binding.dateLayout.error = null

        // Simple validation rules required by the brief
        var ok = true
        if (name.length < 3) {
            binding.nameLayout.error = getString(R.string.error_name_short)
            ok = false
        }
        try {
            LocalDate.parse(dateStr, dateFmt)
        } catch (_: DateTimeParseException) {
            binding.dateLayout.error = getString(R.string.error_date_invalid)
            ok = false
        }

        if (!ok) return false

        // Build the updated copy with the new values from the form
        val updated = spot!!.copy(
            name = name,
            place = place,
            lastVisited = dateStr,
            rating = rating,
            visitedBefore = visited
        )

        // Return the data to MainActivity (it updates the list + shows Snackbar)
        val data = Intent().apply {
            putExtra(EXTRA_SPOT, updated)
            putExtra(EXTRA_POSITION, position)
        }
        setResult(RESULT_UPDATED, data)
        return true
    }
}