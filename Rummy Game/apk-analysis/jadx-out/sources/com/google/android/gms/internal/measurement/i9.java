package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class i9 extends k9 {
    /* synthetic */ i9(h9 h9Var) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.k9
    final void a(Object obj, long j) {
        ((a9) jb.k(obj, j)).D();
    }

    @Override // com.google.android.gms.internal.measurement.k9
    final void b(Object obj, Object obj2, long j) {
        a9 a9VarM = (a9) jb.k(obj, j);
        a9 a9Var = (a9) jb.k(obj2, j);
        int size = a9VarM.size();
        int size2 = a9Var.size();
        if (size > 0 && size2 > 0) {
            if (!a9VarM.E()) {
                a9VarM = a9VarM.m(size2 + size);
            }
            a9VarM.addAll(a9Var);
        }
        if (size > 0) {
            a9Var = a9VarM;
        }
        jb.x(obj, j, a9Var);
    }
}
