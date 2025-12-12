// File: DocumentDetailActivity.kt
package com.example.docuscanai

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.viewpager2.widget.ViewPager2
import com.example.docuscanai.adapters.DocumentViewPagerAdapter
import com.example.docuscanai.databinding.ActivityDocumentDetailBinding
import com.example.docuscanai.data.Document
import com.example.docuscanai.viewmodels.DocumentViewModel
import com.google.android.material.tabs.TabLayoutMediator
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DocumentDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDocumentDetailBinding
    private val documentViewModel: DocumentViewModel by viewModels()

    private lateinit var currentDocument: Document
    private lateinit var viewPagerAdapter: DocumentViewPagerAdapter

    companion object {
        const val EXTRA_DOCUMENT_ID = "extra_document_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDocumentDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val documentId = intent.getLongExtra(EXTRA_DOCUMENT_ID, -1L)
        if (documentId == -1L) {
            Toast.makeText(this, "Document not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        setupUI()
        loadDocument(documentId)
    }

    private fun setupUI() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.btnSummarize.setOnClickListener {
            summarizeDocument()
        }

        binding.btnProofread.setOnClickListener {
            proofreadDocument()
        }

        // Setup ViewPager
        viewPagerAdapter = DocumentViewPagerAdapter(this)
        binding.viewPager.adapter = viewPagerAdapter
        binding.viewPager.orientation = ViewPager2.ORIENTATION_HORIZONTAL

        // Connect TabLayout with ViewPager
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Original"
                1 -> "Summary"
                2 -> "Proofread"
                else -> "Tab $position"
            }
        }.attach()
    }

    private fun loadDocument(documentId: Long) {
        lifecycleScope.launch {
            try {
                binding.progressBar.visibility = View.VISIBLE

                val document = documentViewModel.getDocumentById(documentId)
                if (document != null) {
                    currentDocument = document
                    updateUI(document)
                } else {
                    Toast.makeText(this@DocumentDetailActivity, "Document not found", Toast.LENGTH_SHORT).show()
                    finish()
                }
            } catch (e: Exception) {
                Toast.makeText(this@DocumentDetailActivity, "Error loading document: ${e.message}", Toast.LENGTH_SHORT).show()
                finish()
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun updateUI(document: Document) {
        binding.tvTitle.text = document.title

        val dateFormat = java.text.SimpleDateFormat("MMM dd, yyyy HH:mm", java.util.Locale.getDefault())
        binding.tvCreatedAt.text = "Created: ${dateFormat.format(java.util.Date(document.createdAt))}"

        // Update ViewPager adapter with document data
        viewPagerAdapter.setDocument(document)

        // Update button states
        updateButtonStates(document)
    }

    private fun updateButtonStates(document: Document) {
        // Show/hide buttons based on whether AI processing was done
        if (document.summarizedText.isNullOrEmpty()) {
            binding.btnSummarize.isEnabled = true
            binding.btnSummarize.text = "Generate Summary"
        } else {
            binding.btnSummarize.isEnabled = true
            binding.btnSummarize.text = "Regenerate Summary"
        }

        if (document.proofreadText.isNullOrEmpty()) {
            binding.btnProofread.isEnabled = true
            binding.btnProofread.text = "Proofread"
        } else {
            binding.btnProofread.isEnabled = true
            binding.btnProofread.text = "Reproofread"
        }
    }

    private fun summarizeDocument() {
        lifecycleScope.launch {
            try {
                binding.progressBar.visibility = View.VISIBLE
                binding.btnSummarize.isEnabled = false

                val result = documentViewModel.summarizeDocument(currentDocument.id)

                if (result.startsWith("Error:")) {
                    Toast.makeText(this@DocumentDetailActivity, result, Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this@DocumentDetailActivity, "Summary generated successfully!", Toast.LENGTH_SHORT).show()

                    // Reload document to get updated data
                    val updatedDocument = documentViewModel.getDocumentById(currentDocument.id)
                    if (updatedDocument != null) {
                        currentDocument = updatedDocument
                        viewPagerAdapter.setDocument(updatedDocument)
                        updateButtonStates(updatedDocument)

                        // Switch to summary tab
                        binding.viewPager.currentItem = 1
                    }
                }
            } catch (e: Exception) {
                Toast.makeText(this@DocumentDetailActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            } finally {
                binding.progressBar.visibility = View.GONE
                binding.btnSummarize.isEnabled = true
            }
        }
    }

    private fun proofreadDocument() {
        lifecycleScope.launch {
            try {
                binding.progressBar.visibility = View.VISIBLE
                binding.btnProofread.isEnabled = false

                val result = documentViewModel.proofreadDocument(currentDocument.id)

                if (result.startsWith("Error:")) {
                    Toast.makeText(this@DocumentDetailActivity, result, Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this@DocumentDetailActivity, "Text proofread successfully!", Toast.LENGTH_SHORT).show()

                    // Reload document to get updated data
                    val updatedDocument = documentViewModel.getDocumentById(currentDocument.id)
                    if (updatedDocument != null) {
                        currentDocument = updatedDocument
                        viewPagerAdapter.setDocument(updatedDocument)
                        updateButtonStates(updatedDocument)

                        // Switch to proofread tab
                        binding.viewPager.currentItem = 2
                    }
                }
            } catch (e: Exception) {
                Toast.makeText(this@DocumentDetailActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            } finally {
                binding.progressBar.visibility = View.GONE
                binding.btnProofread.isEnabled = true
            }
        }
    }
}