package com.swmansion.gesturehandler;

import android.view.MotionEvent;

/* JADX INFO: compiled from: RotationGestureDetector.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u {
    private final a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5253b;
    private long c;
    private double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f5254e;
    private float f;
    private float g;
    private boolean h;
    private final int[] i = new int[2];

    /* JADX INFO: compiled from: RotationGestureDetector.kt */
    public interface a {
        void a(u uVar);

        boolean b(u uVar);

        boolean c(u uVar);
    }

    public u(a aVar) {
        this.a = aVar;
    }

    private final void a() {
        if (this.h) {
            this.h = false;
            a aVar = this.a;
            if (aVar == null) {
                return;
            }
            aVar.a(this);
        }
    }

    private final void g(MotionEvent motionEvent) {
        this.c = this.f5253b;
        this.f5253b = motionEvent.getEventTime();
        int iFindPointerIndex = motionEvent.findPointerIndex(this.i[0]);
        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.i[1]);
        float x = motionEvent.getX(iFindPointerIndex);
        float y = motionEvent.getY(iFindPointerIndex);
        float x2 = motionEvent.getX(iFindPointerIndex2);
        float y2 = motionEvent.getY(iFindPointerIndex2);
        this.f = (x + x2) * 0.5f;
        this.g = (y + y2) * 0.5f;
        double d = -Math.atan2(y2 - y, x2 - x);
        double d3 = Double.isNaN(this.d) ? 0.0d : this.d - d;
        this.f5254e = d3;
        this.d = d;
        if (d3 > 3.141592653589793d) {
            this.f5254e = d3 - 3.141592653589793d;
        } else if (d3 < -3.141592653589793d) {
            this.f5254e = d3 + 3.141592653589793d;
        }
        double d4 = this.f5254e;
        if (d4 > 1.5707963267948966d) {
            this.f5254e = d4 - 3.141592653589793d;
        } else if (d4 < -1.5707963267948966d) {
            this.f5254e = d4 + 3.141592653589793d;
        }
    }

    public final float b() {
        return this.f;
    }

    public final float c() {
        return this.g;
    }

    public final double d() {
        return this.f5254e;
    }

    public final long e() {
        return this.f5253b - this.c;
    }

    public final boolean f(MotionEvent motionEvent) {
        kotlin.u.d.l.e(motionEvent, "event");
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.h = false;
            this.i[0] = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.i[1] = -1;
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked != 5) {
                if (actionMasked == 6 && this.h) {
                    int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                    int[] iArr = this.i;
                    if (pointerId == iArr[0] || pointerId == iArr[1]) {
                        a();
                    }
                }
            } else if (!this.h) {
                this.i[1] = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.h = true;
                this.c = motionEvent.getEventTime();
                this.d = Double.NaN;
                g(motionEvent);
                a aVar = this.a;
                if (aVar != null) {
                    aVar.c(this);
                }
            }
        } else if (this.h) {
            g(motionEvent);
            a aVar2 = this.a;
            if (aVar2 != null) {
                aVar2.b(this);
            }
        }
        return true;
    }
}
