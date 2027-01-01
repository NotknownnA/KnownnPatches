package app.notknownn.patches.batteryguru

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.notknownn.patches.batteryguru.Constants.COMPATIBILITY_BATTERY_GURU
import app.notknownn.patches.batteryguru.Constants.FROZEN_CATEGORY
import app.notknownn.patches.batteryguru.Constants.TARGET_VERSION

@Suppress("unused")
val updateCheckPatch = patch(
    name = "Remove update checks",
    description = "Disables the in-app update check: no version lookup and no update prompt " +
        "(the manual \"Check for updates\" button reports the app as up to date).",
    default = true
) {
    category(FROZEN_CATEGORY)
    compatibleWith(COMPATIBILITY_BATTERY_GURU)

    execute {
        val matches = UpdateFetcherFingerprint.matchAllOrNull()
            ?: throw PatchException("Could not find the Battery Guru update version fetcher.")
        if (matches.size != 1) {
            throw PatchException(
                "Expected exactly one Battery Guru update version fetcher, found ${matches.size}."
            )
        }
        val fetcher = matches.single().method

        // Hand the version comparison the running version instead of fetching the latest one. Both
        // the startup check and the manual "Check for updates" button go through this fetcher, so
        // the check resolves as up to date without any network request or update prompt.
        fetcher.addInstructions(
            0,
            """
                const-string p0, "$TARGET_VERSION"
                return-object p0
            """
        )
    }
}
