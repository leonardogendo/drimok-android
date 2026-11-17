plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "io.github.leonardogendo.drimok.core.domain"

    compileSdk {
        version = release(37)
    }

    defaultConfig {
        minSdk = 26
    }
}

dependencies {
    api(project(":core:model"))
}