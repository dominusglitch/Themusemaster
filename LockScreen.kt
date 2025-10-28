package com.musemaster.ui
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.musemaster.vm.StudioVM
@Composable
fun LockScreen(vm: StudioVM) {
  var input by remember { mutableStateOf("") }
  Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement=Arrangement.spacedBy(16.dp)) {
    Text("Enter Passcode", style=MaterialTheme.typography.titleLarge)
    OutlinedTextField(value=input, onValueChange={ if (it.length<=6 && it.all{c->c.isDigit()}) input=it },
      label={ Text("6-digit code") }, keyboardOptions= androidx.compose.ui.text.input.KeyboardOptions(keyboardType=KeyboardType.NumberPassword))
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
      Button(onClick={ vm.tryPasscode(input) }){ Text("Unlock") }
      OutlinedButton(onClick={ vm.setupPasscode(input) }){ Text("Set / Change") }
    }
  }
}