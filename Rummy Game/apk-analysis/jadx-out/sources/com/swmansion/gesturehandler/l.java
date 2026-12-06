package com.swmansion.gesturehandler;

import android.view.MotionEvent;

/* JADX INFO: compiled from: GestureUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l {
    public static final l a = new l();

    private l() {
    }

    public final float a(MotionEvent motionEvent, boolean z) {
        kotlin.u.d.l.e(motionEvent, "event");
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        int actionIndex = motionEvent.getActionMasked() == 6 ? motionEvent.getActionIndex() : -1;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount() - 1;
            if (pointerCount == actionIndex) {
                pointerCount--;
            }
            return motionEvent.getX(pointerCount) + rawX;
        }
        float x = 0.0f;
        int pointerCount2 = motionEvent.getPointerCount();
        int i = 0;
        if (pointerCount2 > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i + 1;
                if (i != actionIndex) {
                    x += motionEvent.getX(i) + rawX;
                    i2++;
                }
                if (i3 >= pointerCount2) {
                    break;
                }
                i = i3;
            }
            i = i2;
        }
        return x / i;
    }

    public final float b(MotionEvent motionEvent, boolean z) {
        kotlin.u.d.l.e(motionEvent, "event");
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        int actionIndex = motionEvent.getActionMasked() == 6 ? motionEvent.getActionIndex() : -1;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount() - 1;
            if (pointerCount == actionIndex) {
                pointerCount--;
            }
            return motionEvent.getY(pointerCount) + rawY;
        }
        float y = 0.0f;
        int pointerCount2 = motionEvent.getPointerCount();
        int i = 0;
        if (pointerCount2 > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i + 1;
                if (i != actionIndex) {
                    y += motionEvent.getY(i) + rawY;
                    i2++;
                }
                if (i3 >= pointerCount2) {
                    break;
                }
                i = i3;
            }
            i = i2;
        }
        return y / i;
    }
}
