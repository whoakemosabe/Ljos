package app.ljos.model

import app.ljos.L

/** The app's wording for a score band; the band itself comes from core. */
fun Chance.label(): String = when (this) {
    Chance.EXCELLENT -> L.t("Excellent", "Frábærar líkur")
    Chance.GOOD -> L.t("Good chance", "Góðar líkur")
    Chance.POSSIBLE -> L.t("Possible", "Mögulegt")
    Chance.UNLIKELY -> L.t("Unlikely", "Ólíklegt")
    Chance.NOT_TONIGHT -> L.t("Not tonight", "Ekki í kvöld")
    Chance.NOT_YET -> L.t("Not yet", "Ekki enn")
}

/** Same call sites as before the core split: `Model.label(score)`. */
fun Model.label(score: Int): String = chance(score).label()

/** The best hour still to come tonight, after the hour that starts at [hourStart]. */
fun Night.bestAfter(hourStart: Long): HourScore? = Model.bestAfter(this, hourStart)

/** Wording under the big number; the rule lives in core ([Model.heroChance]). */
fun Model.headline(shown: HourScore, night: Night?, isNow: Boolean): String = heroChance(shown, night, isNow).label()
