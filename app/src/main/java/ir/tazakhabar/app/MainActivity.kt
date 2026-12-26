package ir.tazakhabar.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class NewsSection(val title: String, val subtitle: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TazakhabarApp() }
    }
}

@Composable
private fun TazakhabarApp() {
    val sections = listOf(
        NewsSection("تازه‌ترین خبرها", "فهرست خبرها در مرحلهٔ اتصال به منبع داده است."),
        NewsSection("دسته‌بندی‌ها", "ساختار دسته‌ها پس از بررسی کامل منابع APK نهایی می‌شود."),
        NewsSection("آب‌وهوا", "نمایش وضعیت و پیش‌بینی پس از مشخص‌شدن منبع داده فعال می‌شود.")
    )
    var selectedTab by remember { mutableIntStateOf(0) }
    MaterialTheme {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Scaffold(
                topBar = {
                    Column(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp), horizontalAlignment = Alignment.End) {
                        Text("تازه‌خبر", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        Text("نسخهٔ بازسازی مستقل", style = MaterialTheme.typography.bodyMedium)
                    }
                },
                bottomBar = {
                    NavigationBar {
                        listOf("خانه", "دسته‌ها", "پروفایل").forEachIndexed { index, label ->
                            NavigationBarItem(selected = selectedTab == index, onClick = { selectedTab = index }, icon = {}, label = { Text(label) })
                        }
                    }
                }
            ) { padding ->
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Text(
                            when (selectedTab) { 1 -> "دسته‌بندی خبرها"; 2 -> "حساب کاربری"; else -> "آخرین مطالب" },
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                    items(sections) { section ->
                        Card(Modifier.fillMaxWidth()) {
                            Column(Modifier.fillMaxWidth().padding(18.dp), horizontalAlignment = Alignment.End) {
                                Text(section.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                Text(section.subtitle, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }
        }
    }
}
