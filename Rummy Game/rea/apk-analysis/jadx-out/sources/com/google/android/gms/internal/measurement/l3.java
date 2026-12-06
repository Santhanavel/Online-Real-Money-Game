package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class l3 extends v8 implements y9 {
    private static final l3 zza;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        l3 l3Var = new l3();
        zza = l3Var;
        v8.u(l3.class, l3Var);
    }

    private l3() {
    }

    public static l3 y() {
        return zza;
    }

    public final String A() {
        return this.zzj;
    }

    public final String B() {
        return this.zzi;
    }

    public final boolean C() {
        return this.zzg;
    }

    public final boolean D() {
        return (this.zze & 1) != 0;
    }

    public final boolean E() {
        return (this.zze & 4) != 0;
    }

    public final boolean F() {
        return (this.zze & 2) != 0;
    }

    public final boolean G() {
        return (this.zze & 16) != 0;
    }

    public final boolean H() {
        return (this.zze & 8) != 0;
    }

    public final int I() {
        int iA = k3.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", j3.a, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new l3();
        }
        b3 b3Var = null;
        if (i2 == 4) {
            return new i3(b3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String z() {
        return this.zzh;
    }
}
