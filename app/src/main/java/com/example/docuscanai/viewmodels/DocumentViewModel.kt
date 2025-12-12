package com.example.docuscanai.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.docuscanai.data.Document
import com.example.docuscanai.repository.DocumentRepository
import com.example.docuscanai.services.GeminiAIService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DocumentViewModel @Inject constructor(
    private val repository: DocumentRepository,
    private val geminiAIService: GeminiAIService // Add this
) : ViewModel() {

    val allDocuments = repository.getAllDocuments()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    suspend fun insertDocument(document: Document): Long {
        return repository.insertDocument(document)
    }

    fun insertDocumentAsync(document: Document) {
        viewModelScope.launch {
            repository.insertDocument(document)
        }
    }

    fun updateDocument(document: Document) {
        viewModelScope.launch {
            repository.updateDocument(document)
        }
    }

    fun deleteDocument(document: Document) {
        viewModelScope.launch {
            repository.deleteDocument(document)
        }
    }

    suspend fun getDocumentById(id: Long): Document? {
        return repository.getDocumentById(id)
    }

    // NEW: AI Functions
    suspend fun summarizeDocument(documentId: Long): String {
        val document = getDocumentById(documentId)
        return document?.let { doc ->
            val result = geminiAIService.summarizeText(doc.originalText)
            if (result.isSuccess) {
                // Update document with summary
                val updatedDoc = doc.copy(summarizedText = result.getOrNull())
                updateDocument(updatedDoc)
                result.getOrNull() ?: "Summary failed"
            } else {
                "Error: ${result.exceptionOrNull()?.message}"
            }
        } ?: "Document not found"
    }

    suspend fun proofreadDocument(documentId: Long): String {
        val document = getDocumentById(documentId)
        return document?.let { doc ->
            val result = geminiAIService.proofreadText(doc.originalText)
            if (result.isSuccess) {
                // Update document with proofread text
                val updatedDoc = doc.copy(proofreadText = result.getOrNull())
                updateDocument(updatedDoc)
                result.getOrNull() ?: doc.originalText
            } else {
                "Error: ${result.exceptionOrNull()?.message}"
            }
        } ?: "Document not found"
    }
}