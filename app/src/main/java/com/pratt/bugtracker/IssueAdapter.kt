package com.pratt.bugtracker

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.pratt.bugtracker.data.IssueEntity

class IssueAdapter(
    private val onClick: (IssueEntity) -> Unit
) : RecyclerView.Adapter<IssueAdapter.VH>() {

    private var items: List<IssueEntity> = emptyList()

    fun submit(list: List<IssueEntity>) {
        items = list
        notifyDataSetChanged()
    }

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.txtTitle)
        val meta: TextView = view.findViewById(R.id.txtMeta)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_issue, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val issue = items[position]
        holder.title.text = issue.title
        holder.meta.text = "${issue.priority} • ${issue.status} • ${issue.syncState}"

        // When a user taps a ticket, we pass it to the onClick function
        holder.itemView.setOnClickListener { onClick(issue) }
    }

    override fun getItemCount() = items.size
}