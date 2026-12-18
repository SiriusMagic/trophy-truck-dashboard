package com.zirakusa.trophytruck

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.border
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TrophyTruckApp()
        }
    }
}

@Composable
fun TrophyTruckApp() {
    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF0F1419))) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🚚", fontSize = 20.sp, modifier = Modifier.size(24.dp))
                    Text(
                        "TROPHY TRUCK",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }

                Surface(
                    color = Color(0xFF1B3A3A),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.padding(4.dp)
                ) {
                    Text(
                        "● Simulación",
                        color = Color(0xFF00D9FF),
                        fontSize = 12.sp,
                        modifier = Modifier.padding(8.dp, 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Main Dashboard Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .shadow(8.dp, RoundedCornerShape(20.dp)),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1A2332))
            ) {
                Box(modifier = Modifier.fillMaxSize().padding(24.dp)) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Text(
                            "● TABLERO",
                            color = Color(0xFF00D9FF),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )

                        // Speedometer
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(140.dp)
                                .background(Color(0xFF0F1419), RoundedCornerShape(70.dp))
                                .border(
                                    width = 3.dp,
                                    color = Color(0xFF00D9FF),
                                    shape = RoundedCornerShape(70.dp)
                                )
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("85", color = Color.White, fontSize = 48.sp, fontWeight = FontWeight.Bold)
                                Text("km/h", color = Color(0xFF00D9FF), fontSize = 12.sp)
                            }
                        }

                        // Metrics
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            MetricBox("RPM", "2850", Color(0xFF00D9FF))
                            MetricBox("TORQUE", "275 Nm", Color(0xFFFFA500))
                        }

                        Text("⚡ 105.5 kW", color = Color(0xFF00D9FF), fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Stats Row
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatCard("Batería", "78 %", Color(0xFF00D9FF), Modifier.weight(1f))
                StatCard("Temperatura", "32.5 °C", Color(0xFFFFA500), Modifier.weight(1f))
                StatCard("Autonomía", "342 km", Color(0xFF00D9FF), Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Sections
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionButton("Conducción", "01", Modifier.weight(1f))
                SectionButton("Energía", "02", Modifier.weight(1f))
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionButton("Seguridad", "03", Modifier.weight(1f))
                SectionButton("Confort", "04", Modifier.weight(1f))
            }

            SectionButton("Estado", "05", Modifier.fillMaxWidth())
        }
    }
}

@Composable
fun MetricBox(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, color = color, fontSize = 11.sp)
        Text(value, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun StatCard(label: String, value: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .height(100.dp)
            .shadow(4.dp, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A2332))
    ) {
        Box(modifier = Modifier.fillMaxSize().padding(12.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(label, color = Color(0xFF888888), fontSize = 10.sp)
                Text(value, color = color, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun SectionButton(label: String, number: String, modifier: Modifier = Modifier) {
    Button(
        onClick = {},
        modifier = modifier.height(60.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A2332))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Text(number, color = Color(0xFF00D9FF), fontSize = 12.sp)
        }
    }
}
