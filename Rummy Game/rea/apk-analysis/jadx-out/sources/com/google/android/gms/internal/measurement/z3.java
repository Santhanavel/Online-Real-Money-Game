package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class z3 extends v8 implements y9 {
    private static final z3 zza;
    private int zze;
    private long zzf;
    private int zzh;
    private boolean zzm;
    private String zzg = "";
    private a9 zzi = v8.q();
    private a9 zzj = v8.q();
    private a9 zzk = v8.q();
    private String zzl = "";
    private a9 zzn = v8.q();
    private a9 zzo = v8.q();
    private String zzp = "";

    static {
        z3 z3Var = new z3();
        zza = z3Var;
        v8.u(z3.class, z3Var);
    }

    private z3() {
    }

    public static y3 B() {
        return (y3) zza.k();
    }

    public static z3 D() {
        return zza;
    }

    static /* synthetic */ void K(z3 z3Var, int i, x3 x3Var) {
        x3Var.getClass();
        a9 a9Var = z3Var.zzj;
        if (!a9Var.E()) {
            z3Var.zzj = v8.r(a9Var);
        }
        z3Var.zzj.set(i, x3Var);
    }

    public final x3 A(int i) {
        return (x3) this.zzj.get(i);
    }

    public final String E() {
        return this.zzg;
    }

    public final String F() {
        return this.zzp;
    }

    public final List G() {
        return this.zzk;
    }

    public final List H() {
        return this.zzo;
    }

    public final List I() {
        return this.zzn;
    }

    public final List J() {
        return this.zzi;
    }

    public final boolean M() {
        return this.zzm;
    }

    public final boolean N() {
        return (this.zze & 2) != 0;
    }

    public final boolean O() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", d4.class, "zzj", x3.class, "zzk", d3.class, "zzl", "zzm", "zzn", o5.class, "zzo", v3.class, "zzp"});
        }
        if (i2 == 3) {
            return new z3();
        }
        s3 s3Var = null;
        if (i2 == 4) {
            return new y3(s3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int x() {
        return this.zzn.size();
    }

    public final int y() {
        return this.zzj.size();
    }

    public final long z() {
        return this.zzf;
    }
}
