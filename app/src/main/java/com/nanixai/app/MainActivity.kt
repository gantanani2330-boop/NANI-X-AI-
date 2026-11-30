
package com.nanixai.app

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

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NaniXAIApp()
        }
    }
}

@Composable
fun NaniXAIApp() {
    val background = Color(0xFF080D18)
    val gold = Color(0xFFFFC857)

    var market by remember { mutableStateOf("OTC") }
    var signal by remember { mutableStateOf("WAIT") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "NANI X AI",
            color = gold,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "TRADING INTELLIGENCE",
            color = Color.LightGray,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text("MARKET TYPE", color = Color.White)

        Spacer(modifier = Modifier.height(10.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            listOf("OTC", "LIVE").forEach {
                Button(
                    onClick = { market = it },
                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            if (market == it) gold else Color(0xFF202B40),
                        contentColor =
                            if (market == it) Color.Black else Color.White
                    )
                ) {
                    Text(it)
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF151F30)
            ),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("CURRENT SIGNAL", color = Color.LightGray)

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = signal,
                    color = gold,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("$market  |  1 MIN", color = Color.White)

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    "Demo mode - No live market analysis",
                    color = Color.Gray,
                    fontSize = 11.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text("MANUAL SIGNAL CONTROL", color = Color.White)

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("BUY", "SELL", "WAIT").forEach {
                Button(
                    onClick = { signal = it },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = when (it) {
                            "BUY" -> Color(0xFF168653)
                            "SELL" -> Color(0xFFD94343)
                            else -> Color(0xFF39465C)
                        }
                    )
                ) {
                    Text(it)
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            "NANI X AI  •  VERSION 1.0",
            color = Color.Gray,
            fontSize = 11.sp
        )
    }
}
