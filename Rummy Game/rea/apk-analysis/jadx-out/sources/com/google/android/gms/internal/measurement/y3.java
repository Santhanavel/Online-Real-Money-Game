package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class y3 extends r8 implements y9 {
    private y3() {
        super(z3.zza);
    }

    public final int q() {
        return ((z3) this.f3761b).y();
    }

    public final x3 r(int i) {
        return ((z3) this.f3761b).A(i);
    }

    public final y3 s() {
        if (this.c) {
            p();
            this.c = false;
        }
        ((z3) this.f3761b).zzk = v8.q();
        return this;
    }

    public final y3 t(int i, w3 w3Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        z3.K((z3) this.f3761b, i, (x3) w3Var.n());
        return this;
    }

    public final String u() {
        return ((z3) this.f3761b).F();
    }

    public final List v() {
        return Collections.unmodifiableList(((z3) this.f3761b).G());
    }

    public final List x() {
        return Collections.unmodifiableList(((z3) this.f3761b).H());
    }

    /* synthetic */ y3(s3 s3Var) {
        super(z3.zza);
    }
}
