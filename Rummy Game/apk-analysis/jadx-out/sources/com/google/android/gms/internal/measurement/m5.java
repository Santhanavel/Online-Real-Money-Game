package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class m5 extends v8 implements y9 {
    private static final m5 zza;
    private int zze;
    private String zzf = "";
    private a9 zzg = v8.q();

    static {
        m5 m5Var = new m5();
        zza = m5Var;
        v8.u(m5.class, m5Var);
    }

    private m5() {
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", s5.class});
        }
        if (i2 == 3) {
            return new m5();
        }
        i5 i5Var = null;
        if (i2 == 4) {
            return new l5(i5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String y() {
        return this.zzf;
    }

    public final List z() {
        return this.zzg;
    }
}
