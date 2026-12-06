package com.google.android.gms.measurement.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class ra {
    com.google.android.gms.internal.measurement.y4 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List f3998b;
    List c;
    long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ ua f3999e;

    /* synthetic */ ra(ua uaVar, qa qaVar) {
        this.f3999e = uaVar;
    }

    private static final long b(com.google.android.gms.internal.measurement.n4 n4Var) {
        return ((n4Var.A() / 1000) / 60) / 60;
    }

    public final boolean a(long j, com.google.android.gms.internal.measurement.n4 n4Var) {
        com.google.android.gms.common.internal.r.k(n4Var);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.f3998b == null) {
            this.f3998b = new ArrayList();
        }
        if (!this.c.isEmpty() && b((com.google.android.gms.internal.measurement.n4) this.c.get(0)) != b(n4Var)) {
            return false;
        }
        long jC = this.d + ((long) n4Var.c());
        this.f3999e.S();
        if (jC >= Math.max(0, ((Integer) r3.i.a(null)).intValue())) {
            return false;
        }
        this.d = jC;
        this.c.add(n4Var);
        this.f3998b.add(Long.valueOf(j));
        int size = this.c.size();
        this.f3999e.S();
        return size < Math.max(1, ((Integer) r3.j.a(null)).intValue());
    }
}
