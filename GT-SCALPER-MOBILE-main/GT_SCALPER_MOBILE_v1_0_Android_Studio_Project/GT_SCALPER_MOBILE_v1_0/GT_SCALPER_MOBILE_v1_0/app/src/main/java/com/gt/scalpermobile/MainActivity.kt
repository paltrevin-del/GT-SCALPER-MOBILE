package com.gt.scalpermobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val bg = Color(0xFF0B1018)
private val panel = Color(0xFF151E2B)
private val blue = Color(0xFF4DA3FF)
private val muted = Color(0xFF9AA9BC)
private val green = Color(0xFF238B61)
private val red = Color(0xFFB9434D)
private val amber = Color(0xFFFFC857)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { Dashboard() }
    }
}

@Composable
fun Dashboard() {
    var running by remember { mutableStateOf(false) }
    Surface(Modifier.fillMaxSize(), color = bg) {
        Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(15.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("GT SCALPER", color = blue, fontSize = 26.sp, fontWeight = FontWeight.Black)
                    Text("MOBILE CONTROL • v1.0", color = muted, fontSize = 11.sp)
                }
                Text("DEMO", color = amber, modifier = Modifier.background(panel, RoundedCornerShape(20.dp)).padding(12.dp))
            }
            Card(colors = CardDefaults.cardColors(containerColor = panel)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("BOT STATUS", color = muted, fontSize = 12.sp)
                    Text(if (running) "RUN REQUESTED" else "STOPPED", color = if (running) Color(0xFF48D597) else red, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                    Text("PC CONNECTION: NOT CONNECTED", color = muted, fontSize = 12.sp)
                    Text("Preview only — buttons do not control MT5.", color = amber, fontSize = 12.sp)
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Metric("MARKETS", "Forex + Gold", Modifier.weight(1f))
                Metric("ENTRY TF", "M5", Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Metric("OPEN TRADES", "—", Modifier.weight(1f))
                Metric("FLOATING P/L", "—", Modifier.weight(1f))
            }
            Button(onClick = { running = true }, enabled = !running, modifier = Modifier.fillMaxWidth().height(54.dp), colors = ButtonDefaults.buttonColors(containerColor = green)) {
                Text("START SCALPING", fontWeight = FontWeight.Bold)
            }
            OutlinedButton(onClick = { running = false }, enabled = running, modifier = Modifier.fillMaxWidth().height(54.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = red)) {
                Text("STOP SCALPING", fontWeight = FontWeight.Bold)
            }
            Text("SECURITY: No broker password stored. No network or order execution is implemented. A separately secured PC bridge is required for real remote control.", color = muted, fontSize = 12.sp, lineHeight = 18.sp)
            Spacer(Modifier.weight(1f))
            Text("EDUCATIONAL DEMO PROTOTYPE", color = muted, fontSize = 10.sp)
        }
    }
}

@Composable
private fun Metric(title: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier, colors = CardDefaults.cardColors(containerColor = panel)) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(title, color = muted, fontSize = 10.sp)
            Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
    }
}
