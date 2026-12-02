package com.example.cwxx_recycledview

import android.text.format.DateFormat
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class ToDoAdapter(private val tasks: MutableList<ToDo>) :
    RecyclerView.Adapter<ToDoAdapter.ToDoViewHolder>() {

    class ToDoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val content: TextView = view.findViewById(R.id.item_content)
        val date: TextView = view.findViewById(R.id.item_date)
        val checked: CheckBox = view.findViewById(R.id.item_checked)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ToDoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_todo, parent, false)
        return ToDoViewHolder(view)
    }

    override fun onBindViewHolder(holder: ToDoViewHolder, position: Int) {
        val task = tasks[position]
        holder.content.text = task.content
        holder.date.text = DateFormat.getDateFormat(holder.itemView.context).format(task.data)
        holder.checked.setOnCheckedChangeListener(null)
        holder.checked.isChecked = task.isChecked
        setTaskColor(holder, task.isChecked)
        holder.checked.setOnCheckedChangeListener { _, isChecked ->
            val currentPosition = holder.bindingAdapterPosition
            if (currentPosition != RecyclerView.NO_POSITION) {
                tasks[currentPosition] = tasks[currentPosition].copy(isChecked = isChecked)
                setTaskColor(holder, isChecked)
            }
        }
    }

    private fun setTaskColor(holder: ToDoViewHolder, isChecked: Boolean) {
        val colorRes = if (isChecked) R.color.task_done else R.color.task_pending
        val color = ContextCompat.getColor(holder.itemView.context, colorRes)
        holder.content.setTextColor(color)
        holder.date.setTextColor(color)
    }

    override fun getItemCount(): Int = tasks.size
}
