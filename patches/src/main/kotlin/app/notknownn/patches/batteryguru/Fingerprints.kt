package app.notknownn.patches.batteryguru

import app.morphe.patcher.Fingerprint

object PremiumSetterFingerprint : Fingerprint(
    definingClass = "Lm26;",
    name = "t",
    parameters = listOf("Ljava/lang/Boolean;"),
)

object AdsGateFingerprint : Fingerprint(
    definingClass = "Lhb0;",
    name = "g",
    parameters = listOf("Ljava/lang/String;", "Z"),
)
