package com.swmansion.gesturehandler;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: PinchGestureHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r extends GestureHandler<r> {
    private double L;
    private double M;
    private w N;
    private float O;
    private float P;
    private final w.b Q = new a();

    /* JADX INFO: compiled from: PinchGestureHandler.kt */
    public static final class a implements w.b {
        a() {
            r.this.y0(false);
        }

        @Override // com.swmansion.gesturehandler.w.b
        public void a(w wVar) {
            kotlin.u.d.l.e(wVar, "detector");
        }

        @Override // com.swmansion.gesturehandler.w.b
        public boolean b(w wVar) {
            kotlin.u.d.l.e(wVar, "detector");
            r.this.O = wVar.d();
            return true;
        }

        @Override // com.swmansion.gesturehandler.w.b
        public boolean c(w wVar) {
            kotlin.u.d.l.e(wVar, "detector");
            double dQ0 = r.this.Q0();
            r rVar = r.this;
            rVar.L = rVar.Q0() * ((double) wVar.g());
            long jH = wVar.h();
            if (jH > 0) {
                r rVar2 = r.this;
                rVar2.M = (rVar2.Q0() - dQ0) / jH;
            }
            if (Math.abs(r.this.O - wVar.d()) < r.this.P || r.this.N() != 2) {
                return true;
            }
            r.this.i();
            return true;
        }
    }

    public final float O0() {
        w wVar = this.N;
        if (wVar == null) {
            return Float.NaN;
        }
        return wVar.e();
    }

    public final float P0() {
        w wVar = this.N;
        if (wVar == null) {
            return Float.NaN;
        }
        return wVar.f();
    }

    public final double Q0() {
        return this.L;
    }

    public final double R0() {
        return this.M;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void e0(MotionEvent motionEvent) {
        kotlin.u.d.l.e(motionEvent, "event");
        if (N() == 0) {
            View viewR = R();
            kotlin.u.d.l.c(viewR);
            Context context = viewR.getContext();
            l0();
            this.N = new w(context, this.Q);
            this.P = ViewConfiguration.get(context).getScaledTouchSlop();
            n();
        }
        w wVar = this.N;
        if (wVar != null) {
            wVar.j(motionEvent);
        }
        int pointerCount = motionEvent.getPointerCount();
        if (motionEvent.getActionMasked() == 6) {
            pointerCount--;
        }
        if (N() == 4 && pointerCount < 2) {
            z();
        } else if (motionEvent.getActionMasked() == 1) {
            B();
        }
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void g0() {
        this.N = null;
        l0();
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public void j(boolean z) {
        if (N() != 4) {
            l0();
        }
        super.j(z);
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public void l0() {
        this.M = 0.0d;
        this.L = 1.0d;
    }
}
