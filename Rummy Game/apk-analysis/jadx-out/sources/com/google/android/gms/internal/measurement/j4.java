package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class j4 extends v8 implements y9 {
    private static final j4 zza;
    private int zze;
    private int zzf;
    private d5 zzg;
    private d5 zzh;
    private boolean zzi;

    static {
        j4 j4Var = new j4();
        zza = j4Var;
        v8.u(j4.class, j4Var);
    }

    private j4() {
    }

    static /* synthetic */ void C(j4 j4Var, int i) {
        j4Var.zze |= 1;
        j4Var.zzf = i;
    }

    static /* synthetic */ void D(j4 j4Var, d5 d5Var) {
        d5Var.getClass();
        j4Var.zzg = d5Var;
        j4Var.zze |= 2;
    }

    static /* synthetic */ void E(j4 j4Var, d5 d5Var) {
        j4Var.zzh = d5Var;
        j4Var.zze |= 4;
    }

    static /* synthetic */ void F(j4 j4Var, boolean z) {
        j4Var.zze |= 8;
        j4Var.zzi = z;
    }

    public static i4 y() {
        return (i4) zza.k();
    }

    public final d5 A() {
        d5 d5Var = this.zzg;
        return d5Var == null ? d5.E() : d5Var;
    }

    public final d5 B() {
        d5 d5Var = this.zzh;
        return d5Var == null ? d5.E() : d5Var;
    }

    public final boolean G() {
        return this.zzi;
    }

    public final boolean H() {
        return (this.zze & 1) != 0;
    }

    public final boolean I() {
        return (this.zze & 8) != 0;
    }

    public final boolean J() {
        return (this.zze & 4) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new j4();
        }
        e4 e4Var = null;
        if (i2 == 4) {
            return new i4(e4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int x() {
        return this.zzf;
    }
}
