plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "io.github.leonardogendo.drimok.core.data"

    compileSdk {
        version = release(37)
    }

    defaultConfig {
        minSdk = 26
    }
}

dependencies {
    implementation(project(":core:domain"))
    implementation(project(":core:model"))
    implementation(project(":core:database"))
}