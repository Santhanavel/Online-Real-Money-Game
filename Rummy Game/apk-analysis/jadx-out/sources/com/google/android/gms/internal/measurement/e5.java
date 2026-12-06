package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class e5 extends r8 implements y9 {
    private e5() {
        super(f5.zza);
    }

    public final e5 q(Iterable iterable) {
        if (this.c) {
            p();
            this.c = false;
        }
        f5.E((f5) this.f3761b, iterable);
        return this;
    }

    public final e5 r(int i) {
        if (this.c) {
            p();
            this.c = false;
        }
        f5.D((f5) this.f3761b, i);
        return this;
    }

    /* synthetic */ e5(e4 e4Var) {
        super(f5.zza);
    }
}
