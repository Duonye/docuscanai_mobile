package com.example.docuscanai.repository

import com.example.docuscanai.data.Document
import com.example.docuscanai.data.dao.DocumentDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DocumentRepository @Inject constructor(
    private val documentDao: DocumentDao
) {

    fun getAllDocuments(): Flow<List<Document>> = documentDao.getAllDocuments()

    suspend fun getDocumentById(id: Long): Document? = documentDao.getDocumentById(id)

    suspend fun insertDocument(document: Document): Long = documentDao.insertDocument(document)

    suspend fun updateDocument(document: Document): Int = documentDao.updateDocument(document)

    suspend fun deleteDocument(document: Document): Int = documentDao.deleteDocument(document)

    suspend fun deleteDocumentById(id: Long): Int = documentDao.deleteDocumentById(id)
}