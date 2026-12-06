package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class m4 extends r8 implements y9 {
    private m4() {
        super(n4.zza);
    }

    public final m4 A(int i, q4 q4Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        n4.G((n4) this.f3761b, i, (r4) q4Var.n());
        return this;
    }

    public final m4 B(int i, r4 r4Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        n4.G((n4) this.f3761b, i, r4Var);
        return this;
    }

    public final m4 C(long j) {
        if (this.c) {
            p();
            this.c = false;
        }
        n4.N((n4) this.f3761b, j);
        return this;
    }

    public final m4 D(long j) {
        if (this.c) {
            p();
            this.c = false;
        }
        n4.M((n4) this.f3761b, j);
        return this;
    }

    public final r4 E(int i) {
        return ((n4) this.f3761b).D(i);
    }

    public final String I() {
        return ((n4) this.f3761b).E();
    }

    public final List J() {
        return Collections.unmodifiableList(((n4) this.f3761b).F());
    }

    public final int q() {
        return ((n4) this.f3761b).y();
    }

    public final long r() {
        return ((n4) this.f3761b).z();
    }

    public final long s() {
        return ((n4) this.f3761b).A();
    }

    public final m4 t(Iterable iterable) {
        if (this.c) {
            p();
            this.c = false;
        }
        n4.I((n4) this.f3761b, iterable);
        return this;
    }

    public final m4 u(q4 q4Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        n4.H((n4) this.f3761b, (r4) q4Var.n());
        return this;
    }

    public final m4 v(r4 r4Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        n4.H((n4) this.f3761b, r4Var);
        return this;
    }

    public final m4 x() {
        if (this.c) {
            p();
            this.c = false;
        }
        ((n4) this.f3761b).zzf = v8.q();
        return this;
    }

    public final m4 y(int i) {
        if (this.c) {
            p();
            this.c = false;
        }
        n4.K((n4) this.f3761b, i);
        return this;
    }

    public final m4 z(String str) {
        if (this.c) {
            p();
            this.c = false;
        }
        n4.L((n4) this.f3761b, str);
        return this;
    }

    /* synthetic */ m4(e4 e4Var) {
        super(n4.zza);
    }
}
