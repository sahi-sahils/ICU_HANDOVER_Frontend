package com.example.myapplication.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.network.Record
import com.squareup.picasso.Picasso

class RecordAdapter(
    private var records: List<Record>,
    private val onItemClick: (Record) -> Unit
) : RecyclerView.Adapter<RecordAdapter.RecordViewHolder>() {

    class RecordViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivRecord: ImageView = view.findViewById(R.id.ivRecord)
        val tvDate: TextView = view.findViewById(R.id.tvDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecordViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_record, parent, false)
        return RecordViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecordViewHolder, position: Int) {
        val record = records[position]
        holder.tvDate.text = "Added: ${record.createdAt}"
        
        // Construct full URL.
        // Use centralized BASE_URL from RetrofitClient
        val fullUrl = "${com.example.myapplication.network.RetrofitClient.BASE_URL}backend/${record.filePath}"

        Picasso.get()
            .load(fullUrl)
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_background)
            .into(holder.ivRecord)
    }

    override fun getItemCount() = records.size

    fun updateData(newRecords: List<Record>) {
        records = newRecords
        notifyDataSetChanged()
    }
}
