package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class s5 extends v8 implements y9 {
    private static final s5 zza;
    private int zze;
    private int zzf;
    private a9 zzg = v8.q();
    private String zzh = "";
    private String zzi = "";
    private boolean zzj;
    private double zzk;

    static {
        s5 s5Var = new s5();
        zza = s5Var;
        v8.u(s5.class, s5Var);
    }

    private s5() {
    }

    public final String A() {
        return this.zzi;
    }

    public final List B() {
        return this.zzg;
    }

    public final boolean C() {
        return this.zzj;
    }

    public final boolean D() {
        return (this.zze & 8) != 0;
    }

    public final boolean E() {
        return (this.zze & 16) != 0;
    }

    public final boolean F() {
        return (this.zze & 4) != 0;
    }

    public final int G() {
        int iA = r5.a(this.zzf);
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
            return v8.t(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", q5.a, "zzg", s5.class, "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new s5();
        }
        i5 i5Var = null;
        if (i2 == 4) {
            return new p5(i5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final double x() {
        return this.zzk;
    }

    public final String z() {
        return this.zzh;
    }
}
