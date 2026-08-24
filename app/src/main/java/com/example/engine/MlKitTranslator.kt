package com.example.engine

import com.google.android.gms.tasks.Task
import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.common.model.RemoteModelManager
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.TranslateRemoteModel
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.Translator
import com.google.mlkit.nl.translate.TranslatorOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import java.util.concurrent.ConcurrentHashMap
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class MlKitTranslator {

    private val translators = ConcurrentHashMap<String, Translator>()
    private val modelManager = RemoteModelManager.getInstance()

    fun detectLanguage(text: String): String {
        for (char in text) {
            when (char) {
                in '\u3040'..'\u30ff' -> return "ja" // Hiragana / Katakana
                in '\uac00'..'\ud7af' -> return "ko" // Korean Hangul
                in '\u0400'..'\u04ff' -> return "ru" // Cyrillic
                in '\u4e00'..'\u9faf' -> return "zh" // Chinese CJK
            }
        }
        return "en"
    }

    private fun normalizeLanguageCode(code: String, textSample: String = ""): String {
        val lower = code.lowercase().trim()
        if (lower == "auto" || lower.isEmpty()) {
            val detected = detectLanguage(textSample)
            return normalizeLanguageCode(detected)
        }

        return when (lower) {
            "en", "eng" -> TranslateLanguage.ENGLISH
            "ru", "rus" -> TranslateLanguage.RUSSIAN
            "ja", "jpn", "jp" -> TranslateLanguage.JAPANESE
            "ko", "kor", "kr" -> TranslateLanguage.KOREAN
            "zh", "zho", "chi", "cn" -> TranslateLanguage.CHINESE
            "de", "deu", "ger" -> TranslateLanguage.GERMAN
            "fr", "fra", "fre" -> TranslateLanguage.FRENCH
            "es", "spa" -> TranslateLanguage.SPANISH
            "it", "ita" -> TranslateLanguage.ITALIAN
            "pt", "por" -> TranslateLanguage.PORTUGUESE
            "tr", "tur" -> TranslateLanguage.TURKISH
            "vi", "vie" -> TranslateLanguage.VIETNAMESE
            "id", "ind" -> TranslateLanguage.INDONESIAN
            "th", "tha" -> TranslateLanguage.THAI
            "ar", "ara" -> TranslateLanguage.ARABIC
            "pl", "pol" -> TranslateLanguage.POLISH
            "uk", "ukr" -> TranslateLanguage.UKRAINIAN
            else -> TranslateLanguage.fromLanguageTag(lower) ?: TranslateLanguage.ENGLISH
        }
    }

    private fun getTranslator(sourceLang: String, targetLang: String, textSample: String = ""): Translator {
        val src = normalizeLanguageCode(sourceLang, textSample)
        val tgt = normalizeLanguageCode(targetLang)
        val key = "$src-$tgt"

        return translators.getOrPut(key) {
            val options = TranslatorOptions.Builder()
                .setSourceLanguage(src)
                .setTargetLanguage(tgt)
                .build()
            Translation.getClient(options)
        }
    }

    /**
     * Translates text from sourceLang to targetLang.
     * Automatically downloads the model if not present, with safe timeouts and fallback.
     */
    suspend fun translate(
        text: String,
        sourceLang: String = "en",
        targetLang: String = "ru"
    ): String = withContext(Dispatchers.IO) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return@withContext ""

        // If source and target are the same, return original
        val srcNorm = normalizeLanguageCode(sourceLang, trimmed)
        val tgtNorm = normalizeLanguageCode(targetLang)
        if (srcNorm == tgtNorm) {
            return@withContext trimmed
        }

        val translator = getTranslator(sourceLang, targetLang, trimmed)

        // Ensure models are available (download if needed, with safe timeout)
        val conditions = DownloadConditions.Builder().build()
        try {
            withTimeoutOrNull(10000L) {
                awaitTask(translator.downloadModelIfNeeded(conditions))
            }
        } catch (e: Exception) {
            // If download fails or is restricted, proceed to try translation or fallback
        }

        // Perform translation with timeout
        val translated = withTimeoutOrNull(8000L) {
            awaitTask(translator.translate(trimmed))
        } ?: throw IllegalStateException("Translation timed out or model unavailable")

        translated
    }

    /**
     * Downloads model for a specific language.
     */
    suspend fun downloadModel(language: String): Boolean = withContext(Dispatchers.IO) {
        val langCode = normalizeLanguageCode(language)
        val model = TranslateRemoteModel.Builder(langCode).build()
        val conditions = DownloadConditions.Builder().build()
        try {
            withTimeoutOrNull(15000L) {
                awaitTask(modelManager.download(model, conditions))
            } != null
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Deletes a downloaded model for a specific language.
     */
    suspend fun deleteModel(language: String): Boolean = withContext(Dispatchers.IO) {
        val langCode = normalizeLanguageCode(language)
        val model = TranslateRemoteModel.Builder(langCode).build()
        try {
            awaitTask(modelManager.deleteDownloadedModel(model))
            true
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Checks if language model is currently downloaded.
     */
    suspend fun isModelDownloaded(language: String): Boolean = withContext(Dispatchers.IO) {
        val langCode = normalizeLanguageCode(language)
        val model = TranslateRemoteModel.Builder(langCode).build()
        try {
            val downloadedModels = awaitTask(modelManager.getDownloadedModels(TranslateRemoteModel::class.java))
            downloadedModels.any { it.language == model.language }
        } catch (e: Exception) {
            false
        }
    }

    fun close() {
        translators.values.forEach { 
            try {
                it.close()
            } catch (e: Exception) {
                // Ignore close errors
            }
        }
        translators.clear()
    }

    private suspend fun <T> awaitTask(task: Task<T>): T = suspendCancellableCoroutine { cont ->
        task.addOnSuccessListener { result ->
            if (cont.isActive) {
                cont.resume(result)
            }
        }.addOnFailureListener { exception ->
            if (cont.isActive) {
                cont.resumeWithException(exception)
            }
        }.addOnCanceledListener {
            if (cont.isActive) {
                cont.cancel()
            }
        }
    }
}
