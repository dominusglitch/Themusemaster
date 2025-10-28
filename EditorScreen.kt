package com.musemaster.ui
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.musemaster.vm.StudioVM
@Composable
fun EditorScreen(vm: StudioVM) {
  val text by vm.text.collectAsState()
  val ghost by vm.ghost.collectAsState()
  val scroll = rememberScrollState()
  Column(Modifier.fillMaxSize().padding(12.dp)) {
    OutlinedTextField(value=text, onValueChange={ vm.setText(it) }, modifier=Modifier.weight(1f).fillMaxWidth().verticalScroll(scroll),
      placeholder={ Text("Write here…") })
    if (ghost.isNotEmpty()) { Text(ghost, color=MaterialTheme.colorScheme.onSurfaceVariant) }
    Row(Modifier.fillMaxWidth(), horizontalArrangement=Arrangement.spacedBy(8.dp)) {
      Button(onClick={ vm.suggestNext() }, enabled=vm.aiReady){ Text("Suggest") }
      Button(onClick={ vm.rewriteTone("intimate, reflective") }, enabled=vm.aiReady){ Text("Rewrite (Memoir)") }
      Button(onClick={ vm.clearGhost() }){ Text("Clear") }
    }
    if (!vm.aiReady) { Text("AI engine not loaded yet. Go to AI tab to load your .gguf model.", color=MaterialTheme.colorScheme.error) }
  }
}