package com.swmansion.gesturehandler;

import android.os.Handler;
import android.view.MotionEvent;

/* JADX INFO: compiled from: TapGestureHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class x extends GestureHandler<x> {
    private float T;
    private float U;
    private float V;
    private float W;
    private float X;
    private float Y;
    private Handler Z;
    private int a0;
    private float L = Float.MIN_VALUE;
    private float M = Float.MIN_VALUE;
    private float N = Float.MIN_VALUE;
    private long O = 500;
    private long P = 200;
    private int Q = 1;
    private int R = 1;
    private int S = 1;
    private final Runnable b0 = new Runnable() { // from class: com.swmansion.gesturehandler.f
        @Override // java.lang.Runnable
        public final void run() {
            x.K0(this.a);
        }
    };

    public x() {
        y0(true);
    }

    private final void J0() {
        Handler handler = this.Z;
        if (handler == null) {
            this.Z = new Handler();
        } else {
            kotlin.u.d.l.c(handler);
            handler.removeCallbacksAndMessages(null);
        }
        int i = this.a0 + 1;
        this.a0 = i;
        if (i == this.Q && this.S >= this.R) {
            i();
            return;
        }
        Handler handler2 = this.Z;
        kotlin.u.d.l.c(handler2);
        handler2.postDelayed(this.b0, this.P);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K0(x xVar) {
        kotlin.u.d.l.e(xVar, "this$0");
        xVar.B();
    }

    private final boolean T0() {
        float f = (this.X - this.T) + this.V;
        if (!(this.L == Float.MIN_VALUE) && Math.abs(f) > this.L) {
            return true;
        }
        float f3 = (this.Y - this.U) + this.W;
        if (!(this.M == Float.MIN_VALUE) && Math.abs(f3) > this.M) {
            return true;
        }
        return !((this.N > Float.MIN_VALUE ? 1 : (this.N == Float.MIN_VALUE ? 0 : -1)) == 0) && (f3 * f3) + (f * f) > this.N;
    }

    private final void U0() {
        Handler handler = this.Z;
        if (handler == null) {
            this.Z = new Handler();
        } else {
            kotlin.u.d.l.c(handler);
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.Z;
        kotlin.u.d.l.c(handler2);
        handler2.postDelayed(this.b0, this.O);
    }

    public final x M0(long j) {
        this.P = j;
        return this;
    }

    public final x N0(float f) {
        this.N = f * f;
        return this;
    }

    public final x O0(long j) {
        this.O = j;
        return this;
    }

    public final x P0(float f) {
        this.L = f;
        return this;
    }

    public final x Q0(float f) {
        this.M = f;
        return this;
    }

    public final x R0(int i) {
        this.R = i;
        return this;
    }

    public final x S0(int i) {
        this.Q = i;
        return this;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void d0() {
        Handler handler = this.Z;
        if (handler == null) {
            return;
        }
        handler.removeCallbacksAndMessages(null);
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void e0(MotionEvent motionEvent) {
        kotlin.u.d.l.e(motionEvent, "event");
        int iN = N();
        int actionMasked = motionEvent.getActionMasked();
        if (iN == 0) {
            this.V = 0.0f;
            this.W = 0.0f;
            this.T = motionEvent.getRawX();
            this.U = motionEvent.getRawY();
        }
        if (actionMasked == 5 || actionMasked == 6) {
            this.V += this.X - this.T;
            this.W += this.Y - this.U;
            this.X = l.a.a(motionEvent, true);
            float fB = l.a.b(motionEvent, true);
            this.Y = fB;
            this.T = this.X;
            this.U = fB;
        } else {
            this.X = l.a.a(motionEvent, true);
            this.Y = l.a.b(motionEvent, true);
        }
        if (this.S < motionEvent.getPointerCount()) {
            this.S = motionEvent.getPointerCount();
        }
        if (T0()) {
            B();
            return;
        }
        if (iN == 0) {
            if (actionMasked == 0) {
                n();
            }
            U0();
        } else if (iN == 2) {
            if (actionMasked == 0) {
                U0();
            } else {
                if (actionMasked != 1) {
                    return;
                }
                J0();
            }
        }
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void g0() {
        this.a0 = 0;
        this.S = 0;
        Handler handler = this.Z;
        if (handler == null) {
            return;
        }
        handler.removeCallbacksAndMessages(null);
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public void j(boolean z) {
        super.j(z);
        z();
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public void k0() {
        super.k0();
        this.L = Float.MIN_VALUE;
        this.M = Float.MIN_VALUE;
        this.N = Float.MIN_VALUE;
        this.O = 500L;
        this.P = 200L;
        this.Q = 1;
        this.R = 1;
    }
}
