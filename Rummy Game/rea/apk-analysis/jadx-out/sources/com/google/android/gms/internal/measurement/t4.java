package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class t4 extends v8 implements y9 {
    private static final t4 zza;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private h4 zzh;

    static {
        t4 t4Var = new t4();
        zza = t4Var;
        v8.u(t4.class, t4Var);
    }

    private t4() {
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new t4();
        }
        e4 e4Var = null;
        if (i2 == 4) {
            return new s4(e4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
