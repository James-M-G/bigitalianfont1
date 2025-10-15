package com.example.bigitalianfont1.viewmodel

import android.app.Application
import android.media.MediaPlayer
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.bigitalianfont1.R
import com.example.bigitalianfont1.model.BilingualData
import com.example.bigitalianfont1.model.Pair
import com.google.gson.Gson
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.InputStreamReader

class BilingualViewModel(application: Application) : AndroidViewModel(application) {

    private val _bilingualData = MutableStateFlow<BilingualData?>(null)
    val bilingualData: StateFlow<BilingualData?> = _bilingualData.asStateFlow()

    private var playerIt: MediaPlayer? = null
    private var playerEn: MediaPlayer? = null

    val gapMs = mutableStateOf(250)
    val mode = mutableStateOf("it-en") // "it-en" or "en-it"

    private var playbackJob: Job? = null

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            try {
                getApplication<Application>().assets.open("basic_phrases.json").use { inputStream ->
                    InputStreamReader(inputStream).use { reader ->
                        val data = Gson().fromJson(reader, BilingualData::class.java)
                        _bilingualData.value = data
                        setupMediaPlayers()
                    }
                }
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    private fun setupMediaPlayers() {
        // Assuming audio files are in res/raw.
        // The user will need to add them.
        playerIt = MediaPlayer.create(getApplication(), R.raw.mini_it_master)
        playerEn = MediaPlayer.create(getApplication(), R.raw.mini_en_master)
    }

    fun toggleMode() {
        mode.value = if (mode.value == "it-en") "en-it" else "it-en"
    }

    fun onGapChange(newGap: String) {
        gapMs.value = newGap.toIntOrNull() ?: 0
    }

    fun playPair(item: Pair) {
        playbackJob?.cancel()
        playbackJob = viewModelScope.launch {
            val it = item.it
            val en = item.en

            if (mode.value == "it-en") {
                playSeg(playerIt, it.start, it.end)
                delay(gapMs.value.toLong())
                playSeg(playerEn, en.start, en.end)
            } else {
                playSeg(playerEn, en.start, en.end)
                delay(gapMs.value.toLong())
                playSeg(playerIt, it.start, it.end)
            }
        }
    }

    private suspend fun playSeg(player: MediaPlayer?, start: Double, end: Double) {
        player?.let {
            it.seekTo((start * 1000).toInt())
            it.start()
            while (it.isPlaying && it.currentPosition < (end * 1000)) {
                delay(60)
            }
            if (it.isPlaying) {
                it.pause()
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        playerIt?.release()
        playerEn?.release()
    }
}
