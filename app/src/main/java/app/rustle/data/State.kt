package app.rustle.data

import app.rustle.domain.District
import app.rustle.domain.Grade

const val MIN = 60_000L
const val HOUR = 60 * MIN
const val DAY = 24 * HOUR

/**
 * An outing under way. [minutes] is the planned length, 0 for "until you pick up the phone".
 * [unlockAt] is when the phone was last unlocked (0 while it lies locked); [peekMs] adds up the unlocked time.
 * [ended] is set when he turned back or arrived; the finds are rolled when they are taken.
 */
data class Trip(
    val district: District,
    val start: Long,
    val minutes: Int,
    val peekMs: Long = 0,
    val unlockAt: Long = 0,
    val ended: Long = 0,
    val cut: Boolean = false,
) {
    val due: Long get() = if (minutes > 0) start + minutes * MIN else 0
    fun over(now: Long) = ended > 0 || (minutes > 0 && now >= due)
    fun endAt(now: Long) = when { ended > 0 -> ended; minutes > 0 && now >= due -> due; else -> now }
    /** Unlocked time he lets pass before turning back: a tenth of the way, at least two minutes, plus three to put the phone down. */
    val allowance: Long get() = maxOf(2 * MIN, minutes * MIN / 10) + 3 * MIN

    /** Unlocked time so far, counting the unlock going on now. */
    fun peek(now: Long) = peekMs + if (unlockAt > 0) now - unlockAt else 0
}

/**
 * A night on the stove: from "to bed" to the first unlock of the morning. He falls asleep once the phone is put
 * down: [downAt] is when the screen last went dark before that, and [settled] when the first quiet spell of
 * [app.rustle.domain.Nights.SETTLE] began (0 until then). Unlocked time only counts against the night after it (#7).
 */
data class Night(
    val start: Long,
    val charging: Boolean,
    val peekMs: Long = 0,
    val unlockAt: Long = 0,
    val ended: Long = 0,
    val downAt: Long = 0,
    val settled: Long = 0,
)

data class TripLog(val at: Long, val district: District, val minutes: Int, val cut: Boolean, val finds: List<String>, val line: Int)

data class NightLog(val at: Long, val hours: Float, val peekMin: Int, val grade: Grade, val find: String?)

data class State(
    val onboarded: Boolean = false,
    val name: String = "",
    /** Fur and the second colour (ears, tail tip), as 0xRRGGBB. */
    val body: Int = 0xC8946A,
    val accent: Int = 0xF0D8B8,
    val started: Long = 0,
    val full: Double = 70.0,
    val fullAt: Long = 0,
    val mood: Double = 70.0,
    val moodAt: Long = 0,
    /** Finds in hand by key, and when each kind was first found. */
    val inv: Map<String, Int> = emptyMap(),
    val seen: Map<String, Long> = emptyMap(),
    val built: Set<String> = emptySet(),
    /** What he wears from what was made. */
    val wear: Set<String> = emptySet(),
    val trip: Trip? = null,
    val night: Night? = null,
    val trips: List<TripLog> = emptyList(),
    val nights: List<NightLog> = emptyList(),
    val pets: Int = 0,
    val petDay: Long = 0,
    val petToday: Int = 0,
    val gameDay: Long = 0,
    val gameToday: Int = 0,
    val dishes: Int = 0,
    val notifAsked: Boolean = false,
    /** Screens whose first-visit explanation has been read. */
    val tips: Set<String> = emptySet(),
    /** What kind of creature he is and the pattern on his fur ([app.rustle.domain.Species], [app.rustle.domain.Marks] names). */
    val species: String = "MOUSE",
    val marks: String = "NONE",
    /** The thing chosen for each place in the nook, by [app.rustle.domain.Slot] name. */
    val place: Map<String, String> = emptyMap(),
    /** Achievements and when each was earned. */
    val feats: Map<String, Long> = emptyMap(),
    /** Days (epoch days) on which he was looked after: fed, stroked, sent out, put to bed. */
    val careDays: Set<Long> = emptySet(),
    /** The last morning he was greeted, and how many mornings in all. */
    val morningDay: Long = 0,
    val mornings: Int = 0,
    val gamesWon: Int = 0,
    /** How many times each dish was cooked. */
    val cooked: Map<String, Int> = emptyMap(),
    /** Long outings since the last wonder. */
    val dryLong: Int = 0,
    /** Weekly requests handed in, by key, and when. */
    val requests: Map<String, Long> = emptyMap(),
    /** "system", "dark" or "light", and the background hue ([app.rustle.ui.theme.Hue] name). */
    val theme: String = "system",
    val hue: String = "GREEN",
    /** The window's place, rounded to about a kilometre; NaN until it is known. */
    val lat: Double = Double.NaN,
    val lon: Double = Double.NaN,
    val placeName: String = "",
    /** Whether the window shows real weather, and whether we have asked for the location yet. */
    val weatherOn: Boolean = true,
    val locAsked: Boolean = false,
    /** The last weather answer: a [app.rustle.domain.Wx] name, degrees, and when it came. */
    val wx: String = "",
    val temp: Int = Int.MIN_VALUE,
    val wxAt: Long = 0,
    /** Cloths sewn and not yet worn out, the last spring-clean and how many there were (#1). */
    val cloths: Int = 0,
    val cleanAt: Long = 0,
    val cleans: Int = 0,
    /** A trip into the Net under way (its start, 0 when home), the day of the last one, and how many in all (#1). */
    val netAt: Long = 0,
    val netDay: Long = 0,
    val netTrips: Int = 0,
    /** The place and length last chosen on the outings screen: the widget sends him there (#4). */
    val pickD: String = "",
    val pickMin: Int = -1,
    /** Dishes cooked ahead and put by in the pantry, by key (#3). */
    val larder: Map<String, Int> = emptyMap(),
    /** Where the last one of each find went (#18), by key: "eat", "dish:<key>", "build:<key>", "ask" or "cloth", a bar and when. */
    val used: Map<String, String> = emptyMap(),
    /** The lamp switched by hand (#13): on or off, and when; it goes back to switching itself after [LAMP_HOLD]. */
    val lampOn: Boolean = false,
    val lampAt: Long = 0,
) {
    /** The lamp as switched by hand, or null when it switches itself. */
    fun lamp(now: Long): Boolean? = lampOn.takeIf { lampAt > 0 && now - lampAt < LAMP_HOLD }

    /** Notes [what] took every find there is less of now than in [before] (#18), so the shelf can say where it went. */
    fun usedFrom(before: Map<String, Int>, what: String, now: Long): State {
        val gone = before.filter { (k, n) -> (inv[k] ?: 0) < n }.keys
        return if (gone.isEmpty()) this else copy(used = used + gone.associateWith { "$what|$now" })
    }
}

/** How long a lamp switched by hand stays as it was put. */
const val LAMP_HOLD = 6 * HOUR
