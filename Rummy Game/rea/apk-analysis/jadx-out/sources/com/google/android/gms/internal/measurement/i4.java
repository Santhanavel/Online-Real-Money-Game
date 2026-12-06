package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class i4 extends r8 implements y9 {
    private i4() {
        super(j4.zza);
    }

    public final i4 q(int i) {
        if (this.c) {
            p();
            this.c = false;
        }
        j4.C((j4) this.f3761b, i);
        return this;
    }

    public final i4 r(c5 c5Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        j4.D((j4) this.f3761b, (d5) c5Var.n());
        return this;
    }

    public final i4 s(boolean z) {
        if (this.c) {
            p();
            this.c = false;
        }
        j4.F((j4) this.f3761b, z);
        return this;
    }

    public final i4 t(d5 d5Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        j4.E((j4) this.f3761b, d5Var);
        return this;
    }

    /* synthetic */ i4(e4 e4Var) {
        super(j4.zza);
    }
}
