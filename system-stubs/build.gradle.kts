plugins {
  alias(libs.plugins.android.library)
}

android {
  namespace = "dev.davidv.translator.systemstubs"
  compileSdk = 37
  buildToolsVersion = "37.0.0"
  defaultConfig {
    minSdk = 23
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
}
