package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class r4 extends v8 implements y9 {
    private static final r4 zza;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = "";
    private String zzg = "";
    private a9 zzk = v8.q();

    static {
        r4 r4Var = new r4();
        zza = r4Var;
        v8.u(r4.class, r4Var);
    }

    private r4() {
    }

    public static q4 B() {
        return (q4) zza.k();
    }

    static /* synthetic */ void G(r4 r4Var, String str) {
        str.getClass();
        r4Var.zze |= 1;
        r4Var.zzf = str;
    }

    static /* synthetic */ void H(r4 r4Var, String str) {
        str.getClass();
        r4Var.zze |= 2;
        r4Var.zzg = str;
    }

    static /* synthetic */ void I(r4 r4Var) {
        r4Var.zze &= -3;
        r4Var.zzg = zza.zzg;
    }

    static /* synthetic */ void J(r4 r4Var, long j) {
        r4Var.zze |= 4;
        r4Var.zzh = j;
    }

    static /* synthetic */ void K(r4 r4Var) {
        r4Var.zze &= -5;
        r4Var.zzh = 0L;
    }

    static /* synthetic */ void L(r4 r4Var, double d) {
        r4Var.zze |= 16;
        r4Var.zzj = d;
    }

    static /* synthetic */ void M(r4 r4Var) {
        r4Var.zze &= -17;
        r4Var.zzj = 0.0d;
    }

    static /* synthetic */ void N(r4 r4Var, r4 r4Var2) {
        r4Var2.getClass();
        r4Var.W();
        r4Var.zzk.add(r4Var2);
    }

    static /* synthetic */ void O(r4 r4Var, Iterable iterable) {
        r4Var.W();
        i7.h(iterable, r4Var.zzk);
    }

    private final void W() {
        a9 a9Var = this.zzk;
        if (a9Var.E()) {
            return;
        }
        this.zzk = v8.r(a9Var);
    }

    public final long A() {
        return this.zzh;
    }

    public final String D() {
        return this.zzf;
    }

    public final String E() {
        return this.zzg;
    }

    public final List F() {
        return this.zzk;
    }

    public final boolean Q() {
        return (this.zze & 16) != 0;
    }

    public final boolean R() {
        return (this.zze & 8) != 0;
    }

    public final boolean S() {
        return (this.zze & 4) != 0;
    }

    public final boolean U() {
        return (this.zze & 1) != 0;
    }

    public final boolean V() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", r4.class});
        }
        if (i2 == 3) {
            return new r4();
        }
        e4 e4Var = null;
        if (i2 == 4) {
            return new q4(e4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final double x() {
        return this.zzj;
    }

    public final float y() {
        return this.zzi;
    }

    public final int z() {
        return this.zzk.size();
    }
}
