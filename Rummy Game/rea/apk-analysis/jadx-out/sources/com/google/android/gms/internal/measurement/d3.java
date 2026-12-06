package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class d3 extends v8 implements y9 {
    private static final d3 zza;
    private int zze;
    private int zzf;
    private a9 zzg = v8.q();
    private a9 zzh = v8.q();
    private boolean zzi;
    private boolean zzj;

    static {
        d3 d3Var = new d3();
        zza = d3Var;
        v8.u(d3.class, d3Var);
    }

    private d3() {
    }

    static /* synthetic */ void F(d3 d3Var, int i, n3 n3Var) {
        n3Var.getClass();
        a9 a9Var = d3Var.zzg;
        if (!a9Var.E()) {
            d3Var.zzg = v8.r(a9Var);
        }
        d3Var.zzg.set(i, n3Var);
    }

    static /* synthetic */ void G(d3 d3Var, int i, f3 f3Var) {
        f3Var.getClass();
        a9 a9Var = d3Var.zzh;
        if (!a9Var.E()) {
            d3Var.zzh = v8.r(a9Var);
        }
        d3Var.zzh.set(i, f3Var);
    }

    public final f3 B(int i) {
        return (f3) this.zzh.get(i);
    }

    public final n3 C(int i) {
        return (n3) this.zzg.get(i);
    }

    public final List D() {
        return this.zzh;
    }

    public final List E() {
        return this.zzg;
    }

    public final boolean H() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", n3.class, "zzh", f3.class, "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new d3();
        }
        b3 b3Var = null;
        if (i2 == 4) {
            return new c3(b3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int x() {
        return this.zzf;
    }

    public final int y() {
        return this.zzh.size();
    }

    public final int z() {
        return this.zzg.size();
    }
}
