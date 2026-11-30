package com.baguzzz.btmouse

object NativeBridge {
    init {
        // Memuat berkas libandroid_binding.so yang dihasilkan oleh cargo-ndk
        System.loadLibrary("android_binding")
    }

    /**
     * Memanggil fungsi native Rust untuk memproses input mouse.
     */
    external fun processMouseInput(input: String): String
}
