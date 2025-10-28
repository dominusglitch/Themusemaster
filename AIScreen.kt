package com.musemaster.ui
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.musemaster.vm.StudioVM
@Composable
fun AIScreen(vm: StudioVM) {
  var modelUri by remember { mutableStateOf<Uri?>(null) }
  val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? -> modelUri = uri }
  Column(Modifier.padding(16.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
    Text("Offline AI", style=MaterialTheme.typography.titleLarge)
    Text("1) Tap PICK to select your .gguf model (e.g., Mistral-7B-Instruct Q4_K_M).")
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
      Button(onClick={ picker.launch(arrayOf("*/*")) }){ Text("Pick .gguf") }
      Button(onClick={ vm.loadModel(modelUri?.toString() ?: "") }){ Text("Load") }
    }
    if (modelUri != null) Text("Selected: ${modelUri}")
    Text("After loading, go to Editor and try Suggest / Rewrite.")
  }
}