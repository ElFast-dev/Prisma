plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.jcw.prisma"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    defaultConfig {
        applicationId = "com.jcw.prisma"

        // Provisional: DEC-021 remains pending. Compose 1.12.1 requires API 23.
        minSdk = 23

        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0-alpha.1"
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.compose.material3)
    implementation(libs.datastore.preferences)
    implementation(libs.lifecycle.runtime.compose)
    implementation(libs.androidx.compose.ui.tooling.preview)

    // Temporary TEC-004 compatibility probe; do not merge these dependencies.
    implementation(libs.room2.runtime)
    ksp(libs.room2.compiler)
    implementation(libs.room3.runtime)
    ksp(libs.room3.compiler)

    debugImplementation(libs.androidx.compose.ui.tooling)

}
