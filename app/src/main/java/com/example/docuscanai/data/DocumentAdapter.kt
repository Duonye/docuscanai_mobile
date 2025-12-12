package com.example.docuscanai.data

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.docuscanai.databinding.ItemDocumentBinding
import java.text.SimpleDateFormat
import java.util.*

class DocumentAdapter(
    private val onItemClick: (Document) -> Unit,
    private val onItemDelete: (Document) -> Unit
) : ListAdapter<Document, DocumentAdapter.DocumentViewHolder>(DocumentDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DocumentViewHolder {
        val binding = ItemDocumentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return DocumentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DocumentViewHolder, position: Int) {
        val document = getItem(position)
        holder.bind(document)
    }

    inner class DocumentViewHolder(
        private val binding: ItemDocumentBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = adapterPosition  // FIXED: bindingAdapterPosition → absoluteAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(position))
                }
            }

            binding.btnDelete.setOnClickListener {
                val position = adapterPosition  // FIXED: bindingAdapterPosition → absoluteAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemDelete(getItem(position))
                }
            }
        }

        fun bind(document: Document) {
            binding.tvTitle.text = document.title
            binding.tvPreview.text = document.originalText.take(100) + "..."

            // Format dates
            val dateFormat = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
            binding.tvCreatedAt.text = "Created: ${dateFormat.format(Date(document.createdAt))}"
            binding.tvUpdatedAt.text = "Updated: ${dateFormat.format(Date(document.updatedAt))}"

            // Show/hide summarized and proofread text
            if (document.summarizedText.isNullOrEmpty()) {
                binding.tvSummarized.visibility = View.GONE
            } else {
                binding.tvSummarized.visibility = View.VISIBLE
                binding.tvSummarized.text = "Summary: ${document.summarizedText.take(50)}..."
            }

            if (document.proofreadText.isNullOrEmpty()) {
                binding.tvProofread.visibility = View.GONE
            } else {
                binding.tvProofread.visibility = View.VISIBLE
                binding.tvProofread.text = "Proofread: ${document.proofreadText.take(50)}..."
            }
        }
    }

    class DocumentDiffCallback : DiffUtil.ItemCallback<Document>() {
        override fun areItemsTheSame(oldItem: Document, newItem: Document): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Document, newItem: Document): Boolean {
            return oldItem == newItem
        }
    }
}