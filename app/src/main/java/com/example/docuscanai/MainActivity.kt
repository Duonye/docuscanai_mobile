package com.example.docuscanai

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.docuscanai.databinding.ActivityMainBinding
import com.example.docuscanai.data.Document
import com.example.docuscanai.viewmodels.DocumentViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.*
import androidx.lifecycle.lifecycleScope

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val documentViewModel: DocumentViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupUI()
    }

    private fun setupUI() {
        // Set up click listeners
        binding.btnScanDocument.setOnClickListener {
            val intent = Intent(this, CameraActivity::class.java)
            startActivity(intent)
        }

        binding.btnViewDocuments.setOnClickListener {
            val intent = Intent(this, DocumentListActivity::class.java)
            startActivity(intent)
        }

        binding.btnAbout.setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
        }

        // Test button for database functionality
        binding.btnTestData.setOnClickListener {
            addTestDocument()
        }

        // Display group members using string resource
        binding.tvGroupMembers.text = getString(R.string.group_members_text)
    }

    private fun addTestDocument() {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val testDocument = Document(
                    title = "Test Document ${SimpleDateFormat("HH:mm:ss", Locale.US).format(Date())}",
                    originalText = "This is a test document created at ${Date()}\n\n" +
                            "This document contains sample text to test the Room database functionality.\n" +
                            "It should appear in the DocumentListActivity when you click 'View Saved Documents'.",
                    summarizedText = "Test document created for database testing.",
                    proofreadText = "This document was automatically generated for testing purposes."
                )

                documentViewModel.insertDocumentAsync(testDocument)

                withContext(Dispatchers.Main) {
                    showToast("Test document added successfully!")
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    showToast("Error: ${e.message}")
                }
            }
        }
    }

    private fun showToast(message: String) {
        android.widget.Toast.makeText(this, message, android.widget.Toast.LENGTH_SHORT).show()
    }
}