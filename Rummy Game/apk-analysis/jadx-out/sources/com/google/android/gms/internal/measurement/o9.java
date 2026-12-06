package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class o9 implements v9 {
    private final v9[] a;

    o9(v9... v9VarArr) {
        this.a = v9VarArr;
    }

    @Override // com.google.android.gms.internal.measurement.v9
    public final u9 a(Class cls) {
        v9[] v9VarArr = this.a;
        for (int i = 0; i < 2; i++) {
            v9 v9Var = v9VarArr[i];
            if (v9Var.b(cls)) {
                return v9Var.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(String.valueOf(cls.getName())));
    }

    @Override // com.google.android.gms.internal.measurement.v9
    public final boolean b(Class cls) {
        v9[] v9VarArr = this.a;
        for (int i = 0; i < 2; i++) {
            if (v9VarArr[i].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
