package app.notknownn.patches.batteryguru

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.notknownn.patches.batteryguru.Constants.COMPATIBILITY_BATTERY_GURU

@Suppress("unused")
val premiumPatch = patch(
    name = "Enable premium",
    description = "Unlocks premium features and disables ads.",
    default = true
) {
    compatibleWith(COMPATIBILITY_BATTERY_GURU)

    execute {
        PremiumSetterFingerprint.method.addInstructions(
            0,
            """
                sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
                iget-object p0, p0, Lm26;->p:La55;
                invoke-virtual {p0, p1}, La55;->g(Ljava/lang/Object;)V
                return-void
            """
        )

        AdsGateFingerprint.method.addInstructions(
            0,
            """
                const/4 p2, 0x0
            """
        )
    }
}
