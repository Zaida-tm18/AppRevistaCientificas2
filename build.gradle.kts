// Top-level build file where you can add configuration options common to all sub-projects/modules.
// Sube el compilador de Kotlin integrado en AGP a la versión declarada en libs.versions.toml.
buildscript {
    dependencies {
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:${libs.versions.kotlin.get()}")
    }
}
plugins {
    alias(libs.plugins.android.application) apply false
}