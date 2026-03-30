import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`  // 必须，表示这是 Kotlin DSL Gradle 插件工程
}

// 配置构建逻辑插件以目标 JDK 17
// 这与用于构建项目的 JDK 匹配，与设备上运行的内容无关
java {
    // 设置Java源代码和目标字节码的兼容性版本为Java 17
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
    }
}

// 声明构建逻辑模块的依赖
dependencies {
    // 添加Android Gradle插件依赖（仅编译时需要）
    compileOnly(libs.android.gradlePlugin)
    // 添加Kotlin Gradle插件依赖（仅编译时需要）
    compileOnly(libs.kotlin.gradlePlugin)
    // 添加KSP注解处理器插件依赖（仅编译时需要）
    compileOnly(libs.ksp.gradlePlugin)
    // 添加Room插件依赖（仅编译时需要）
    compileOnly(libs.room.gradlePlugin)
}

// 配置Gradle插件
gradlePlugin {
    plugins {
        // Android Application 插件
        register("androidApplication") {
            id = libs.plugins.custom.android.application.asProvider().get().pluginId  // 子模块引用的 ID
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("androidApplicationCompose") {
            id = libs.plugins.custom.android.application.compose.get().pluginId
            implementationClass = "AndroidApplicationComposeConventionPlugin"
        }
        // Android Library 插件
        register("androidLibrary") {
            id = libs.plugins.custom.android.library.asProvider().get().pluginId
            implementationClass = "AndroidLibraryConventionPlugin"
        }
        register("androidLibraryCompose") {
            id = libs.plugins.custom.android.library.compose.get().pluginId
            implementationClass = "AndroidLibraryComposeConventionPlugin"
        }
        // 模块通用插件
        register("androidRoom") {
            id = libs.plugins.custom.android.room.get().pluginId
            implementationClass = "AndroidRoomConventionPlugin"
        }
        register("kotlinSerialization") {
            id = libs.plugins.custom.kotlinSerialization.get().pluginId
            implementationClass = "KotlinSerializationConventionPlugin"
        }
        register("retrofit") {
            id = libs.plugins.custom.retrofit.get().pluginId
            implementationClass = "RetrofitConventionPlugin"
        }
        register("hilt") {
            id = libs.plugins.custom.hilt.get().pluginId
            implementationClass = "HiltConventionPlugin"
        }
    }

}