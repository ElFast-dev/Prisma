// AGP 9.4.1 utiliza Kotlin integrado. Fijamos KGP 2.5.0, compatible con esta
// versión de AGP, para mantener el compilador alineado con el plugin de Compose.
buildscript {
    dependencies {
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:2.5.0")
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.ksp) apply false
}
