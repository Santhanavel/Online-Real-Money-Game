package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class e3 extends r8 implements y9 {
    private e3() {
        super(f3.zza);
    }

    public final int q() {
        return ((f3) this.f3761b).x();
    }

    public final e3 r(String str) {
        if (this.c) {
            p();
            this.c = false;
        }
        f3.F((f3) this.f3761b, str);
        return this;
    }

    public final e3 s(int i, h3 h3Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        f3.G((f3) this.f3761b, i, h3Var);
        return this;
    }

    public final h3 t(int i) {
        return ((f3) this.f3761b).B(i);
    }

    public final String u() {
        return ((f3) this.f3761b).D();
    }

    /* synthetic */ e3(b3 b3Var) {
        super(f3.zza);
    }
}
