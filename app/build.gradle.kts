plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "io.github.omar.nasheedbox"
    compileSdk = 36 

    defaultConfig {
        applicationId = "io.github.omar.nasheedbox"
        minSdk = 23 
        targetSdk = 36  
        versionCode = 1
        versionName = "1.0.0-alpha"
        
        vectorDrawables { 
            useSupportLibrary = true
        }
    }
    
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17 
        targetCompatibility = JavaVersion.VERSION_17 
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }

}

dependencies {

    implementation(libs.androidx.splashscreen)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.android.material)
    implementation(libs.androidx.startup.runtime)
    implementation(libs.androidx.interpolator)
    implementation(libs.androidx.media)
    implementation("androidx.transition:transition:1.5.1")
}
