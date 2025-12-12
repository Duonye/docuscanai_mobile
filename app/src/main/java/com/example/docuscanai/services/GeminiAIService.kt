package com.example.docuscanai.services

import android.content.Context
import com.example.docuscanai.BuildConfig
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.generationConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton
import dagger.hilt.android.qualifiers.ApplicationContext

@Singleton
class GeminiAIService @Inject constructor(
    @ApplicationContext private val context: Context  // Add @ApplicationContext annotation
) {

    private val generativeModel by lazy {
        GenerativeModel(
            modelName = "gemini-pro",
            apiKey = BuildConfig.GEMINI_API_KEY,
            generationConfig = generationConfig {
                temperature = 0.7f
                topK = 40
                topP = 0.95f
                maxOutputTokens = 1024
            }
        )
    }

    suspend fun summarizeText(text: String, maxLength: Int = 150): Result<String> {
        return withContext(Dispatchers.IO) {
            try {
                val truncatedText = if (text.length > 3000) text.take(3000) + "..." else text

                val prompt = """
                    Summarize this text concisely in under $maxLength characters.
                    Focus on the main points and key information.
                    
                    Text: $truncatedText
                    
                    Provide only the summary, no additional explanations.
                """.trimIndent()

                val response = generativeModel.generateContent(prompt)
                Result.success(response.text ?: "No summary generated")
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun proofreadText(text: String): Result<String> {
        return withContext(Dispatchers.IO) {
            try {
                val truncatedText = if (text.length > 3000) text.take(3000) + "..." else text

                val prompt = """
                    Proofread and improve this text. Fix grammar, spelling, and improve clarity.
                    Return ONLY the corrected text, no explanations or markdown.
                    
                    Text to proofread: $truncatedText
                """.trimIndent()

                val response = generativeModel.generateContent(prompt)
                Result.success(response.text ?: text)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}