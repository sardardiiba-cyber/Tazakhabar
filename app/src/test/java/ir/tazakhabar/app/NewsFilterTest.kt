package ir.tazakhabar.app

import org.junit.Assert.assertEquals
import org.junit.Test

class NewsFilterTest {
    @Test fun emptyQueryReturnsAllItems() {
        assertEquals(demoNews.size, filterNews(demoNews, "", null).size)
    }

    @Test fun queryMatchesTitleWithoutCaseSensitivity() {
        assertEquals(listOf("n1"), filterNews(demoNews, "سیاست", null).map { it.id })
    }

    @Test fun categoryAndQueryAreCombined() {
        assertEquals(listOf("n2"), filterNews(demoNews, "اقتصادی", "اقتصادی").map { it.id })
        assertEquals(emptyList<NewsItem>(), filterNews(demoNews, "فناوری", "ورزشی"))
    }

    @Test fun queryIsTrimmed() {
        assertEquals(listOf("n3"), filterNews(demoNews, "  ورزش  ", null).map { it.id })
    }
}
