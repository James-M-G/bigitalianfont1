package com.example.bigitalianfont1.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bigitalianfont1.viewmodel.BilingualViewModel

@Composable
fun BilingualScreen(viewModel: BilingualViewModel = viewModel()) {
    val bilingualData by viewModel.bilingualData.collectAsState()
    val mode by viewModel.mode
    val gapMs by viewModel.gapMs

    Column(modifier = Modifier.padding(16.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
        ) {
            Button(onClick = { viewModel.toggleMode() }) {
                Text(text = if (mode == "it-en") "Mode: IT → EN" else "Mode: EN → IT")
            }
            OutlinedTextField(
                value = gapMs.toString(),
                onValueChange = { viewModel.onGapChange(it) },
                label = { Text("Gap (ms)") },
                modifier = Modifier.padding(start = 12.dp)
            )
        }

        bilingualData?.let { data ->
            LazyColumn {
                items(data.pairs) { pair ->
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
                        Text(text = pair.id, modifier = Modifier.weight(0.1f))
                        Text(text = pair.it.text, modifier = Modifier.weight(0.3f))
                        Text(text = pair.en.text, modifier = Modifier.weight(0.3f))
                        Button(onClick = { viewModel.playPair(pair) }) {
                            Text("Play")
                        }
                    }
                }
            }
        }
    }
}
