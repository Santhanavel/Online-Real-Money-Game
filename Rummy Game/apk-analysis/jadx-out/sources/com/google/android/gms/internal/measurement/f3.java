package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class f3 extends v8 implements y9 {
    private static final f3 zza;
    private int zze;
    private int zzf;
    private String zzg = "";
    private a9 zzh = v8.q();
    private boolean zzi;
    private l3 zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    static {
        f3 f3Var = new f3();
        zza = f3Var;
        v8.u(f3.class, f3Var);
    }

    private f3() {
    }

    static /* synthetic */ void F(f3 f3Var, String str) {
        f3Var.zze |= 2;
        f3Var.zzg = str;
    }

    static /* synthetic */ void G(f3 f3Var, int i, h3 h3Var) {
        h3Var.getClass();
        a9 a9Var = f3Var.zzh;
        if (!a9Var.E()) {
            f3Var.zzh = v8.r(a9Var);
        }
        f3Var.zzh.set(i, h3Var);
    }

    public static e3 z() {
        return (e3) zza.k();
    }

    public final h3 B(int i) {
        return (h3) this.zzh.get(i);
    }

    public final l3 C() {
        l3 l3Var = this.zzj;
        return l3Var == null ? l3.y() : l3Var;
    }

    public final String D() {
        return this.zzg;
    }

    public final List E() {
        return this.zzh;
    }

    public final boolean H() {
        return this.zzk;
    }

    public final boolean I() {
        return this.zzl;
    }

    public final boolean J() {
        return this.zzm;
    }

    public final boolean K() {
        return (this.zze & 8) != 0;
    }

    public final boolean L() {
        return (this.zze & 1) != 0;
    }

    public final boolean M() {
        return (this.zze & 64) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", h3.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new f3();
        }
        b3 b3Var = null;
        if (i2 == 4) {
            return new e3(b3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int x() {
        return this.zzh.size();
    }

    public final int y() {
        return this.zzf;
    }
}
