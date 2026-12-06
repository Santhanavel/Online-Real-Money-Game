package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class n4 extends v8 implements y9 {
    private static final n4 zza;
    private int zze;
    private a9 zzf = v8.q();
    private String zzg = "";
    private long zzh;
    private long zzi;
    private int zzj;

    static {
        n4 n4Var = new n4();
        zza = n4Var;
        v8.u(n4.class, n4Var);
    }

    private n4() {
    }

    public static m4 B() {
        return (m4) zza.k();
    }

    static /* synthetic */ void G(n4 n4Var, int i, r4 r4Var) {
        r4Var.getClass();
        n4Var.R();
        n4Var.zzf.set(i, r4Var);
    }

    static /* synthetic */ void H(n4 n4Var, r4 r4Var) {
        r4Var.getClass();
        n4Var.R();
        n4Var.zzf.add(r4Var);
    }

    static /* synthetic */ void I(n4 n4Var, Iterable iterable) {
        n4Var.R();
        i7.h(iterable, n4Var.zzf);
    }

    static /* synthetic */ void K(n4 n4Var, int i) {
        n4Var.R();
        n4Var.zzf.remove(i);
    }

    static /* synthetic */ void L(n4 n4Var, String str) {
        str.getClass();
        n4Var.zze |= 1;
        n4Var.zzg = str;
    }

    static /* synthetic */ void M(n4 n4Var, long j) {
        n4Var.zze |= 2;
        n4Var.zzh = j;
    }

    static /* synthetic */ void N(n4 n4Var, long j) {
        n4Var.zze |= 4;
        n4Var.zzi = j;
    }

    private final void R() {
        a9 a9Var = this.zzf;
        if (a9Var.E()) {
            return;
        }
        this.zzf = v8.r(a9Var);
    }

    public final long A() {
        return this.zzh;
    }

    public final r4 D(int i) {
        return (r4) this.zzf.get(i);
    }

    public final String E() {
        return this.zzg;
    }

    public final List F() {
        return this.zzf;
    }

    public final boolean O() {
        return (this.zze & 8) != 0;
    }

    public final boolean P() {
        return (this.zze & 4) != 0;
    }

    public final boolean Q() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", r4.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new n4();
        }
        e4 e4Var = null;
        if (i2 == 4) {
            return new m4(e4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int x() {
        return this.zzj;
    }

    public final int y() {
        return this.zzf.size();
    }

    public final long z() {
        return this.zzi;
    }
}
