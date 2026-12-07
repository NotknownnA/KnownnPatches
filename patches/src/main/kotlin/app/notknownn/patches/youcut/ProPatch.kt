package app.notknownn.patches.youcut

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.patch
import app.notknownn.patches.youcut.Constants.COMPATIBILITY_YOUCUT

@Suppress("unused")
val youcutProPatch = patch(
    name = "Enable pro",
    description = "Unlocks Pro features and removes ads and the export watermark on this device. " +
        "The purchase state sent to the server is unchanged.",
    default = true
) {
    compatibleWith(COMPATIBILITY_YOUCUT)

    execute {
        // billing/c.d(Context)Z - the entitlement truth source.
        // Prepending the return short-circuits all five OR-ed sources (SubscribePro,
        // com.camerasideas.trimmer.vip, User.expireType, SubscribeProOfHw, MMKV fup/redeem) and
        // every one of the 101 invoke sites, which is what unlocks premium filters/effects too.
        // The fallback fingerprint keeps the hook working if a literal moves out of the body.
        val proEntitlementMethod = ProEntitlementFingerprint.methodOrNull
            ?: ProEntitlementFallbackFingerprint.methodOrNull
            ?: throw PatchException("Could not find the YouCut entitlement check (billing/c.d).")

        proEntitlementMethod.addInstructions(
            0,
            """
                const/4 v0, 0x1
                return v0
            """
        )

        // BannerAds.b(ViewGroup, String)V - no banner is ever attached. Two of the five banner call
        // sites (AlbumWallPresenter.M and the R8 lambda in com/applovin/impl/X) consult neither
        // AdDeploy.e() nor billing/c.d, so the pro hook alone leaves them alive.
        val bannerLoadMethod = BannerLoadFingerprint.methodOrNull
            ?: BannerLoadFallbackFingerprint.methodOrNull
            ?: throw PatchException("Could not find the YouCut banner entry point (mobileads/c.b).")

        bannerLoadMethod.addInstructions(0, "return-void")
    }
}
