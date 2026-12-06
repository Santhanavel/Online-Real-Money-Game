package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class l4 extends v8 implements y9 {
    private static final l4 zza;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        l4 l4Var = new l4();
        zza = l4Var;
        v8.u(l4.class, l4Var);
    }

    private l4() {
    }

    static /* synthetic */ void B(l4 l4Var, int i) {
        l4Var.zze |= 1;
        l4Var.zzf = i;
    }

    static /* synthetic */ void C(l4 l4Var, long j) {
        l4Var.zze |= 2;
        l4Var.zzg = j;
    }

    public static k4 z() {
        return (k4) zza.k();
    }

    public final boolean D() {
        return (this.zze & 2) != 0;
    }

    public final boolean E() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new l4();
        }
        e4 e4Var = null;
        if (i2 == 4) {
            return new k4(e4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int x() {
        return this.zzf;
    }

    public final long y() {
        return this.zzg;
    }
}
