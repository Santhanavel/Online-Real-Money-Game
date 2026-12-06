package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class ha extends ga {
    private boolean c;

    ha(ua uaVar) {
        super(uaVar);
        this.f3901b.q();
    }

    protected final void i() {
        if (!k()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void j() {
        if (this.c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        l();
        this.f3901b.l();
        this.c = true;
    }

    final boolean k() {
        return this.c;
    }

    protected abstract boolean l();
}
