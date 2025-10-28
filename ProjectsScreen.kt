package com.musemaster.ui
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.musemaster.vm.StudioVM
@Composable
fun ProjectsScreen(vm: StudioVM) {
  val projects by vm.projects.collectAsState()
  Column(Modifier.padding(16.dp)) {
    Text("Your projects", style=MaterialTheme.typography.titleLarge)
    Spacer(Modifier.height(8.dp))
    Row { Button(onClick={ vm.addProject("New Book") }){ Text("New Book") }
      Spacer(Modifier.width(8.dp))
      Button(onClick={ vm.addProject("My Biography") }){ Text("New Biography") } }
    Spacer(Modifier.height(12.dp))
    LazyColumn { items(projects){ p -> ElevatedCard(Modifier.fillMaxWidth().padding(vertical=4.dp)){
      Column(Modifier.padding(12.dp)) { Text(p.title, style=MaterialTheme.typography.titleMedium); Text("Chapters: ${p.chapters.size}") } } } }
  }
}