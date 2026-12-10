package app.notknownn.patches.accuweather

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    // Add a new verified build here; every entry must be validated against a pristine decompile.
    private val SUPPORTED_VERSIONS = listOf("21.2.1-1-rc")

    val COMPATIBILITY_ACCUWEATHER = Compatibility(
        name = "AccuWeather",
        packageName = "com.accuweather.android",
        // Base + config split set (com.accuweather.android-210201001.apks).
        apkFileType = ApkFileType.APKS,
        // res/values/colors.xml:86 colorOrange = #f05514 (AccuWeather brand accent).
        appIconColor = 0xF05514,
        targets = SUPPORTED_VERSIONS.map { version ->
            AppTarget(
                version = version,
                // apktool.yml declares minSdkVersion 32, so this matches the APK.
                minSdk = 32
            )
        }
    )
}
