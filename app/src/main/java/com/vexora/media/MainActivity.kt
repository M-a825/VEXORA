
package com.vexora.media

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
            VexoraApp()
        }
    }
}

@Composable
fun VexoraApp() {
    var selected by remember { mutableIntStateOf(0) }

    val pages = listOf("خانه", "موسیقی", "عکس‌ها", "ویدیوها", "فایل‌ها")

    val background = Color(0xFF090D16)
    val blue = Color(0xFF3185FF)

    MaterialTheme {
        Scaffold(
            containerColor = background,
            bottomBar = {
                NavigationBar(
                    containerColor = Color(0xFF111827)
                ) {
                    pages.forEachIndexed { index, name ->
                        NavigationBarItem(
                            selected = selected == index,
                            onClick = { selected = index },
                            icon = {
                                Text(
                                    listOf("⌂", "♫", "▧", "▶", "▤")[index],
                                    fontSize = 21.sp
                                )
                            },
                            label = { Text(name) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = blue,
                                selectedTextColor = blue,
                                indicatorColor = Color(0xFF1B3152),
                                unselectedTextColor = Color.Gray
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(22.dp)
            ) {
                Text(
                    "VEXORA",
                    color = blue,
                    fontSize = 29.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Text(
                    "دنیای رسانه‌های تو",
                    color = Color.LightGray,
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(32.dp))

                Text(
                    pages[selected],
                    color = Color.White,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(18.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF17243A)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp)
                    ) {
                        Text(
                            "همه رسانه‌ها، یک‌جا",
                            color = Color.White,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            "موسیقی، تصاویر، ویدیوها و فایل‌های خودت را مدیریت کن.",
                            color = Color.LightGray,
                            fontSize = 14.sp
                        )
                    }
                }

                Spacer(Modifier.height(24.dp))

                Text(
                    "به‌زودی",
                    color = blue,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    "قابلیت‌های حرفه‌ای VEXORA در حال آماده‌سازی هستند.",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }
        }
    }
}
