package app.ljos.model

import app.ljos.L

/** The app's wording for a score band; the band itself comes from core. */
fun Chance.label(): String = when (this) {
    Chance.EXCELLENT -> L.t("Excellent", "Frábærar líkur")
    Chance.GOOD -> L.t("Good chance", "Góðar líkur")
    Chance.POSSIBLE -> L.t("Possible", "Mögulegt")
    Chance.UNLIKELY -> L.t("Unlikely", "Ólíklegt")
    Chance.NOT_TONIGHT -> L.t("Not tonight", "Ekki í kvöld")
}

/** Same call sites as before the core split: `Model.label(score)`. */
fun Model.label(score: Int): String = chance(score).label()

/** The best hour still to come tonight, after the hour that starts at [hourStart]. */
fun Night.bestAfter(hourStart: Long): HourScore? = hours.filter { it.time > hourStart }.maxByOrNull { it.score }

/**
 * Wording under the big number. Once it's dark the number is the hour we're in, so a low hour
 * must not say "Not tonight" (or "Unlikely") when a later hour tonight is clearly better: say "Not yet".
 */
fun Model.headline(shown: HourScore, night: Night?, isNow: Boolean): String {
    val c = chance(shown.score)
    if (isNow && night != null && (c == Chance.NOT_TONIGHT || c == Chance.UNLIKELY)) {
        val later = night.bestAfter(shown.time)
        if (later != null && chance(later.score) < c && chance(later.score) <= Chance.POSSIBLE) {
            return L.t("Not yet", "Ekki enn")
        }
    }
    return c.label()
}
