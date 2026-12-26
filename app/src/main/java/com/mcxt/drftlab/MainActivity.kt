package com.mcxt.drftlab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF0B0B0E)
private val Panel = Color(0xFF19191F)
private val Crimson = Color(0xFFE8173D)
private val Muted = Color(0xFFA1A1AA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { DriftLabApp() }
    }
}

@Composable
private fun DriftLabApp() {
    var tab by remember { mutableStateOf("Home") }
    MaterialTheme(colorScheme = darkColorScheme(primary = Crimson, background = Ink, surface = Panel)) {
        Scaffold(containerColor = Ink, bottomBar = {
            NavigationBar(containerColor = Panel, contentColor = Color.White) {
                listOf("Home" to Icons.Default.Home, "Profiles" to Icons.Default.Tune, "Tools" to Icons.Default.Build, "Settings" to Icons.Default.Settings).forEach { (name, icon) ->
                    NavigationBarItem(selected = tab == name, onClick = { tab = name }, icon = { Icon(icon, contentDescription = name) }, label = { Text(name) })
                }
            }
        }) { padding ->
            LazyColumn(Modifier.fillMaxSize().background(Ink).padding(padding).padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                item { Spacer(Modifier.height(12.dp)); Text("DRIFTLAB", color = Crimson, fontSize = 13.sp, fontWeight = FontWeight.Bold); Text(tab, color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold) }
                when (tab) {
                    "Home" -> {
                        item { CardBlock("DEVICE STATUS", "Android device diagnostics", "Local tools ready") }
                        item { CardBlock("PULL PATH STUDIO", "Draw and review practice paths", "4 local slots · visual only") }
                        item { CardBlock("TOUCH & SENSOR TEST", "Measure touch response and sensor readings", "Runs inside DriftLab") }
                        item { CardBlock("PROFILE MANAGER", "Keep separate local configurations", "Primary · Secondary") }
                    }
                    "Profiles" -> { item { CardBlock("PRIMARY PROFILE", "Default local configuration", "Saved on this device") }; item { CardBlock("SECONDARY PROFILE", "Alternate local configuration", "Saved on this device") } }
                    "Tools" -> { item { CardBlock("PULL PATH EDITOR", "Visual drawing and path measurement", "No external touch control") }; item { CardBlock("SENSOR DIAGNOSTICS", "Gyroscope and motion sensor readings", "Device sensors only") }; item { CardBlock("TOUCH DIAGNOSTICS", "Tap and multi-touch test surface", "In-app test only") } }
                    else -> { item { CardBlock("STORAGE", "Local-only · no account", "Room + DataStore planned") }; item { CardBlock("ABOUT", "DriftLab 0.1.0", "Android · portrait orientation") } }
                }
            }
        }
    }
}

@Composable
private fun CardBlock(title: String, subtitle: String, foot: String) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, color = Crimson, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
        Text(foot, color = Muted, fontSize = 12.sp)
    }
}
