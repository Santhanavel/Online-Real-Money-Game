package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class f5 extends v8 implements y9 {
    private static final f5 zza;
    private int zze;
    private int zzf;
    private z8 zzg = v8.o();

    static {
        f5 f5Var = new f5();
        zza = f5Var;
        v8.u(f5.class, f5Var);
    }

    private f5() {
    }

    public static e5 A() {
        return (e5) zza.k();
    }

    static /* synthetic */ void D(f5 f5Var, int i) {
        f5Var.zze |= 1;
        f5Var.zzf = i;
    }

    static /* synthetic */ void E(f5 f5Var, Iterable iterable) {
        z8 z8Var = f5Var.zzg;
        if (!z8Var.E()) {
            f5Var.zzg = v8.p(z8Var);
        }
        i7.h(iterable, f5Var.zzg);
    }

    public final List C() {
        return this.zzg;
    }

    public final boolean F() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new f5();
        }
        e4 e4Var = null;
        if (i2 == 4) {
            return new e5(e4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int x() {
        return this.zzg.size();
    }

    public final int y() {
        return this.zzf;
    }

    public final long z(int i) {
        return this.zzg.l(i);
    }
}
