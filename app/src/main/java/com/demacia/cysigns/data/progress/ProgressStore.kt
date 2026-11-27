package com.demacia.cysigns.data.progress

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.demacia.cysigns.data.Signs
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Keeps per-sign answer history on the device, in SharedPreferences.
 * Each sign is stored under its enum name, so reordering [Signs] does not mix up progress.
 */
@Singleton
class ProgressStore @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val prefs: SharedPreferences by lazy {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    private val loadMutex = Mutex()
    private var loaded = false

    private val _progress = MutableStateFlow<Map<Signs, SignProgress>>(emptyMap())

    /** Progress of every sign that has at least one answer. Call [load] first. */
    val progress: StateFlow<Map<Signs, SignProgress>> = _progress.asStateFlow()

    /** Reads saved progress from disk once and returns it. */
    suspend fun load(): Map<Signs, SignProgress> = loadMutex.withLock {
        if (!loaded) {
            val fromDisk = withContext(Dispatchers.IO) { readAll() }
            _progress.value = fromDisk
            loaded = true
        }
        _progress.value
    }

    suspend fun record(sign: Signs, isCorrect: Boolean) {
        load()
        var updated: SignProgress? = null
        _progress.update { current ->
            val next = (current[sign] ?: SignProgress())
                .withAnswer(isCorrect, System.currentTimeMillis())
            updated = next
            current + (sign to next)
        }
        val toSave = updated ?: return
        withContext(Dispatchers.IO) {
            prefs.edit { putString(sign.name, toSave.encode()) }
        }
    }

    suspend fun reset() {
        load()
        _progress.value = emptyMap()
        withContext(Dispatchers.IO) { prefs.edit { clear() } }
    }

    private fun readAll(): Map<Signs, SignProgress> {
        val byName = Signs.entries.associateBy { it.name }
        return prefs.all.mapNotNull { (key, value) ->
            val sign = byName[key] ?: return@mapNotNull null
            val progress = (value as? String)?.let(SignProgress::decode) ?: return@mapNotNull null
            sign to progress
        }.toMap()
    }

    private companion object {
        const val PREFS_NAME = "sign_progress"
    }
}
