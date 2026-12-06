package com.yalantis.ucrop.d;

import android.view.MotionEvent;

/* JADX INFO: compiled from: RotationGestureDetector.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {
    private float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f5550b;
    private float c;
    private float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5551e = -1;
    private int f = -1;
    private float g;
    private boolean h;
    private a i;

    /* JADX INFO: compiled from: RotationGestureDetector.java */
    public interface a {
        boolean a(h hVar);
    }

    /* JADX INFO: compiled from: RotationGestureDetector.java */
    public static class b implements a {
    }

    public h(a aVar) {
        this.i = aVar;
    }

    private float a(float f, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        return b((float) Math.toDegrees((float) Math.atan2(f3 - f5, f - f4)), (float) Math.toDegrees((float) Math.atan2(f7 - f9, f6 - f8)));
    }

    private float b(float f, float f3) {
        float f4 = (f3 % 360.0f) - (f % 360.0f);
        this.g = f4;
        if (f4 < -180.0f) {
            this.g = f4 + 360.0f;
        } else if (f4 > 180.0f) {
            this.g = f4 - 360.0f;
        }
        return this.g;
    }

    public float c() {
        return this.g;
    }

    public boolean d(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c = motionEvent.getX();
            this.d = motionEvent.getY();
            this.f5551e = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
            this.g = 0.0f;
            this.h = true;
        } else if (actionMasked == 1) {
            this.f5551e = -1;
        } else if (actionMasked != 2) {
            if (actionMasked == 5) {
                this.a = motionEvent.getX();
                this.f5550b = motionEvent.getY();
                this.f = motionEvent.findPointerIndex(motionEvent.getPointerId(motionEvent.getActionIndex()));
                this.g = 0.0f;
                this.h = true;
            } else if (actionMasked == 6) {
                this.f = -1;
            }
        } else if (this.f5551e != -1 && this.f != -1 && motionEvent.getPointerCount() > this.f) {
            float x = motionEvent.getX(this.f5551e);
            float y = motionEvent.getY(this.f5551e);
            float x2 = motionEvent.getX(this.f);
            float y2 = motionEvent.getY(this.f);
            if (this.h) {
                this.g = 0.0f;
                this.h = false;
            } else {
                a(this.a, this.f5550b, this.c, this.d, x2, y2, x, y);
            }
            a aVar = this.i;
            if (aVar != null) {
                aVar.a(this);
            }
            this.a = x2;
            this.f5550b = y2;
            this.c = x;
            this.d = y;
        }
        return true;
    }
}
