use jni::JNIEnv;
use jni::objects::{JClass, JString};
use jni::sys::jstring;

/// Expose fungsi JNI untuk Android
#[no_mangle]
pub unsafe extern "system" fn Java_com_baguzzz_btmouse_NativeBridge_processMouseInput<'local>(
    mut env: JNIEnv<'local>,
    _class: JClass<'local>,
    input: JString<'local>,
) -> jstring {
    // 1. Baca string dari Kotlin/Java
    let java_str: String = env
        .get_string(&input)
        .expect("Gagal membaca JString dari Kotlin")
        .into();

    // 2. Eksekusi logika bisnis mouse di Rust
    let response = format!("[Rust Core Engine] Event Mouse Berhasil Diproses: {}", java_str);

    // 3. Kembalikan string hasil ke Kotlin
    let output = env
        .new_string(response)
        .expect("Gagal membuat JString baru");

    output.into_raw()
}
