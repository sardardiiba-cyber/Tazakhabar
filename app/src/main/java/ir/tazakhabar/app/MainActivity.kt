package ir.tazakhabar.app

import android.os.Bundle
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TazakhabarApp() }
    }
}

private val ink = androidx.compose.ui.graphics.Color(0xFF17243A)
private val muted = androidx.compose.ui.graphics.Color(0xFF718096)
private val accent = androidx.compose.ui.graphics.Color(0xFFB88746)
private val canvas = androidx.compose.ui.graphics.Color(0xFFF5F6F8)

@Composable
private fun TazakhabarApp() {
    val context = LocalContext.current
    var selectedTab by remember { mutableIntStateOf(0) }
    var search by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<String?>(null) }
    var savedIds by remember(context) {
        mutableStateOf(decodeSavedIds(context.getSharedPreferences("tazakhabar", Context.MODE_PRIVATE).getString("saved_news_ids", "").orEmpty()))
    }
    fun toggleSaved(id: String) {
        val updated = if (id in savedIds) savedIds - id else savedIds + id
        savedIds = updated
        context.getSharedPreferences("tazakhabar", Context.MODE_PRIVATE)
            .edit().putString("saved_news_ids", encodeSavedIds(updated)).apply()
    }
    var openedArticle by remember { mutableStateOf<NewsItem?>(null) }

    val categories = listOf("همه", "سیاسی", "اقتصادی", "ورزشی", "فناوری", "بین‌الملل")
    val visibleItems = when (selectedTab) {
        2 -> demoNews.filter { it.id in savedIds }
        else -> filterNews(demoNews, search, selectedCategory)
    }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = ink,
            secondary = accent,
            background = canvas,
            surface = androidx.compose.ui.graphics.Color.White
        )
    ) {
        Surface(Modifier.fillMaxSize(), color = canvas) {
            Scaffold(
                containerColor = canvas,
                topBar = {
                    Column(
                        Modifier.fillMaxWidth().background(ink).padding(start = 20.dp, end = 20.dp, top = 18.dp, bottom = 16.dp),
                        horizontalAlignment = Alignment.End
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(horizontalAlignment = Alignment.End, modifier = Modifier.weight(1f)) {
                                Text("تازه‌خبر", color = androidx.compose.ui.graphics.Color.White, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                                Text("روایت روشنِ رویدادهای روز", color = androidx.compose.ui.graphics.Color(0xFFCBD3DF), style = MaterialTheme.typography.labelMedium)
                            }
                            Box(Modifier.size(42.dp).clip(RoundedCornerShape(14.dp)).background(accent), contentAlignment = Alignment.Center) {
                                Text("ت", color = androidx.compose.ui.graphics.Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                            }
                        }
                    }
                },
                bottomBar = {
                    NavigationBar(containerColor = androidx.compose.ui.graphics.Color.White) {
                        val tabs = listOf("خانه", "دسته‌ها", "نشان‌شده", "پروفایل")
                        val icons = listOf(Icons.Default.Home, Icons.Default.Category, Icons.Default.Bookmark, Icons.Default.Person)
                        tabs.forEachIndexed { index, label ->
                            NavigationBarItem(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index; openedArticle = null },
                                icon = { Icon(icons[index], contentDescription = label) },
                                label = { Text(label) }
                            )
                        }
                    }
                }
            ) { padding ->
                if (openedArticle != null) {
                    ArticlePreview(openedArticle!!, onBack = { openedArticle = null }, isSaved = openedArticle!!.id in savedIds, onSave = {
                        toggleSaved(openedArticle!!.id)
                    }, modifier = Modifier.padding(padding))
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize().padding(padding),
                        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        item {
                            val heading = when (selectedTab) {
                                1 -> "دسته‌بندی خبرها"
                                2 -> "مطالب نشان‌شده"
                                3 -> "حساب کاربری"
                                else -> "آخرین خبرها"
                            }
                            Text(heading, color = ink, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(4.dp))
                            Text("نمای آزمایشی رابط بازسازی‌شده؛ داده‌ها نمونه هستند.", color = muted, style = MaterialTheme.typography.bodySmall)
                        }
                        if (selectedTab == 0) {
                            item {
                                OutlinedTextField(
                                    value = search, onValueChange = { search = it },
                                    modifier = Modifier.fillMaxWidth(),
                                    placeholder = { Text("جست‌وجو در خبرها") },
                                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                                    singleLine = true,
                                    shape = RoundedCornerShape(16.dp)
                                )
                            }
                        }
                        if (selectedTab == 1 || selectedTab == 0) {
                            item {
                                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    items(categories) { category ->
                                        val value = if (category == "همه") null else category
                                        FilterChip(
                                            selected = selectedCategory == value,
                                            onClick = { selectedCategory = value },
                                            label = { Text(category) }
                                        )
                                    }
                                }
                            }
                        }
                        if (selectedTab == 3) {
                            item { ProfilePlaceholder() }
                        } else if (visibleItems.isEmpty()) {
                            item {
                                Card(colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White)) {
                                    Box(Modifier.fillMaxWidth().padding(28.dp), contentAlignment = Alignment.Center) {
                                        Text("مطلبی برای نمایش وجود ندارد.", color = muted)
                                    }
                                }
                            }
                        } else {
                            items(visibleItems, key = { it.id }) { news ->
                                NewsCard(news, isSaved = news.id in savedIds, onSave = {
                                    toggleSaved(news.id)
                                }, onOpen = { openedArticle = news })
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NewsCard(item: NewsItem, isSaved: Boolean, onSave: () -> Unit, onOpen: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onOpen),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(Modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = Alignment.End) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = onSave) {
                    Icon(if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder, contentDescription = "نشان‌کردن", tint = accent)
                }
                Spacer(Modifier.weight(1f))
                Text(item.category, color = accent, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(8.dp))
                Box(Modifier.size(7.dp).clip(CircleShape).background(accent))
            }
            Text(item.title, color = ink, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(8.dp))
            Text(item.summary, color = muted, style = MaterialTheme.typography.bodyMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(item.timeLabel, color = muted, style = MaterialTheme.typography.labelSmall)
                Spacer(Modifier.weight(1f))
                Text("ادامهٔ مطلب", color = ink, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun ArticlePreview(item: NewsItem, onBack: () -> Unit, isSaved: Boolean, onSave: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp), horizontalAlignment = Alignment.End) {
        TextButton(onClick = onBack) { Text("بازگشت به خبرها") }
        Spacer(Modifier.height(16.dp))
        Text(item.category, color = accent, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(item.title, color = ink, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        Text(item.summary, color = muted, style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(20.dp))
        OutlinedButton(onClick = onSave) {
            Icon(if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(if (isSaved) "حذف از نشان‌شده‌ها" else "نشان‌کردن مطلب")
        }
        Spacer(Modifier.height(18.dp))
        Text("جزئیات کامل خبر، تصویر و منبع اصلی پس از دسترسی به داده‌های معتبر افزوده می‌شود.", color = muted, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun ProfilePlaceholder() {
    Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White)) {
        Column(Modifier.fillMaxWidth().padding(22.dp), horizontalAlignment = Alignment.End) {
            Text("حساب کاربری", color = ink, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text("ورود و اطلاعات پروفایل پس از مشخص‌شدن سرویس مجاز فعال می‌شود.", color = muted)
        }
    }
}
