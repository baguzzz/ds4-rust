use jni::JNIEnv;
use jni::objects::{JClass, JString};
use jni::sys::{jbyteArray, jfloat, jint, jstring};

pub struct MouseState {
    pub sensitivity: f32,
}

impl MouseState {
    pub fn new(sensitivity: f32) -> Self {
        Self { sensitivity }
    }

    pub fn calculate_hid_report(&self, dx: f32, dy: f32, buttons: u8, wheel: i8) -> [u8; 4] {
        let scaled_x = (dx * self.sensitivity).clamp(-127.0, 127.0) as i8;
        let scaled_y = (dy * self.sensitivity).clamp(-127.0, 127.0) as i8;

        [buttons, scaled_x as u8, scaled_y as u8, wheel as u8]
    }
}

static MOUSE_STATE: MouseState = MouseState { sensitivity: 1.2 };

#[no_mangle]
pub unsafe extern "system" fn Java_com_baguzzz_btmouse_NativeBridge_processMouseInput<'local>(
    mut env: JNIEnv<'local>,
    _class: JClass<'local>,
    input: JString<'local>,
) -> jstring {
    let java_str: String = env
        .get_string(&input)
        .expect("Gagal membaca JString")
        .into();

    let response = format!("[Rust Engine Active] Input diterima: {}", java_str);

    let output = env
        .new_string(response)
        .expect("Gagal membuat JString");

    output.into_raw()
}

#[no_mangle]
pub unsafe extern "system" fn Java_com_baguzzz_btmouse_NativeBridge_processTouch(
    env: JNIEnv,
    _class: JClass,
    dx: jfloat,
    dy: jfloat,
    buttons: jint,
    wheel: jint,
) -> jbyteArray {
    let report = MOUSE_STATE.calculate_hid_report(dx, dy, buttons as u8, wheel as i8);
    
    let output = env.new_byte_array(4).expect("Gagal membuat byte array");
    let i8_slice: &[i8] = unsafe { std::slice::from_raw_parts(report.as_ptr() as *const i8, 4) };
    env.set_byte_array_region(&output, 0, i8_slice).expect("Gagal mengisi byte array");
    
    output.into_raw()
}
