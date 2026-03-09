plugins { alias(libs.plugins.android.library); alias(libs.plugins.kotlin.android); alias(libs.plugins.hilt); alias(libs.plugins.kotlin.kapt) }
android { namespace = "com.meditrac.data.drugcatalog"; compileSdk = 35; defaultConfig { minSdk = 26 }; kotlinOptions { jvmTarget = "17" } }
dependencies { implementation(project(":core-common")); implementation(libs.com.google.dagger.hilt.android); kapt(libs.com.google.dagger.hilt.compiler) }
