package com.musemaster.ui
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.musemaster.vm.StudioVM
@Composable
fun StylesScreen(vm: StudioVM) {
  val profile by vm.styleProfile.collectAsState()
  Column(Modifier.padding(16.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
    Text("Style profile", style=MaterialTheme.typography.titleLarge)
    OutlinedTextField(value=profile.name, onValueChange={ vm.renameProfile(it) }, label={ Text("Name") })
    OutlinedTextField(value=profile.tone, onValueChange={ vm.setTone(it) }, label={ Text("Tone") })
    OutlinedTextField(value=profile.rules, onValueChange={ vm.setRules(it) }, label={ Text("Rules") })
    OutlinedTextField(value=profile.banned, onValueChange={ vm.setBanned(it) }, label={ Text("Banned words") })
    Text("These guide the AI and tips. Import your writing soon (next update).")
  }
}