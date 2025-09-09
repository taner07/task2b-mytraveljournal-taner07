package com.example.mytraveljournal

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.Espresso.pressBack
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.mytraveljournal.ui.LocationAdapter
import com.example.mytraveljournal.ui.MainActivity
import org.junit.Test
import org.junit.runner.RunWith

/**
 * UI test for the “edit then come back” flow.
 * Steps I do:
 * 1) Launch the app (MainActivity).
 * 2) Click the first card in the RecyclerView.
 * 3) Change the name in the detail form.
 * 4) Press Back (this saves and closes).
 * 5) Check the first card now shows the edited name.
 */
@RunWith(AndroidJUnit4::class)
class EditFlowTest {

    @Test
    fun clickingItem_editsName_andNameShowsInList() {
        // Start the main screen
        ActivityScenario.launch(MainActivity::class.java)

        // 1) Click the first row in the grid
        onView(withId(R.id.recycler))
            .perform(
                RecyclerViewActions.actionOnItemAtPosition<LocationAdapter.VH>(
                    0, click()
                )
            )

        // 2) Type a new name in the detail form
        val newName = "My Edited Place"
        onView(withId(R.id.nameInput))
            .perform(clearText(), typeText(newName), closeSoftKeyboard())

        // 3) Press Back (DetailActivity saves on back)
        pressBack()

        // 4) Check the first row shows the new name somewhere inside the item
        onView(withId(R.id.recycler))
            .check(
                matches(
                    hasDescendant(withText(newName))
                )
            )
    }
}