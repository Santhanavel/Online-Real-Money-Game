package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class o5 extends v8 implements y9 {
    private static final o5 zza;
    private int zze;
    private a9 zzf = v8.q();
    private k5 zzg;

    static {
        o5 o5Var = new o5();
        zza = o5Var;
        v8.u(o5.class, o5Var);
    }

    private o5() {
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", s5.class, "zzg"});
        }
        if (i2 == 3) {
            return new o5();
        }
        i5 i5Var = null;
        if (i2 == 4) {
            return new n5(i5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final k5 x() {
        k5 k5Var = this.zzg;
        return k5Var == null ? k5.z() : k5Var;
    }

    public final List z() {
        return this.zzf;
    }
}
