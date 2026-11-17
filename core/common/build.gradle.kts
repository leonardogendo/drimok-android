plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "io.github.leonardogendo.drimok.core.common"

    compileSdk {
        version = release(37)
    }

    defaultConfig {
        minSdk = 26
    }
}
