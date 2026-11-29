package app.rustle

import app.rustle.domain.Pose
import app.rustle.domain.Trait
import app.rustle.ui.art.Art
import app.rustle.ui.art.Buf
import app.rustle.ui.art.Critter
import app.rustle.ui.art.Look
import app.rustle.ui.art.Nook
import app.rustle.ui.art.NookScene
import org.junit.Test
import java.io.File
import java.io.ByteArrayOutputStream
import java.io.DataOutputStream
import java.util.zip.CRC32
import java.util.zip.DeflaterOutputStream

/** Draws the nook and him straight to PNGs on the desktop JVM (run with `-Prender --tests '*RenderArt*'`). */
class RenderArt {
    private val out = File(System.getProperty("render.out") ?: "build/art", "art").apply { mkdirs() }

    private fun save(b: Buf, name: String, scale: Int = 4) {
        val w = b.w * scale; val h = b.h * scale
        val raw = ByteArrayOutputStream()
        DeflaterOutputStream(raw).use { z ->
            for (y in 0 until h) {
                z.write(0)
                for (x in 0 until w) { val c = b.d[(y / scale) * b.w + x / scale]; z.write(c shr 16 and 0xFF); z.write(c shr 8 and 0xFF); z.write(c and 0xFF); z.write(c ushr 24) }
            }
        }
        val png = ByteArrayOutputStream()
        val o = DataOutputStream(png)
        o.write(byteArrayOf(-119, 80, 78, 71, 13, 10, 26, 10))
        fun chunk(type: String, data: ByteArray) {
            o.writeInt(data.size); val t = type.toByteArray(); o.write(t); o.write(data)
            o.writeInt(CRC32().apply { update(t); update(data) }.value.toInt())
        }
        chunk("IHDR", ByteArrayOutputStream().also { DataOutputStream(it).apply { writeInt(w); writeInt(h); write(byteArrayOf(8, 6, 0, 0, 0)) } }.toByteArray())
        chunk("IDAT", raw.toByteArray())
        chunk("IEND", ByteArray(0))
        File(out, "$name.png").writeBytes(png.toByteArray())
    }

    private val all = setOf("lantern", "rope", "bed", "rug", "lamp", "picture", "plant", "garland", "clock", "shelf", "telescope", "earmuffs", "ladder", "kite", "clip")
    private val look = Look(0xC8946A, 0xF2DCC0, setOf(Trait.SLEEPYHEAD), setOf("scarf"))

    private fun scene(name: String, hour: Float, pose: Pose = Pose.IDLE, built: Set<String> = all, charging: Boolean = true, level: Int = 70, dark: Boolean = false, wx: app.rustle.domain.Wx? = null) {
        Art.still = true
        val b = Buf(Nook.W, Nook.H)
        Nook.draw(b, NookScene(look, pose, level, charging, hour, dark, false, false, built, listOf("key_diary", "gem_amber", "coin_foreign"), 10, wx = wx), 40)
        save(b, name)
    }

    @Test fun nook() {
        scene("day", 13f)
        scene("evening", 20.5f, Pose.WARM)
        scene("night", 1f, Pose.SLEEP)
        scene("bare", 15f, built = emptySet(), charging = false)
        scene("cold", 9f, Pose.COLD, built = setOf("rug"), charging = false, level = 8)
    }

    @Test fun items() {
        val all = app.rustle.domain.Catalog.finds
        val cols = 10
        val n = app.rustle.ui.art.Items.S + 4
        val b = Buf(cols * n + 2, (all.size + cols - 1) / cols * n + n + 2)
        b.d.fill(0xFFF3E8CF.toInt())
        all.forEachIndexed { i, f -> b.blit(app.rustle.ui.art.Items.of(f), 2 + (i % cols) * n, 2 + (i / cols) * n) }
        val I = app.rustle.ui.art.Icons
        listOf(I.bowl, I.pack, I.chest, I.tools, I.maze, I.moon, I.sun, I.home, I.heart(true), I.heart(false), I.crumb(true), I.crumb(false)).forEachIndexed { i, ic -> b.blit(ic, 2 + i * n, b.h - n) }
        save(b, "items", 5)
    }

