package com.airbnb.lottie.u;

import android.view.Choreographer;

/* JADX INFO: compiled from: LottieValueAnimator.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends a implements Choreographer.FrameCallback {
    private com.airbnb.lottie.e j;
    private float c = 1.0f;
    private boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f2135e = 0;
    private float f = 0.0f;
    private int g = 0;
    private float h = -2.14748365E9f;
    private float i = 2.14748365E9f;
    protected boolean k = false;

    private void C() {
        if (this.j == null) {
            return;
        }
        float f = this.f;
        if (f < this.h || f > this.i) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.h), Float.valueOf(this.i), Float.valueOf(this.f)));
        }
    }

    private float j() {
        com.airbnb.lottie.e eVar = this.j;
        if (eVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / eVar.h()) / Math.abs(this.c);
    }

    private boolean n() {
        return m() < 0.0f;
    }

    public void A(int i) {
        z(i, (int) this.i);
    }

    public void B(float f) {
        this.c = f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        a();
        r();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        q();
        if (this.j == null || !isRunning()) {
            return;
        }
        com.airbnb.lottie.c.a("LottieValueAnimator#doFrame");
        long j2 = this.f2135e;
        float fJ = (j2 != 0 ? j - j2 : 0L) / j();
        float f = this.f;
        if (n()) {
            fJ = -fJ;
        }
        float f3 = f + fJ;
        this.f = f3;
        boolean z = !g.d(f3, l(), k());
        this.f = g.b(this.f, l(), k());
        this.f2135e = j;
        e();
        if (z) {
            if (getRepeatCount() == -1 || this.g < getRepeatCount()) {
                c();
                this.g++;
                if (getRepeatMode() == 2) {
                    this.d = !this.d;
                    u();
                } else {
                    this.f = n() ? k() : l();
                }
                this.f2135e = j;
            } else {
                this.f = this.c < 0.0f ? l() : k();
                r();
                b(n());
            }
        }
        C();
        com.airbnb.lottie.c.b("LottieValueAnimator#doFrame");
    }

    public void f() {
        this.j = null;
        this.h = -2.14748365E9f;
        this.i = 2.14748365E9f;
    }

    public void g() {
        r();
        b(n());
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fL;
        float fK;
        float fL2;
        if (this.j == null) {
            return 0.0f;
        }
        if (n()) {
            fL = k() - this.f;
            fK = k();
            fL2 = l();
        } else {
            fL = this.f - l();
            fK = k();
            fL2 = l();
        }
        return fL / (fK - fL2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(h());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        com.airbnb.lottie.e eVar = this.j;
        if (eVar == null) {
            return 0L;
        }
        return (long) eVar.d();
    }

    public float h() {
        com.airbnb.lottie.e eVar = this.j;
        if (eVar == null) {
            return 0.0f;
        }
        return (this.f - eVar.o()) / (this.j.f() - this.j.o());
    }

    public float i() {
        return this.f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.k;
    }

    public float k() {
        com.airbnb.lottie.e eVar = this.j;
        if (eVar == null) {
            return 0.0f;
        }
        float f = this.i;
        return f == 2.14748365E9f ? eVar.f() : f;
    }

    public float l() {
        com.airbnb.lottie.e eVar = this.j;
        if (eVar == null) {
            return 0.0f;
        }
        float f = this.h;
        return f == -2.14748365E9f ? eVar.o() : f;
    }

    public float m() {
        return this.c;
    }

    public void o() {
        r();
    }

    public void p() {
        this.k = true;
        d(n());
        x((int) (n() ? k() : l()));
        this.f2135e = 0L;
        this.g = 0;
        q();
    }

    protected void q() {
        if (isRunning()) {
            s(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    protected void r() {
        s(true);
    }

    protected void s(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.k = false;
        }
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.d) {
            return;
        }
        this.d = false;
        u();
    }

    public void t() {
        this.k = true;
        q();
        this.f2135e = 0L;
        if (n() && i() == l()) {
            this.f = k();
        } else {
            if (n() || i() != k()) {
                return;
            }
            this.f = l();
        }
    }

    public void u() {
        B(-m());
    }

    public void v(com.airbnb.lottie.e eVar) {
        boolean z = this.j == null;
        this.j = eVar;
        if (z) {
            z((int) Math.max(this.h, eVar.o()), (int) Math.min(this.i, eVar.f()));
        } else {
            z((int) eVar.o(), (int) eVar.f());
        }
        float f = this.f;
        this.f = 0.0f;
        x((int) f);
        e();
    }

    public void x(float f) {
        if (this.f == f) {
            return;
        }
        this.f = g.b(f, l(), k());
        this.f2135e = 0L;
        e();
    }

    public void y(float f) {
        z(this.h, f);
    }

    public void z(float f, float f3) {
        if (f > f3) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f3)));
        }
        com.airbnb.lottie.e eVar = this.j;
        float fO = eVar == null ? -3.4028235E38f : eVar.o();
        com.airbnb.lottie.e eVar2 = this.j;
        float f4 = eVar2 == null ? Float.MAX_VALUE : eVar2.f();
        this.h = g.b(f, fO, f4);
        this.i = g.b(f3, fO, f4);
        x((int) g.b(this.f, f, f3));
    }
}
