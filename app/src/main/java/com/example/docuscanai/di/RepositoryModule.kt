package com.example.docuscanai.di

import com.example.docuscanai.data.dao.DocumentDao
import com.example.docuscanai.repository.DocumentRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideDocumentRepository(documentDao: DocumentDao): DocumentRepository {
        return DocumentRepository(documentDao)
    }
}