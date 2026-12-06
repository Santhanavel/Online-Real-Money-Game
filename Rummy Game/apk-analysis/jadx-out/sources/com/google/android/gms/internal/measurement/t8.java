package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class t8 extends j {
    private final c c;

    public t8(c cVar) {
        super("internal.eventLogger");
        this.c = cVar;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final q c(v4 v4Var, List list) {
        v5.h(this.a, 3, list);
        String strH = v4Var.b((q) list.get(0)).h();
        long jA = (long) v5.a(v4Var.b((q) list.get(1)).g().doubleValue());
        q qVarB = v4Var.b((q) list.get(2));
        this.c.e(strH, jA, qVarB instanceof n ? v5.g((n) qVarB) : new HashMap());
        return q.G;
    }
}
