plugins {
    `common-module-app`
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
    alias(libs.plugins.jetbrains.kotlin.serialization)
}

android {
    namespace = "diy.apps.smshelper"

    defaultConfig {
        applicationId = "diy.apps.smshelper"
        providers.gradleProperty("ciVersionCode").orNull?.let { versionCode = it.toInt() }
        providers.gradleProperty("ciVersionName").orNull?.let { versionName = it }
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    // ================== 依赖的模块 ==================
    implementation(project(":tool"))
    implementation(project(":repositories"))

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.camera.camera2)
    implementation(libs.androidx.camera.lifecycle)
    implementation(libs.androidx.camera.view)
    implementation(libs.androidx.camera.mlkit.vision)
    implementation(libs.accompanist.permissions)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    // ================== Hilt ==================
    implementation(libs.hilt)
    ksp(libs.hilt.compiler)
    implementation(libs.hilt.navigation.compose)

    // ================== room ==================
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    ksp(libs.room.compiler)
    testImplementation(libs.room.testing)

    // ================== opt ==================
    implementation("com.github.bastiaanjansen:otp-java:2.1.0")

    // ================== nav3 ==================
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.lifecycle.viewmodel)
//    implementation(libs.androidx.navigation3.material3.adaptive)
    implementation(libs.kotlinx.serialization.core)

    // ================== serialization ==================
//    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")

    // ================= google 条形码api ======================
    implementation("com.google.mlkit:barcode-scanning:17.3.0")

}
