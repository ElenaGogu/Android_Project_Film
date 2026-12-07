// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
//frag
    id("androidx.navigation.safeargs.kotlin") version "2.9.6" apply false
//firbose
    id("com.google.gms.google-services") version "4.6.0" apply false
}