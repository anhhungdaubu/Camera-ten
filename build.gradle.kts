plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.cameratime.app"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.cameratime.app"
        minSdk = 26
        targetSdk = 37
        versionCode = 2
        versionName = "1.1"
    }
}

dependencies {
    val camerax = "1.5.1"
    val media3 = "1.6.1"

    implementation("androidx.core:core-ktx:1.16.0")
    implementation("androidx.activity:activity-ktx:1.10.1")

    implementation("androidx.camera:camera-core:$camerax")
    implementation("androidx.camera:camera-camera2:$camerax")
    implementation("androidx.camera:camera-lifecycle:$camerax")
    implementation("androidx.camera:camera-video:$camerax")
    implementation("androidx.camera:camera-view:$camerax")

    // Media3 dùng để ghép chữ trực tiếp vào từng khung hình MP4 sau khi quay.
    implementation("androidx.media3:media3-common:$media3")
    implementation("androidx.media3:media3-effect:$media3")
    implementation("androidx.media3:media3-transformer:$media3")
}
