package com.rafiqalmuslim.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF090909)
private val Panel = Color(0xFF171512)
private val Gold = Color(0xFFD6B56D)
private val Muted = Color(0xFFB8AE9A)
private val White = Color(0xFFF7F2E8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RafiqApp() }
    }
}

@Composable
fun RafiqApp() {
    var selectedTab by remember { mutableStateOf("الرئيسية") }
    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Night,
            surface = Panel,
            primary = Gold,
            onPrimary = Night,
            onBackground = White,
            onSurface = White
        )
    ) {
        Scaffold(
            containerColor = Night,
            bottomBar = {
                NavigationBar(containerColor = Panel, contentColor = Gold) {
                    listOf(
                        Triple("الرئيسية", Icons.Rounded.Home, "home"),
                        Triple("الأذكار", Icons.Rounded.MenuBook, "azkar"),
                        Triple("السبحة", Icons.Rounded.RadioButtonChecked, "tasbeeh"),
                        Triple("الإعدادات", Icons.Rounded.Settings, "settings")
                    ).forEach { (label, icon, _) ->
                        NavigationBarItem(
                            selected = selectedTab == label,
                            onClick = { selectedTab = label },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label, fontSize = 11.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Gold,
                                selectedTextColor = Gold,
                                indicatorColor = Gold.copy(alpha = 0.14f),
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            if (selectedTab == "الرئيسية") {
                HomeScreen(Modifier.padding(padding))
            } else {
                PlaceholderScreen(selectedTab, Modifier.padding(padding))
            }
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize().background(Night),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 22.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("السلام عليكم", color = Muted, fontSize = 14.sp)
                    Text("رفيق المسلم", color = Gold, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                }
                Box(
                    Modifier.size(48.dp).border(1.dp, Gold.copy(alpha = .65f), RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Rounded.NightsStay, contentDescription = null, tint = Gold, modifier = Modifier.size(27.dp))
                }
            }
        }
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Panel),
                shape = RoundedCornerShape(22.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Gold.copy(alpha = .35f))
            ) {
                Column(Modifier.fillMaxWidth().padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("موقعك الحالي", color = Muted, fontSize = 13.sp)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = Gold, modifier = Modifier.size(17.dp))
                        Text("سيتم تحديد الموقع تلقائيًا", color = White, fontSize = 15.sp)
                    }
                    Spacer(Modifier.height(15.dp))
                    Text("الصلاة القادمة", color = Muted, fontSize = 13.sp)
                    Text("سيتم عرضها بعد تفعيل مواقيت الصلاة", color = Gold, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                    Text("--:--", color = White, fontSize = 34.sp, fontWeight = FontWeight.Bold)
                    Text("العد التنازلي يظهر هنا", color = Muted, fontSize = 12.sp)
                }
            }
        }
        item {
            Text("مواقيت الصلاة", color = Gold, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("الفجر", "الشروق", "الظهر", "العصر", "المغرب", "العشاء").forEach { prayer ->
                    Row(
                        Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(horizontal = 16.dp, vertical = 13.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Mosque, contentDescription = null, tint = Gold, modifier = Modifier.size(20.dp))
                        Text(prayer, color = White, modifier = Modifier.weight(1f).padding(start = 12.dp), fontSize = 15.sp)
                        Text("--:--", color = Muted, fontSize = 15.sp)
                    }
                }
            }
        }
        item {
            Text("الوصول السريع", color = Gold, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                QuickTile("أذكار الصباح", Icons.Rounded.WbSunny, Modifier.weight(1f))
                QuickTile("أذكار المساء", Icons.Rounded.DarkMode, Modifier.weight(1f))
                QuickTile("الأدعية", Icons.Rounded.Favorite, Modifier.weight(1f))
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.NotificationsActive, contentDescription = null, tint = Gold, modifier = Modifier.size(28.dp))
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("الأذان التلقائي", color = White, fontWeight = FontWeight.SemiBold)
                        Text("سيتم إعداد التنبيهات الصوتية في مرحلة البرمجة", color = Muted, fontSize = 12.sp)
                    }
                }
            }
        }
        item {
            Text("نسخة تصميم أولية — المواقيت والأذان لم يتم تفعيلهما بعد", color = Muted, fontSize = 11.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
fun QuickTile(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier) {
    Card(modifier = modifier.height(100.dp), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.fillMaxSize().padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Icon(icon, contentDescription = null, tint = Gold, modifier = Modifier.size(25.dp))
            Spacer(Modifier.height(7.dp))
            Text(title, color = White, fontSize = 11.sp, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun PlaceholderScreen(title: String, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize().background(Night), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = Gold, modifier = Modifier.size(42.dp))
            Spacer(Modifier.height(12.dp))
            Text(title, color = Gold, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("سيتم تنفيذ هذا القسم في المرحلة التالية", color = Muted, fontSize = 13.sp)
        }
    }
}
