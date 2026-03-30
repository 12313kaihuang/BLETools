plugins {
    alias(libs.plugins.custom.android.application)
    alias(libs.plugins.custom.android.application.compose)
}

android {
    namespace = "com.yu.hu.bletools"

    defaultConfig {
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        debug {
            isDebuggable = true // 可调试
            isMinifyEnabled = false // 不混淆
            //https://developer.android.com/topic/performance/app-optimization/customize-which-resources-to-keep?utm_source=android-studio&hl=zh-cn
            isShrinkResources = false // 是否移除无用资源
        }

        release {
            isDebuggable = false
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

dependencies {
    implementation(projects.core.ui)
    implementation(projects.feature.scan)
}