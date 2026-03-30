plugins {
    alias(libs.plugins.custom.android.library)
    alias(libs.plugins.custom.android.library.compose)
}

android {
    namespace = "com.yu.hu.bletools.feature.scan"
}

dependencies {
    implementation(projects.domain)
}