package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class cf extends j {
    private final v7 c;
    final Map d;

    public cf(v7 v7Var) {
        super("require");
        this.d = new HashMap();
        this.c = v7Var;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final q c(v4 v4Var, List list) {
        q qVar;
        v5.h("require", 1, list);
        String strH = v4Var.b((q) list.get(0)).h();
        if (this.d.containsKey(strH)) {
            return (q) this.d.get(strH);
        }
        v7 v7Var = this.c;
        if (v7Var.a.containsKey(strH)) {
            try {
                qVar = (q) ((Callable) v7Var.a.get(strH)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(strH)));
            }
        } else {
            qVar = q.G;
        }
        if (qVar instanceof j) {
            this.d.put(strH, (j) qVar);
        }
        return qVar;
    }
}
