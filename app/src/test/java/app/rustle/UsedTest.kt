package app.rustle

import app.rustle.data.State
import app.rustle.domain.Catalog
import app.rustle.domain.Shape
import org.junit.Assert.assertEquals
import org.junit.Test

/** #18: a find that leaves the pantry says where it went, and the button says beforehand what it takes. */
class UsedTest {
    @Test fun sweetTeaTakesThePlainestSugarAndSaysSo() {
        val inv = mapOf("sugar" to 2, "sugar_floss" to 2)
        val t = Catalog.takes(inv, mapOf(Shape.SUGAR to 2))
        assertEquals(listOf("sugar" to 2), t.map { it.first.key to it.second })
    }

    @Test fun whereItWentIsNoted() {
        val s = State(inv = mapOf("sugar_floss" to 2))
        val after = s.copy(inv = Catalog.pay(s.inv, mapOf(Shape.SUGAR to 2))).usedFrom(s.inv, "dish:tea", 5L)
        assertEquals(0, after.inv["sugar_floss"] ?: 0)
        assertEquals("dish:tea|5", after.used["sugar_floss"])

    }
}
