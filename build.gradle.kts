// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    // Declared here, applied in :shared — one Kotlin Gradle plugin for the whole build.
    alias(libs.plugins.kotlin.multiplatform) apply false
    alias(libs.plugins.android.kotlin.multiplatform.library) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    // Compose Multiplatform for :sharedUi (the APK's interface too, docs serie-4.x/26) and :desktopApp.
    alias(libs.plugins.compose.multiplatform) apply false
}
// NearsXMusic CI diagnostic: surface the real build error as a GitHub annotation
gradle.buildFinished {
    val f = failure
    if (f != null) {
        var msg = generateSequence(f) { it.cause }.joinToString(" <- ") { it.message ?: it.toString() }
        msg = msg.replace("%", "%25").replace("\n", "%0A").replace("\r", "%0D")
        println("::error title=NearsXBuild::" + msg.take(3000))
    }
}
