package com.anonim.messenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.VideoCall
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF09080E)
private val Panel = Color(0xFF171321)
private val Purple = Color(0xFF9B6DFF)
private val Muted = Color(0xFFAAA3B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AnonimApp() }
    }
}

data class Chat(val name: String, val preview: String, val time: String, val unread: Int)

@Composable
fun AnonimApp() {
    var tab by remember { mutableStateOf(0) }
    var selectedChat by remember { mutableStateOf<Chat?>(null) }
    val chats = listOf(
        Chat("Alex", "Йо, как дела?", "12:41", 2),
        Chat("Макс", "Скинул тебе файл", "Вчера", 0),
        Chat("Команда", "Созвон сегодня вечером", "Пн", 4),
        Chat("Новый контакт", "Начни общение", "", 0)
    )

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Purple,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Bg) {
            if (selectedChat != null) {
                ChatScreen(chat = selectedChat!!, onBack = { selectedChat = null })
            } else {
                Column(Modifier.fillMaxSize()) {
                    Column(Modifier.padding(horizontal = 20.dp, vertical = 18.dp)) {
                        Text("ANONIM", color = Purple, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 4.sp)
                        Text("Messenger", color = Color.White, fontSize = 29.sp, fontWeight = FontWeight.ExtraBold)
                        Text("Общайся без границ", color = Muted, fontSize = 13.sp)
                    }
                    when (tab) {
                        0 -> {
                            Text("Сообщения", Modifier.padding(horizontal = 20.dp, vertical = 8.dp), color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            LazyColumn(contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                                items(chats) { chat ->
                                    Row(
                                        Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp))
                                            .clickable { selectedChat = chat }.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(Modifier.size(48.dp).background(Purple.copy(alpha = .22f), CircleShape), contentAlignment = Alignment.Center) {
                                            Text(chat.name.take(1).uppercase(), color = Purple, fontWeight = FontWeight.Bold, fontSize = 19.sp)
                                        }
                                        Column(Modifier.weight(1f).padding(start = 12.dp)) {
                                            Text(chat.name, color = Color.White, fontWeight = FontWeight.SemiBold)
                                            Text(chat.preview, color = Muted, fontSize = 13.sp, maxLines = 1)
                                        }
                                        Column(horizontalAlignment = Alignment.End) {
                                            Text(chat.time, color = Muted, fontSize = 11.sp)
                                            if (chat.unread > 0) {
                                                Spacer(Modifier.height(5.dp))
                                                Box(Modifier.background(Purple, CircleShape).padding(horizontal = 7.dp, vertical = 3.dp)) {
                                                    Text(chat.unread.toString(), color = Color.White, fontSize = 11.sp)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        1 -> PlaceholderScreen("Звонки", "Здесь появится история аудио- и видеозвонков.")
                        else -> PlaceholderScreen("Профиль", "Настройки аккаунта и приватности.")
                    }
                    Spacer(Modifier.weight(1f))
                    NavigationBar(containerColor = Panel, contentColor = Purple) {
                        NavigationBarItem(selected = tab == 0, onClick = { tab = 0 }, icon = { Icon(Icons.Default.Chat, null) }, label = { Text("Чаты") })
                        NavigationBarItem(selected = tab == 1, onClick = { tab = 1 }, icon = { Icon(Icons.Default.Call, null) }, label = { Text("Звонки") })
                        NavigationBarItem(selected = tab == 2, onClick = { tab = 2 }, icon = { Icon(Icons.Default.Person, null) }, label = { Text("Профиль") })
                    }
                }
            }
        }
    }
}

@Composable
fun PlaceholderScreen(title: String, subtitle: String) {
    Column(Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(subtitle, color = Muted)
        Spacer(Modifier.height(18.dp))
        Text("Раздел в разработке", color = Purple, fontSize = 13.sp)
    }
}

@Composable
fun ChatScreen(chat: Chat, onBack: () -> Unit) {
    var message by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Text("‹", color = Purple, fontSize = 32.sp, modifier = Modifier.clickable { onBack() }.padding(end = 12.dp))
            Column(Modifier.weight(1f)) {
                Text(chat.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("Профиль контакта", color = Muted, fontSize = 12.sp)
            }
            IconButton(onClick = {}) { Icon(Icons.Default.Call, "Аудиозвонок", tint = Purple) }
            IconButton(onClick = {}) { Icon(Icons.Default.VideoCall, "Видеозвонок", tint = Purple) }
        }
        Spacer(Modifier.height(18.dp))
        Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text("Здесь будет история переписки", color = Muted)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = message, onValueChange = { message = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Сообщение…", color = Muted) },
                shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Purple, unfocusedBorderColor = Panel,
                    focusedTextColor = Color.White, unfocusedTextColor = Color.White
                )
            )
            Spacer(Modifier.width(8.dp))
            Button(onClick = { message = "" }, colors = ButtonDefaults.buttonColors(containerColor = Purple), shape = CircleShape) {
                Text("➤")
            }
        }
    }
}
