package app.notknownn.patches.batteryguru

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    // Add a new verified build here; every entry must be validated against a pristine decompile.
    // 2.5.1.6 ships two builds under the same versionName: Play (751) and the community build (753),
    // each with its own R8 mapping. Every fingerprint is structural so both resolve on one target.
    // Both are the same package with different versionCodes (Play 751 / community 753): switching
    // channels requires uninstalling first when moving from the higher-coded build to the lower.
    //
    // EOL (frozen): 2.5.1.7 moved the app to a new (Google-style) redesign that these patches do
    // not target. The legacy 2.5.1.6 build stays supported as-is; no new versions will be added
    // unless support for the redesign is resumed.
    private val SUPPORTED_VERSIONS = listOf("2.5.1.6")

    // The legacy target version the update-check patch reports as the running version.
    val TARGET_VERSION: String = SUPPORTED_VERSIONS.first()

    // Section the Battery Guru patches are grouped under in Manager, marking the set as frozen.
    const val FROZEN_CATEGORY = "Frozen (EOL) - 2.5.1.6 legacy"

    // Per-version note shown next to the 2.5.1.6 target.
    const val FROZEN_TARGET_NOTE =
        "Frozen legacy build (EOL): no newer versions unless support resumes"

    val COMPATIBILITY_BATTERY_GURU = Compatibility(
        name = "Battery Guru",
        packageName = "com.paget96.batteryguru",
        description = "Frozen (EOL): patches cover the legacy 2.5.1.6 design only. " +
            "2.5.1.7+ (new redesign) is not supported unless support resumes.",
        apkFileType = ApkFileType.APKS,
        appIconColor = 0x00C853,
        targets = SUPPORTED_VERSIONS.map { version ->
            AppTarget(
                version = version,
                minSdk = 32,
                description = FROZEN_TARGET_NOTE
            )
        }
    )
}
