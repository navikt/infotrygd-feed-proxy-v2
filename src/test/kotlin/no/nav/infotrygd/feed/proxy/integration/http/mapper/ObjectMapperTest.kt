package no.nav.infotrygd.feed.proxy.integration.http.mapper

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.time.YearMonth

class ObjectMapperTest {
    @Test
    fun `leser år og måned for år over 9999`() {
        val verdi = objectMapper.readValue("\"10000-01\"", YearMonth::class.java)

        assertEquals(YearMonth.of(10000, 1), verdi)
    }
}
