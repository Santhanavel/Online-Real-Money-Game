package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class c3 extends r8 implements y9 {
    private c3() {
        super(d3.zza);
    }

    public final int q() {
        return ((d3) this.f3761b).y();
    }

    public final int r() {
        return ((d3) this.f3761b).z();
    }

    public final c3 s(int i, e3 e3Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        d3.G((d3) this.f3761b, i, (f3) e3Var.n());
        return this;
    }

    public final c3 t(int i, m3 m3Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        d3.F((d3) this.f3761b, i, (n3) m3Var.n());
        return this;
    }

    public final f3 u(int i) {
        return ((d3) this.f3761b).B(i);
    }

    public final n3 v(int i) {
        return ((d3) this.f3761b).C(i);
    }

    /* synthetic */ c3(b3 b3Var) {
        super(d3.zza);
    }
}
