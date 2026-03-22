package com.bullet.surce.input;

import android.view.MotionEvent;

public class Joystick {

    public float startX, startY;
    public float x, y;
    public boolean active = false;

    public void onTouch(MotionEvent e) {
        x = e.getX();
        y = e.getY();

        switch (e.getAction()) {
            case MotionEvent.ACTION_DOWN:
                startX = x;
                startY = y;
                active = true;
                break;
            case MotionEvent.ACTION_UP:
                active = false;
                break;
        }
    }

    public float getDX() {
        return x - startX;
    }

    public float getDY() {
        return y - startY;
    }
}