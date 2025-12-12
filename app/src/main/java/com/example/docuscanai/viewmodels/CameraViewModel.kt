package com.example.docuscanai.viewmodels

import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.TextRecognizer
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import javax.inject.Inject

@HiltViewModel
@kotlinx.coroutines.ExperimentalCoroutinesApi
class CameraViewModel @Inject constructor() : ViewModel() {

    private val textRecognizer: TextRecognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

    suspend fun processImageForText(bitmap: Bitmap): String {
        return withContext(Dispatchers.IO) {
            try {
                val image = InputImage.fromBitmap(bitmap, 0)

                suspendCancellableCoroutine<String> { continuation ->
                    textRecognizer.process(image)
                        .addOnSuccessListener { visionText ->
                            val extractedText = StringBuilder()
                            for (block in visionText.textBlocks) {
                                for (line in block.lines) {
                                    extractedText.append(line.text).append("\n")
                                }
                                extractedText.append("\n")
                            }
                            continuation.resume(extractedText.toString().trim())
                        }
                        .addOnFailureListener { exception ->
                            continuation.resumeWithException(exception)
                        }
                }
            } catch (e: Exception) {
                "Error processing image: ${e.message ?: "Unknown error"}"
            }
        }
    }

    fun compressBitmap(bitmap: Bitmap): ByteArray {
        val stream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 70, stream)
        return stream.toByteArray()
    }
}