package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class u3 {
    final y a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final v4 f3782b;
    final v4 c;
    final v7 d;

    public u3() {
        y yVar = new y();
        this.a = yVar;
        v4 v4Var = new v4(null, yVar);
        this.c = v4Var;
        this.f3782b = v4Var.a();
        this.d = new v7();
        this.c.g("require", new cf(this.d));
        this.d.a("internal.platform", new Callable() { // from class: com.google.android.gms.internal.measurement.v2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new ef();
            }
        });
        this.c.g("runtime.counter", new i(Double.valueOf(0.0d)));
    }

    public final q a(v4 v4Var, s5... s5VarArr) {
        q qVarA = q.G;
        for (s5 s5Var : s5VarArr) {
            qVarA = w6.a(s5Var);
            v5.c(this.c);
            if ((qVarA instanceof r) || (qVarA instanceof p)) {
                qVarA = this.a.a(v4Var, qVarA);
            }
        }
        return qVarA;
    }
}
