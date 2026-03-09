plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.hilt)
}
android { namespace = "com.meditrac.core.database"; compileSdk = 35; defaultConfig { minSdk = 26 }; kotlinOptions { jvmTarget = "17" } }
dependencies {
    implementation(project(":core-common"))
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    kapt(libs.androidx.room.compiler)
    implementation(libs.com.google.dagger.hilt.android)
    kapt(libs.com.google.dagger.hilt.compiler)
}
kapt { correctErrorTypes = true }
