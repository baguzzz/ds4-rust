package com.baguzzz.btmouse

object NativeBridge {
    init {
        System.loadLibrary("android_binding")
    }

    external fun processMouseInput(input: String): String
    external fun processTouch(dx: Float, dy: Float, buttons: Int, wheel: Int): ByteArray
}