    private fun sheet(name: String, looks: List<Look>, pose: Pose = Pose.IDLE) {
        Art.still = true
        val cols = 4
        val b = Buf(cols * (Critter.W + 4), (looks.size + cols - 1) / cols * (Critter.H + 4))
        b.d.fill(0xFF1E4A3A.toInt())
        looks.forEachIndexed { i, l -> b.blit(Critter.draw(l, pose, 120), (i % cols) * (Critter.W + 4) + 2, (i / cols) * (Critter.H + 4) + 2) }
        save(b, name, 5)
    }

    @Test fun species() = sheet("species", app.rustle.domain.Species.entries.map { Look(it.body, it.accent, species = it) })

    /** Stroked three hundred times (#16): the fluff, on the light glass of the clean-up as well as the dark nook. */
    @Test fun cuddly() {
        val looks = app.rustle.domain.Species.entries.map { Look(it.body, it.accent, setOf(Trait.CUDDLY), setOf("cap"), species = it) }
        sheet("cuddly", looks, Pose.SUN)
        Art.still = true
        val cols = 4
        val b = Buf(cols * (Critter.W + 4), (looks.size + cols - 1) / cols * (Critter.H + 4))
        b.d.fill(0xFFA8C8E0.toInt())
        looks.forEachIndexed { i, l -> b.blit(Critter.draw(l, Pose.SUN, 120), (i % cols) * (Critter.W + 4) + 2, (i / cols) * (Critter.H + 4) + 2) }
        save(b, "cuddly-light", 5)
    }

    /** Every kind in a row: poses, then other colours, patterns, traits and clothes. */
    @Test fun kinds() {
        Art.still = true
        val cols: List<(app.rustle.domain.Species) -> Pair<Look, Pose>> = listOf(
            { s -> Look(s.body, s.accent, species = s) to Pose.IDLE },
            { s -> Look(s.body, s.accent, species = s) to Pose.SLEEP },
            { s -> Look(s.body, s.accent, species = s) to Pose.WARM },
            { s -> Look(s.body, s.accent, species = s) to Pose.DIZZY },
            { s -> Look(s.body, s.accent, species = s) to Pose.COLD },
            { s -> Look(s.body, s.accent, species = s) to Pose.HUNGRY },
            { s -> Look(0x7AB8A0, 0xE0F4E8, species = s, marks = app.rustle.domain.Marks.SPOTS) to Pose.IDLE },
            { s -> Look(0x4A4048, 0xC8B8C0, species = s, marks = app.rustle.domain.Marks.MASK, wear = setOf("scarf", "cap")) to Pose.IDLE },
            { s -> Look(0xA890C8, 0xF0E4FA, species = s, marks = app.rustle.domain.Marks.STRIPES, wear = setOf("glasses", "tophat", "cape")) to Pose.HOT },
            { s -> Look(0xD87A5A, 0xF8D8B8, species = s, marks = app.rustle.domain.Marks.SOCKS, wear = setOf("backpack", "bowtie", "crown"), traits = Trait.entries.toSet()) to Pose.SUN },
            { s -> Look(0x6A88B8, 0xDCE8F8, species = s, marks = app.rustle.domain.Marks.PATCH) to Pose.SLEEP },
        )
        val all = app.rustle.domain.Species.entries
        val b = Buf(cols.size * (Critter.W + 2) + 2, all.size * (Critter.H + 2) + 2)
        b.d.fill(0xFF1E4A3A.toInt())
        all.forEachIndexed { r, s -> cols.forEachIndexed { c, f -> val (l, p) = f(s); b.blit(Critter.draw(l, p, 40), 2 + c * (Critter.W + 2), 2 + r * (Critter.H + 2)) } }
        save(b, "kinds", 3)
    }

    @Test fun marks() = sheet("marks", app.rustle.domain.Marks.entries.map { Look(0xC8946A, 0xF2DCC0, marks = it) } + app.rustle.domain.Marks.entries.take(2).map { Look(0x8A8A92, 0xE8E8EE, species = app.rustle.domain.Species.CAT, marks = it) })

    @Test fun wear() = sheet("wear", app.rustle.domain.Catalog.builds.filter { it.kind == app.rustle.domain.Kind.WEAR }.map { Look(0xC8946A, 0xF2DCC0, wear = setOf(it.key)) })

    @Test fun furniture() {
        scene("front1", 15f, built = all + setOf("map", "armchair", "fern", "musicbox", "snowglobe") - setOf("picture", "plant", "telescope"))
        scene("front2", 21f, built = all + setOf("mirror", "gramophone", "radio") - setOf("picture"))
        scene("front3", 11f, built = all + setOf("pouf", "aquarium"))
    }

