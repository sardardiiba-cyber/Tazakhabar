package ir.tazakhabar.app

data class NewsItem(
    val id: String,
    val category: String,
    val title: String,
    val summary: String,
    val timeLabel: String,
    val isFeatured: Boolean = false
)

fun filterNews(items: List<NewsItem>, query: String, category: String?): List<NewsItem> {
    return items.filter { item ->
        val matchesCategory = category == null || item.category == category
        val normalizedQuery = query.trim()
        val matchesQuery = normalizedQuery.isEmpty() ||
            item.title.contains(normalizedQuery, ignoreCase = true) ||
            item.summary.contains(normalizedQuery, ignoreCase = true) ||
            item.category.contains(normalizedQuery, ignoreCase = true)
        matchesCategory && matchesQuery
    }
}

val demoNews = listOf(
    NewsItem("n1", "سیاسی", "تحولات مهم امروز در عرصهٔ سیاست", "مروری بر مهم‌ترین رویدادها و خبرهای روز؛ این محتوا نمونه‌ای و صرفاً برای نمایش رابط است.", "۱۰ دقیقه پیش", true),
    NewsItem("n2", "اقتصادی", "نگاهی به تازه‌ترین شاخص‌های اقتصادی", "گزارش نمونه از تغییرات بازار و شاخص‌های اقتصادی.", "۲۵ دقیقه پیش"),
    NewsItem("n3", "ورزشی", "نتایج و حاشیه‌های مهم دنیای ورزش", "خلاصه‌ای نمونه از رویدادهای ورزشی امروز.", "۴۵ دقیقه پیش"),
    NewsItem("n4", "فناوری", "فناوری‌های تازه و مسیر آیندهٔ نوآوری", "مروری کوتاه بر خبرهای فناوری و دستاوردهای جدید.", "۱ ساعت پیش"),
    NewsItem("n5", "بین‌الملل", "مرور رویدادهای مهم در جهان", "چکیده‌ای نمونه از تحولات بین‌المللی.", "۲ ساعت پیش")
)


/** Stable, version-agnostic serialization for locally saved article identifiers. */
fun encodeSavedIds(ids: Set<String>): String = ids.sorted().joinToString("\\n")

fun decodeSavedIds(value: String): Set<String> = value.lineSequence().map { it.trim() }.filter { it.isNotEmpty() }.toSet()
