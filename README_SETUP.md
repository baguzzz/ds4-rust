# Panduan Integrasi Rust pada BT Mouse App (ds4-rust)

Arsip ini berisi struktur berkas lengkap untuk menambahkan komponen Rust native ke modul `bt-mouse-app` pada proyek Android.

## Struktur Berkas
- `.github/workflows/build-apk.yml`: Otomatisasi CI/CD remote GitHub Actions untuk build APK.
- `rust/Cargo.toml`: Root Rust Workspace.
- `rust/android_binding/Cargo.toml`: Konfigurasi crate `cdylib` JNI binding.
- `rust/android_binding/src/lib.rs`: Kode Rust JNI bridge.
- `bt-mouse-app/src/main/java/com/baguzzz/btmouse/NativeBridge.kt`: Class Kotlin loader `libandroid_binding.so`.
- `bt-mouse-app/src/main/java/com/baguzzz/btmouse/MainActivity.kt`: Contoh integrasi UI Kotlin.
- `bt-mouse-app/build.gradle.kts`: Gradle build script dengan custom task `buildRust`.

## Cara Menggunakan
1. Ekstrak isi ZIP ini ke root repositori `ds4-rust` Anda.
2. Push perubahan ke GitHub.
3. Alur kerja GitHub Actions akan berjalan secara otomatis di tab **Actions** untuk menghasilkan APK.
