package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class l6 extends k6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3936b;

    l6(q5 q5Var) {
        super(q5Var);
        this.a.i();
    }

    protected void i() {
    }

    protected abstract boolean j();

    protected final void k() {
        if (!n()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void l() {
        if (this.f3936b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (j()) {
            return;
        }
        this.a.g();
        this.f3936b = true;
    }

    public final void m() {
        if (this.f3936b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        i();
        this.a.g();
        this.f3936b = true;
    }

    final boolean n() {
        return this.f3936b;
    }
}
