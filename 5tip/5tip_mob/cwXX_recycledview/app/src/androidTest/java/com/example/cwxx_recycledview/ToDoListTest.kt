package com.example.cwxx_recycledview

import android.widget.CheckBox
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import java.util.Date
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ToDoListTest {
    @Test
    fun exampleTasksAndColorsSurviveRecreation() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            onView(withText("Zrobić zakupy")).check(matches(isDisplayed()))
            scenario.onActivity { activity ->
                val list = activity.findViewById<RecyclerView>(R.id.task_list)
                assertEquals(5, list.adapter?.itemCount)
                val row = list.findViewHolderForAdapterPosition(0)!!.itemView
                val content = row.findViewById<TextView>(R.id.item_content)
                val date = row.findViewById<TextView>(R.id.item_date)
                val checkbox = row.findViewById<CheckBox>(R.id.item_checked)
                val pendingColor = ContextCompat.getColor(activity, R.color.task_pending)
                val doneColor = ContextCompat.getColor(activity, R.color.task_done)
                assertFalse(checkbox.isChecked)
                assertEquals(pendingColor, content.currentTextColor)
                assertEquals(pendingColor, date.currentTextColor)
                checkbox.performClick()
                assertTrue(checkbox.isChecked)
                assertEquals(doneColor, content.currentTextColor)
                assertEquals(doneColor, date.currentTextColor)
            }

            scenario.recreate()
            onView(withText("Zrobić zakupy")).check(matches(isDisplayed()))
            scenario.onActivity { activity ->
                val list = activity.findViewById<RecyclerView>(R.id.task_list)
                assertEquals(5, list.adapter?.itemCount)
                val row = list.findViewHolderForAdapterPosition(0)!!.itemView
                val content = row.findViewById<TextView>(R.id.item_content)
                val checkbox = row.findViewById<CheckBox>(R.id.item_checked)
                assertTrue(checkbox.isChecked)
                assertEquals(ContextCompat.getColor(activity, R.color.task_done), content.currentTextColor)
                checkbox.performClick()
                assertEquals(ContextCompat.getColor(activity, R.color.task_pending), content.currentTextColor)
            }
        }
    }

    @Test
    fun addingTaskSurvivesRecreation() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            onView(withId(R.id.task_content)).perform(typeText("  Zadanie  "), closeSoftKeyboard())
            onView(withId(R.id.add_task)).perform(click())
            scenario.onActivity { activity ->
                val list = activity.findViewById<RecyclerView>(R.id.task_list)
                assertEquals(6, list.adapter?.itemCount)
                list.scrollToPosition(5)
            }
            onView(withText("Zadanie")).check(matches(isDisplayed()))
            var date = ""
            scenario.onActivity { activity ->
                val list = activity.findViewById<RecyclerView>(R.id.task_list)
                val row = list.findViewHolderForAdapterPosition(5)!!.itemView
                date = row.findViewById<TextView>(R.id.item_date).text.toString()
                assertTrue(date.isNotEmpty())
                row.findViewById<CheckBox>(R.id.item_checked).performClick()
            }

            scenario.recreate()
            scenario.onActivity { activity ->
                val list = activity.findViewById<RecyclerView>(R.id.task_list)
                assertEquals(6, list.adapter?.itemCount)
                list.scrollToPosition(5)
            }
            onView(withText("Zadanie")).check(matches(isDisplayed()))
            scenario.onActivity { activity ->
                val list = activity.findViewById<RecyclerView>(R.id.task_list)
                val row = list.findViewHolderForAdapterPosition(5)!!.itemView
                assertEquals(date, row.findViewById<TextView>(R.id.item_date).text.toString())
                assertTrue(row.findViewById<CheckBox>(R.id.item_checked).isChecked)
            }
        }
    }

    @Test
    fun rebindingCheckboxDoesNotChangeOtherTasks() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            scenario.onActivity { activity ->
                val tasks = mutableListOf(
                    ToDo("Pierwsze", true, Date()),
                    ToDo("Drugie", false, Date())
                )
                val adapter = ToDoAdapter(tasks)
                val list = activity.findViewById<RecyclerView>(R.id.task_list)
                val holder = adapter.onCreateViewHolder(list, 0)

                adapter.onBindViewHolder(holder, 0)
                assertTrue(holder.checked.isChecked)
                assertEquals(ContextCompat.getColor(activity, R.color.task_done), holder.content.currentTextColor)
                adapter.onBindViewHolder(holder, 1)
                assertFalse(holder.checked.isChecked)
                assertEquals(ContextCompat.getColor(activity, R.color.task_pending), holder.content.currentTextColor)
                assertTrue(tasks[0].isChecked)
                assertFalse(tasks[1].isChecked)
            }
        }
    }

    @Test
    fun blankTaskIsNotAdded() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            onView(withId(R.id.task_content)).perform(typeText("   "), closeSoftKeyboard())
            onView(withId(R.id.add_task)).perform(click())
            scenario.onActivity { activity ->
                assertEquals(5, activity.findViewById<RecyclerView>(R.id.task_list).adapter?.itemCount)
            }
        }
    }
}
