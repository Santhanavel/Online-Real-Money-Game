package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class h5 extends v8 implements y9 {
    private static final h5 zza;
    private int zze;
    private long zzf;
    private String zzg = "";
    private String zzh = "";
    private long zzi;
    private float zzj;
    private double zzk;

    static {
        h5 h5Var = new h5();
        zza = h5Var;
        v8.u(h5.class, h5Var);
    }

    private h5() {
    }

    public static g5 A() {
        return (g5) zza.k();
    }

    static /* synthetic */ void E(h5 h5Var, long j) {
        h5Var.zze |= 1;
        h5Var.zzf = j;
    }

    static /* synthetic */ void F(h5 h5Var, String str) {
        str.getClass();
        h5Var.zze |= 2;
        h5Var.zzg = str;
    }

    static /* synthetic */ void G(h5 h5Var, String str) {
        str.getClass();
        h5Var.zze |= 4;
        h5Var.zzh = str;
    }

    static /* synthetic */ void H(h5 h5Var) {
        h5Var.zze &= -5;
        h5Var.zzh = zza.zzh;
    }

    static /* synthetic */ void I(h5 h5Var, long j) {
        h5Var.zze |= 8;
        h5Var.zzi = j;
    }

    static /* synthetic */ void J(h5 h5Var) {
        h5Var.zze &= -9;
        h5Var.zzi = 0L;
    }

    static /* synthetic */ void K(h5 h5Var, double d) {
        h5Var.zze |= 32;
        h5Var.zzk = d;
    }

    static /* synthetic */ void L(h5 h5Var) {
        h5Var.zze &= -33;
        h5Var.zzk = 0.0d;
    }

    public final String C() {
        return this.zzg;
    }

    public final String D() {
        return this.zzh;
    }

    public final boolean M() {
        return (this.zze & 32) != 0;
    }

    public final boolean N() {
        return (this.zze & 8) != 0;
    }

    public final boolean O() {
        return (this.zze & 1) != 0;
    }

    public final boolean P() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new h5();
        }
        e4 e4Var = null;
        if (i2 == 4) {
            return new g5(e4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final double x() {
        return this.zzk;
    }

    public final long y() {
        return this.zzi;
    }

    public final long z() {
        return this.zzf;
    }
}
