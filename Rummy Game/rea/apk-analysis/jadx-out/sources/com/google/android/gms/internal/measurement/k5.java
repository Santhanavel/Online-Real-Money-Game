package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class k5 extends v8 implements y9 {
    private static final k5 zza;
    private a9 zze = v8.q();

    static {
        k5 k5Var = new k5();
        zza = k5Var;
        v8.u(k5.class, k5Var);
    }

    private k5() {
    }

    public static k5 z() {
        return zza;
    }

    public final List A() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.v8
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return v8.t(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", m5.class});
        }
        if (i2 == 3) {
            return new k5();
        }
        i5 i5Var = null;
        if (i2 == 4) {
            return new j5(i5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int x() {
        return this.zze.size();
    }
}
