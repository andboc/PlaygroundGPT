plugins { alias(libs.plugins.android.library); alias(libs.plugins.kotlin.android) }
android { namespace = "com.meditrac.core.notifications"; compileSdk = 35; defaultConfig { minSdk = 26 }; kotlinOptions { jvmTarget = "17" } }
dependencies { implementation(libs.androidx.core.ktx); implementation(libs.androidx.work.runtime.ktx) }
