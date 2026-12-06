package com.swmansion.gesturehandler;

import android.view.MotionEvent;

/* JADX INFO: compiled from: RotationGestureHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class v extends GestureHandler<v> {
    private u L;
    private double M;
    private double N;
    private final u.a O;

    /* JADX INFO: compiled from: RotationGestureHandler.kt */
    public static final class a implements u.a {
        a() {
        }

        @Override // com.swmansion.gesturehandler.u.a
        public void a(u uVar) {
            kotlin.u.d.l.e(uVar, "detector");
            v.this.z();
        }

        @Override // com.swmansion.gesturehandler.u.a
        public boolean b(u uVar) {
            kotlin.u.d.l.e(uVar, "detector");
            double dN0 = v.this.N0();
            v vVar = v.this;
            vVar.M = vVar.N0() + uVar.d();
            long jE = uVar.e();
            if (jE > 0) {
                v vVar2 = v.this;
                vVar2.N = (vVar2.N0() - dN0) / jE;
            }
            if (Math.abs(v.this.N0()) < 0.08726646259971647d || v.this.N() != 2) {
                return true;
            }
            v.this.i();
            return true;
        }

        @Override // com.swmansion.gesturehandler.u.a
        public boolean c(u uVar) {
            kotlin.u.d.l.e(uVar, "detector");
            return true;
        }
    }

    public v() {
        y0(false);
        this.O = new a();
    }

    public final float L0() {
        u uVar = this.L;
        if (uVar == null) {
            return Float.NaN;
        }
        return uVar.b();
    }

    public final float M0() {
        u uVar = this.L;
        if (uVar == null) {
            return Float.NaN;
        }
        return uVar.c();
    }

    public final double N0() {
        return this.M;
    }

    public final double O0() {
        return this.N;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void e0(MotionEvent motionEvent) {
        kotlin.u.d.l.e(motionEvent, "event");
        if (N() == 0) {
            l0();
            this.L = new u(this.O);
            n();
        }
        u uVar = this.L;
        if (uVar != null) {
            uVar.f(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            if (N() == 4) {
                z();
            } else {
                B();
            }
        }
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void g0() {
        this.L = null;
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
        this.N = 0.0d;
        this.M = 0.0d;
    }
}
