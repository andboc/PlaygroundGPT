plugins { alias(libs.plugins.android.library); alias(libs.plugins.kotlin.android); alias(libs.plugins.kotlin.kapt); alias(libs.plugins.hilt) }
android { namespace = "com.meditrac.feature.add.medication"; compileSdk = 35; defaultConfig { minSdk = 26 }; buildFeatures { compose = true }; composeOptions { kotlinCompilerExtensionVersion = "1.5.14" }; kotlinOptions { jvmTarget = "17" } }
dependencies {
    implementation(project(":core-common"))
    implementation(project(":core-designsystem"))
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.hilt.navigation.compose)
    implementation(libs.com.google.dagger.hilt.android)
    kapt(libs.com.google.dagger.hilt.compiler)
}
