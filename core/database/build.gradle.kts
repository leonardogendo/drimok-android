plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "io.github.leonardogendo.drimok.core.database"

    compileSdk {
        version = release(37)
    }

    defaultConfig {
        minSdk = 26
    }
}
