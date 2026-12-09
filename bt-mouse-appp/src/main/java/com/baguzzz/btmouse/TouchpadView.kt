package com.baguzzz.btmouse

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View

class TouchpadView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var lastX = 0f
    private var lastY = 0f
    
    var onMoveListener: ((ByteArray) -> Unit)? = null

    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                lastX = event.x
                lastY = event.y
            }
            MotionEvent.ACTION_MOVE -> {
                val dx = event.x - lastX
                val dy = event.y - lastY
                lastX = event.x
                lastY = event.y

                val hidReport = NativeBridge.processTouch(dx, dy, 0, 0)
                onMoveListener?.invoke(hidReport)
            }
        }
        return true
    }
}
