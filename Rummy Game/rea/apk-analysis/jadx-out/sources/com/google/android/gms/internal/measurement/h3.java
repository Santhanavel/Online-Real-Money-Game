package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class h3 extends v8 implements y9 {
    private static final h3 zza;
    private int zze;
    private r3 zzf;
    private l3 zzg;
    private boolean zzh;
    private String zzi = "";

    static {
        h3 h3Var = new h3();
        zza = h3Var;
        v8.u(h3.class, h3Var);
    }

    private h3() {
    }

    static /* synthetic */ void C(h3 h3Var, String str) {
        h3Var.zze |= 8;
        h3Var.zzi = str;
    }

    public static h3 y() {
        return zza;
    }

    public final r3 A() {
        r3 r3Var = this.zzf;
        return r3Var == null ? r3.z() : r3Var;
    }

    public final String B() {
        return this.zzi;
    }

    public final boolean D() {
        return this.zzh;
    }

    public final boolean E() {
        return (this.zze & 4) != 0;
    }

    public final boolean F() {
        return (this.zze & 2) != 0;
    }

    public final boolean G() {
        return (this.zze & 8) != 0;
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
            return v8.t(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new h3();
        }
        b3 b3Var = null;
        if (i2 == 4) {
            return new g3(b3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final l3 z() {
        l3 l3Var = this.zzg;
        return l3Var == null ? l3.y() : l3Var;
    }
}
