package com.example.docuscanai

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.docuscanai.data.Document
import com.example.docuscanai.data.DocumentAdapter
import com.example.docuscanai.databinding.ActivityDocumentListBinding
import com.example.docuscanai.viewmodels.DocumentViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DocumentListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDocumentListBinding
    private val documentViewModel: DocumentViewModel by viewModels()
    private lateinit var documentAdapter: DocumentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDocumentListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        setupObservers()
        setupUI()
    }

    private fun setupRecyclerView() {
        documentAdapter = DocumentAdapter(
            onItemClick = { document ->
                // Open document detail view
                val intent = Intent(this@DocumentListActivity, DocumentDetailActivity::class.java)
                intent.putExtra(DocumentDetailActivity.EXTRA_DOCUMENT_ID, document.id)
                startActivity(intent)
            },
            onItemDelete = { document ->
                documentViewModel.deleteDocument(document)
                showToast("Deleted: ${document.title}")
            }
        )

        binding.recyclerViewDocuments.apply {
            layoutManager = LinearLayoutManager(this@DocumentListActivity)
            adapter = documentAdapter
            setHasFixedSize(true)
        }
    }

    private fun setupObservers() {
        lifecycleScope.launch {
            documentViewModel.allDocuments.collectLatest { documents ->
                documentAdapter.submitList(documents)
                updateEmptyState(documents.isEmpty())
                updateStatistics(documents)
            }
        }
    }

    private fun updateStatistics(documents: List<Document>) {
        val total = documents.size
        val withSummaries = documents.count { !it.summarizedText.isNullOrEmpty() }
        val withProofreading = documents.count { !it.proofreadText.isNullOrEmpty() }

        binding.tvTotalDocuments?.text = getString(R.string.total_documents, total)
        binding.tvWithSummaries?.text = getString(R.string.summarized_documents, withSummaries)
        binding.tvWithProofreading?.text = getString(R.string.proofread_documents, withProofreading)
    }

    private fun updateEmptyState(isEmpty: Boolean) {
        if (isEmpty) {
            binding.recyclerViewDocuments.visibility = View.GONE
            binding.emptyStateView.visibility = View.VISIBLE
        } else {
            binding.recyclerViewDocuments.visibility = View.VISIBLE
            binding.emptyStateView.visibility = View.GONE
        }
    }

    private fun setupUI() {
        // Fix 1: Use setNavigationOnClickListener with correct syntax
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        // Fix 2: Inflate menu and set listener correctly
        binding.toolbar.inflateMenu(R.menu.menu_document_list)

        // Fix 3: Set menu item click listener
        binding.toolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_sort -> {
                    showSortDialog()
                    true
                }
                else -> false
            }
        }

        binding.fabAddDocument.setOnClickListener {
            val intent = Intent(this, CameraActivity::class.java)
            startActivity(intent)
        }

        binding.btnBack?.setOnClickListener {
            finish()
        }
    }

    private fun showSortDialog() {
        val sortOptions = arrayOf(
            getString(R.string.sort_newest),
            getString(R.string.sort_oldest),
            getString(R.string.sort_title_az),
            getString(R.string.sort_title_za)
        )

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle(getString(R.string.sort_documents))
            .setItems(sortOptions) { _, which ->
                when (which) {
                    0 -> showToast(getString(R.string.sorted_newest))
                    1 -> showToast(getString(R.string.sorted_oldest))
                    2 -> showToast(getString(R.string.sorted_title_az))
                    3 -> showToast(getString(R.string.sorted_title_za))
                }
            }
            .setNegativeButton(getString(R.string.cancel), null)
            .show()
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    // Add these click handlers
    fun onEmptyStateScanClick(view: View) {
        val intent = Intent(this, CameraActivity::class.java)
        startActivity(intent)
    }

    fun onAddTestDocumentClick(view: View) {
        // This will be implemented when needed
        showToast(getString(R.string.test_document_feature))
    }
}