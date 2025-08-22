plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.coretechexpensetracker"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.coretechexpensetracker"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17

    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)


    implementation ("androidx.recyclerview:recyclerview:1.4.0")
    implementation ("androidx.core:core-ktx:1.17.0")   // fine for Java projects too

    // Lifecycle / MVVM
    implementation ("androidx.lifecycle:lifecycle-viewmodel:2.9.2")
    implementation ("androidx.lifecycle:lifecycle-livedata:2.9.2")
    implementation ("androidx.lifecycle:lifecycle-runtime:2.9.2")

    // Room (Java)
    implementation ("androidx.room:room-runtime:2.7.2")
    annotationProcessor ("androidx.room:room-compiler:2.7.2")

    // Charts
    implementation ("com.github.PhilJay:MPAndroidChart:v3.1.0")

    // Desugaring for java.time on API < 26
    coreLibraryDesugaring ("com.android.tools:desugar_jdk_libs:2.1.5")













}