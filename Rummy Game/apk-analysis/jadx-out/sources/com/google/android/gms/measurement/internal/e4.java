package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class e4 extends d3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3877b;

    e4(q5 q5Var) {
        super(q5Var);
        this.a.i();
    }

    protected final void i() {
        if (!m()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (this.f3877b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (n()) {
            return;
        }
        this.a.g();
        this.f3877b = true;
    }

    public final void k() {
        if (this.f3877b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        l();
        this.a.g();
        this.f3877b = true;
    }

    protected void l() {
    }

    final boolean m() {
        return this.f3877b;
    }

    protected abstract boolean n();
}
