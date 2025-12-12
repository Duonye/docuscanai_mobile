// File: DocumentViewPagerAdapter.kt
package com.example.docuscanai.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.docuscanai.data.Document
import com.example.docuscanai.R

class DocumentViewPagerAdapter(
    private val context: Context
) : RecyclerView.Adapter<DocumentViewPagerAdapter.PageViewHolder>() {

    private var document: Document? = null

    fun setDocument(document: Document) {
        this.document = document
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PageViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.fragment_document_detail, parent, false)
        return PageViewHolder(view)
    }

    override fun onBindViewHolder(holder: PageViewHolder, position: Int) {
        val text = when (position) {
            0 -> document?.originalText ?: "No original text"
            1 -> document?.summarizedText ?: "No summary available. Click 'Generate Summary' to create one."
            2 -> document?.proofreadText ?: "No proofread text available. Click 'Proofread' to process."
            else -> ""
        }
        holder.bind(text)
    }

    override fun getItemCount(): Int = 3

    class PageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val textView: TextView = itemView.findViewById(R.id.tvContent)

        fun bind(text: String) {
            textView.text = text
        }
    }
}