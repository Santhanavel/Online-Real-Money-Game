package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class p4 extends v8 implements y9 {
    private static final p4 zza;
    private int zze;
    private String zzf = "";
    private long zzg;

    static {
        p4 p4Var = new p4();
        zza = p4Var;
        v8.u(p4.class, p4Var);
    }

    private p4() {
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new p4();
        }
        e4 e4Var = null;
        if (i2 == 4) {
            return new o4(e4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
