package com.sigma.pvphelper

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PvPAssistantApp() }
    }
}

private val Background = Color(0xFF090711)
private val Panel = Color(0xFF171226)
private val Purple = Color(0xFF9B5CFF)
private val Muted = Color(0xFFB8AEC9)

@Composable
fun PvPAssistantApp() {
    var sessions by remember { mutableIntStateOf(0) }
    var personalBest by remember { mutableIntStateOf(0) }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Background) {
            Column(
                modifier = Modifier.fillMaxSize()
                    .background(Brush.verticalGradient(listOf(Color(0xFF211238), Background, Background)))
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("PVP BOT", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
                Text("Игровой помощник", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
                Text("Тренируйся. Анализируй. Становись лучше.", color = Muted, fontSize = 14.sp)

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Panel)
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text("СТАТУС ПРИЛОЖЕНИЯ", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("●", color = Color(0xFF55D68B), fontSize = 18.sp)
                            Text("  Готово к работе", color = Color.White, fontWeight = FontWeight.SemiBold)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text("Версия 1.0.0 • Android", color = Muted, fontSize = 12.sp)
                    }
                }

                Text("ИНСТРУМЕНТЫ", color = Purple, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                ToolCard("Тренировка реакции", "Проверка скорости реакции и личного рекорда.", "Записать тренировку") { sessions++ }
                ToolCard("Игровая статистика", "Локальный счётчик тренировочных сессий.", "Сессий: $sessions") { sessions = 0 }
                ToolCard("Настройки", "Внешний вид и параметры помощника.", "Рекорд: $personalBest мс") {
                    personalBest = if (personalBest == 0) 250 else 0
                }

                Spacer(Modifier.weight(1f))
                Text("Работает отдельно от Blockman GO", color = Muted, fontSize = 11.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
            }
        }
    }
}

@Composable
private fun ToolCard(title: String, description: String, action: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Panel)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Text(description, color = Muted, fontSize = 13.sp)
            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(containerColor = Purple),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(action, color = Color.White, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