    @Test fun weather() {
        scene("wx_rain", 14f, wx = app.rustle.domain.Wx.RAIN)
        scene("wx_snow", 12f, wx = app.rustle.domain.Wx.SNOW)
        scene("wx_fog", 10f, wx = app.rustle.domain.Wx.FOG)
        scene("wx_storm", 22.5f, wx = app.rustle.domain.Wx.STORM)
    }

    /** Each kind at home: by day, walking, and asleep in bed, as the app shows them. */
    @Test fun atHome() {
        Art.still = true
        val kinds = app.rustle.domain.Species.entries
        val b = Buf(Nook.W * 3, Nook.H * kinds.size)
        val one = Buf(Nook.W, Nook.H)
        kinds.forEachIndexed { r, sp ->
            val l = Look(sp.body, sp.accent, species = sp, wear = setOf("scarf"))
            listOf(Pose.IDLE to 13f, Pose.WARM to 20f, Pose.SLEEP to 1f).forEachIndexed { c, (p, hr) ->
                Nook.draw(one, NookScene(l, p, 70, true, hr, false, false, false, all, listOf("key_diary"), 10), 40)
                b.blit(one, c * Nook.W, r * Nook.H)
            }
        }
        save(b, "athome", 2)
    }

    /** Every kind moving: breathing, steps and the jump when stroked, frame by frame. */
    @Test fun frames() {
        Art.still = false
        val kinds = app.rustle.domain.Species.entries
        val ticks = listOf(0, 11, 22, 33, 47, 66, 90, 120)
        val b = Buf(ticks.size * 2 * (Critter.W + 2), kinds.size * (Critter.H + 2))
        b.d.fill(0xFF1E4A3A.toInt())
        kinds.forEachIndexed { r, sp ->
            val l = Look(sp.body, sp.accent, species = sp)
            ticks.forEachIndexed { i, t ->
                b.blit(Critter.draw(l, Pose.IDLE, t, step = if (i % 2 == 0) 1 else -1), (2 * i) * (Critter.W + 2), r * (Critter.H + 2))
                b.blit(Critter.draw(l, Pose.IDLE, t, petted = true, squash = listOf(-.12, -.06, .07, .14)[i % 4]), (2 * i + 1) * (Critter.W + 2), r * (Critter.H + 2))
            }
        }
        Art.still = true
        save(b, "frames", 2)
    }

    /** Tick after tick on the home screen, the way it moves: for catching seams and wear that lags behind. */
    @Test fun walk() {
        Art.still = false
        val l = Look(app.rustle.domain.Species.OWL.body, app.rustle.domain.Species.OWL.accent, species = app.rustle.domain.Species.OWL, wear = setOf("tophat", "scarf"))
        val one = Buf(Nook.W, Nook.H)
        val ticks = (0 until 48).map { 300 + it * 3 }
        val cw = 64; val ch = 56
        val b = Buf(cw * 8, ch * 6)
        ticks.forEachIndexed { i, t ->
            Nook.draw(one, NookScene(l, Pose.IDLE, 70, true, 13f, false, false, false, all, listOf("key_diary"), 10), t)
            val x0 = Nook.spot(NookScene(l, Pose.IDLE, 70, true, 13f, false, false, false, all, emptyList(), 10), t) - 8
            for (y in 0 until ch) for (x in 0 until cw) b.d[(i / 8 * ch + y) * b.w + i % 8 * cw + x] = one.get(x0 + x, Nook.FLOOR - 50 + y)
        }
        Art.still = true
        save(b, "walk", 4)
    }

    @Test fun critter() {
        Art.still = true
        val poses = listOf(Pose.IDLE, Pose.WARM, Pose.SLEEP, Pose.COLD, Pose.HUNGRY, Pose.DIZZY, Pose.DARK, Pose.HOT)
        val b = Buf(Critter.W * poses.size + 2 * poses.size, Critter.H + 4)
        b.d.fill(0xFF1E4A3A.toInt())
        poses.forEachIndexed { i, p -> b.blit(Critter.draw(look, p, 40), i * (Critter.W + 2) + 1, 2) }
        save(b, "critter", 6)
    }
}
