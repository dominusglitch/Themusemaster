package com.musemaster.ui
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.musemaster.vm.StudioVM
@Composable
fun AppRoot(vm: StudioVM = viewModel()) {
  if (!vm.passcodeOk) { LockScreen(vm); return }
  var tab by remember { mutableStateOf(0) }
  Scaffold(topBar={ TopAppBar(title={ Text("Muse Master") }) }, bottomBar={
    NavigationBar {
      NavigationBarItem(selected=tab==0,onClick={tab=0},label={Text("Projects")},icon={})
      NavigationBarItem(selected=tab==1,onClick={tab=1},label={Text("Editor")},icon={})
      NavigationBarItem(selected=tab==2,onClick={tab=2},label={Text("AI")},icon={})
      NavigationBarItem(selected=tab==3,onClick={tab=3},label={Text("Styles")},icon={})
      NavigationBarItem(selected=tab==4,onClick={tab=4},label={Text("Settings")},icon={})
    }
  }){ pad -> Box(Modifier.padding(pad)){
    when(tab){ 0->ProjectsScreen(vm); 1->EditorScreen(vm); 2->AIScreen(vm); 3->StylesScreen(vm); 4->SettingsScreen(vm) }
  }}
}