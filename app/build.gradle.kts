plugins { id("com.android.application") }

android {
    namespace = "com.sekhar.volumeextender"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.sekhar.volumeextender"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
    buildTypes { release { isMinifyEnabled = false } }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("com.google.android.material:material:1.13.0")
    implementation("androidx.core:core:1.17.0")
}
