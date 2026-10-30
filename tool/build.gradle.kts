plugins {
    `common-module-lib`
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
}
android {
    namespace = "diy.apps.smshelper.tool"
}

dependencies {
    // ================== Hilt ==================
    implementation(libs.hilt)
    ksp(libs.hilt.compiler)
    implementation(libs.hilt.navigation.compose)

    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}