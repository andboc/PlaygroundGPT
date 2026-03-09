plugins { alias(libs.plugins.android.library); alias(libs.plugins.kotlin.android) }
android { namespace = "com.meditrac.core.designsystem"; compileSdk = 35; defaultConfig { minSdk = 26 }; buildFeatures { compose = true }; composeOptions { kotlinCompilerExtensionVersion = "1.5.14" }; kotlinOptions { jvmTarget = "17" } }
dependencies {
    implementation(project(":core-common"))
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
}
