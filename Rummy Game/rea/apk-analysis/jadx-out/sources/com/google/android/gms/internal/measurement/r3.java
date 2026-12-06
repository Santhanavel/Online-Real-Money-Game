package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class r3 extends v8 implements y9 {
    private static final r3 zza;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = "";
    private a9 zzi = v8.q();

    static {
        r3 r3Var = new r3();
        zza = r3Var;
        v8.u(r3.class, r3Var);
    }

    private r3() {
    }

    public static r3 z() {
        return zza;
    }

    public final String A() {
        return this.zzg;
    }

    public final List B() {
        return this.zzi;
    }

    public final boolean C() {
        return this.zzh;
    }

    public final boolean D() {
        return (this.zze & 4) != 0;
    }

    public final boolean E() {
        return (this.zze & 2) != 0;
    }

    public final boolean F() {
        return (this.zze & 1) != 0;
    }

    public final int G() {
        int iA = q3.a(this.zzf);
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
            return v8.t(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", p3.a, "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new r3();
        }
        b3 b3Var = null;
        if (i2 == 4) {
            return new o3(b3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int x() {
        return this.zzi.size();
    }
}
