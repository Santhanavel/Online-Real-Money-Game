package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class v3 extends v8 implements y9 {
    private static final v3 zza;
    private int zze;
    private String zzf = "";
    private a9 zzg = v8.q();
    private boolean zzh;

    static {
        v3 v3Var = new v3();
        zza = v3Var;
        v8.u(v3.class, v3Var);
    }

    private v3() {
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", b4.class, "zzh"});
        }
        if (i2 == 3) {
            return new v3();
        }
        s3 s3Var = null;
        if (i2 == 4) {
            return new t3(s3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String y() {
        return this.zzf;
    }
}
