package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class n3 extends v8 implements y9 {
    private static final n3 zza;
    private int zze;
    private int zzf;
    private String zzg = "";
    private h3 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        n3 n3Var = new n3();
        zza = n3Var;
        v8.u(n3.class, n3Var);
    }

    private n3() {
    }

    static /* synthetic */ void C(n3 n3Var, String str) {
        n3Var.zze |= 2;
        n3Var.zzg = str;
    }

    public static m3 z() {
        return (m3) zza.k();
    }

    public final String B() {
        return this.zzg;
    }

    public final boolean D() {
        return this.zzi;
    }

    public final boolean E() {
        return this.zzj;
    }

    public final boolean F() {
        return this.zzk;
    }

    public final boolean G() {
        return (this.zze & 1) != 0;
    }

    public final boolean H() {
        return (this.zze & 32) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new n3();
        }
        b3 b3Var = null;
        if (i2 == 4) {
            return new m3(b3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int x() {
        return this.zzf;
    }

    public final h3 y() {
        h3 h3Var = this.zzh;
        return h3Var == null ? h3.y() : h3Var;
    }
}
