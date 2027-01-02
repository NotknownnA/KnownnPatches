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
    description = "Removes the app's update checks in both channel builds: the community in-app " +
        "updater (no version lookup, no update prompt; the manual \"Check for updates\" button " +
        "reports the app as up to date) and the Play build's Play Core in-app update response " +
        "(no update availability, no update flow, no \"downloaded an update\" prompt).",
    default = true
) {
    category(FROZEN_CATEGORY)
    compatibleWith(COMPATIBILITY_BATTERY_GURU)

    execute {
        // Community build (vc 753): the in-app updater fetches the latest version from
        // paget96projects.com. The Play build (vc 751) has no such fetcher, so 0 matches there.
        val fetchers = UpdateFetcherFingerprint.matchAllOrNull()
        if (fetchers != null && fetchers.size != 1) {
            throw PatchException(
                "Expected exactly one Battery Guru update version fetcher, found ${fetchers.size}."
            )
        }

        // Play build (vc 751): Play Core's in-app update response handler completes the
        // update-info Task from the Play Store `requestUpdateInfo` reply. The community build has
        // no Play Core app-update client, so 0 matches there.
        val callbacks = PlayUpdateCallbackFingerprint.matchAllOrNull()
        if (callbacks != null && callbacks.size != 1) {
            throw PatchException(
                "Expected exactly one Battery Guru Play update response handler, found ${callbacks.size}."
            )
        }

        if (fetchers == null && callbacks == null) {
            throw PatchException(
                "Found neither the community update version fetcher nor the Play update response handler."
            )
        }

        // Community: hand the version comparison the running version instead of fetching the latest
        // one. Both the startup check and the manual "Check for updates" button go through this
        // fetcher, so the check resolves as up to date without a network request or update prompt.
        fetchers?.single()?.method?.addInstructions(
            0,
            """
                const-string p0, "$TARGET_VERSION"
                return-object p0
            """
        )

        // Play: drop the Play Store update-info response. The app then never learns an update is
        // available or in progress, so it registers no install listener and opens no update flow.
        callbacks?.single()?.method?.addInstructions(0, "return-void")
    }
}
