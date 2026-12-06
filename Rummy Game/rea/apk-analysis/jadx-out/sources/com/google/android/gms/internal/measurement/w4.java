package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class w4 extends v8 implements y9 {
    private static final w4 zza;
    private a9 zze = v8.q();

    static {
        w4 w4Var = new w4();
        zza = w4Var;
        v8.u(w4.class, w4Var);
    }

    private w4() {
    }

    static /* synthetic */ void B(w4 w4Var, y4 y4Var) {
        y4Var.getClass();
        a9 a9Var = w4Var.zze;
        if (!a9Var.E()) {
            w4Var.zze = v8.r(a9Var);
        }
        w4Var.zze.add(y4Var);
    }

    public static u4 x() {
        return (u4) zza.k();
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
            return v8.t(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", y4.class});
        }
        if (i2 == 3) {
            return new w4();
        }
        e4 e4Var = null;
        if (i2 == 4) {
            return new u4(e4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final y4 z(int i) {
        return (y4) this.zze.get(0);
    }
}
