plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.baguzzz.btmouse"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.baguzzz.btmouse"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        ndk {
            abiFilters.addAll(setOf("arm64-v8a", "armeabi-v7a", "x86_64"))
        }
    }
compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

val buildRust = tasks.register<Exec>("buildRust") {
    description = "Mengompilasi pustaka Rust untuk target ABI Android"
    workingDir = file("../rust")

    val isWindows = org.gradle.nativeplatform.platform.internal.DefaultNativePlatform
        .getCurrentOperatingSystem().isWindows
    val cargoExec = if (isWindows) "cargo.exe" else "cargo"

    commandLine(
        cargoExec, "ndk",
        "-t", "arm64-v8a",
        "-t", "armeabi-v7a",
        "-t", "x86_64",
        "-o", "${projectDir}/src/main/jniLibs",
        "build",
        "--release"
    )
}

tasks.whenTaskAdded {
    if (name.startsWith("merge") && name.endsWith("JniLibFolders")) {
        dependsOn(buildRust)
    }
}

dependencies {
    implementation("com.google.android.material:material:1.11.0")
}
