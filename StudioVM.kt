package com.musemaster.vm
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
data class Project(val title: String, val chapters: MutableList<String> = mutableListOf())
data class StyleProfile(var name: String="My Voice", var tone: String="intimate, reflective",
                        var rules: String="show scene before reflection; prefer concrete imagery",
                        var banned: String="very, suddenly, utilize")
class StudioVM: ViewModel() {
  private var passcode: String = "000000"
  var passcodeOk: Boolean = false
    private set
  fun setupPasscode(newCode: String) { if (newCode.length==6) passcode = newCode }
  fun tryPasscode(code: String) { passcodeOk = (code == passcode) }
  private val _projects = MutableStateFlow(listOf<Project>())
  val projects = _projects.asStateFlow()
  fun addProject(title: String) { _projects.value = _projects.value + Project(title) }
  private val _text = MutableStateFlow("")
  val text = _text.asStateFlow()
  fun setText(t: String) { _text.value = t }
  private val _ghost = MutableStateFlow("")
  val ghost = _ghost.asStateFlow()
  fun clearGhost() { _ghost.value = "" }
  private val _styleProfile = MutableStateFlow(StyleProfile())
  val styleProfile = _styleProfile.asStateFlow()
  fun renameProfile(n: String){ _styleProfile.value = _styleProfile.value.copy(name=n) }
  fun setTone(t: String){ _styleProfile.value = _styleProfile.value.copy(tone=t) }
  fun setRules(r: String){ _styleProfile.value = _styleProfile.value.copy(rules=r) }
  fun setBanned(b: String){ _styleProfile.value = _styleProfile.value.copy(banned=b) }
  var aiReady: Boolean = false
    private set
  fun loadModel(path: String): Boolean { aiReady = false; return false }
  fun suggestNext() { if (!aiReady) return }
  fun rewriteTone(tone: String) { if (!aiReady) return }
}