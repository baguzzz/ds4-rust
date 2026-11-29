package com.example.btmouse;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

public class TouchpadView extends View {

    public interface OnTouchpadListener {
        void onMove(int dx, int dy);
    }

    private static final float SENSITIVITY = 1.5f;

    private float lastX;
    private float lastY;
    private float accumulatedX;
    private float accumulatedY;
    private float downX;
    private float downY;
    private int touchSlop;
    private long downTime;
    private boolean moved;
    private OnTouchpadListener listener;

    public TouchpadView(Context context) {
        super(context);
        init();
    }

    public TouchpadView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        setClickable(true);
    }

    public void setOnTouchpadListener(OnTouchpadListener listener) {
        this.listener = listener;
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                lastX = event.getX();
                lastY = event.getY();
                downX = lastX;
                downY = lastY;
                downTime = event.getEventTime();
                moved = false;
                accumulatedX = 0;
                accumulatedY = 0;
                return true;

            case MotionEvent.ACTION_MOVE:
                float x = event.getX();
                float y = event.getY();

                float movedX = x - downX;
                float movedY = y - downY;
                if (movedX * movedX + movedY * movedY
                        > touchSlop * touchSlop) {
                    moved = true;
                }

                float dx = (x - lastX) / SENSITIVITY;
                float dy = (y - lastY) / SENSITIVITY;

                accumulatedX += dx;
                accumulatedY += dy;

                int sendX = (int) accumulatedX;
                int sendY = (int) accumulatedY;

                if ((sendX != 0 || sendY != 0) && listener != null) {
                    listener.onMove(sendX, sendY);
                    accumulatedX -= sendX;
                    accumulatedY -= sendY;
                }

                lastX = x;
                lastY = y;
                return true;

            case MotionEvent.ACTION_UP:
                if (!moved
                        && event.getEventTime() - downTime
                        <= ViewConfiguration.getLongPressTimeout()) {
                    performClick();
                }
                return true;

            case MotionEvent.ACTION_CANCEL:
                return true;

            default:
                return super.onTouchEvent(event);
        }
    }

    @Override
    public boolean performClick() {
        super.performClick();
        return true;
    }
}