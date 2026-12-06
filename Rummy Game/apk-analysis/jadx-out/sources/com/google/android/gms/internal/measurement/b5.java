package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class b5 extends v8 implements y9 {
    private static final b5 zza;
    private int zze;
    private int zzf = 1;
    private a9 zzg = v8.q();

    static {
        b5 b5Var = new b5();
        zza = b5Var;
        v8.u(b5.class, b5Var);
    }

    private b5() {
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zze", "zzf", a5.a, "zzg", p4.class});
        }
        if (i2 == 3) {
            return new b5();
        }
        e4 e4Var = null;
        if (i2 == 4) {
            return new z4(e4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
