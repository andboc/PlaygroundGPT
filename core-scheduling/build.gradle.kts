plugins { alias(libs.plugins.android.library); alias(libs.plugins.kotlin.android) }
android { namespace = "com.meditrac.core.scheduling"; compileSdk = 35; defaultConfig { minSdk = 26 }; kotlinOptions { jvmTarget = "17" } }
dependencies { implementation(libs.androidx.work.runtime.ktx) }
