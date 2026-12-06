package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class ff {
    final TreeMap a = new TreeMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TreeMap f3700b = new TreeMap();

    private static final int c(v4 v4Var, p pVar, q qVar) {
        q qVarC = pVar.c(v4Var, Collections.singletonList(qVar));
        if (qVarC instanceof i) {
            return v5.b(qVarC.g().doubleValue());
        }
        return -1;
    }

    public final void a(String str, int i, p pVar, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.f3700b;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(str2)));
            }
            treeMap = this.a;
        }
        if (treeMap.containsKey(Integer.valueOf(i))) {
            i = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i), pVar);
    }

    public final void b(v4 v4Var, c cVar) {
        n9 n9Var = new n9(cVar);
        for (Integer num : this.a.keySet()) {
            b bVarClone = cVar.b().clone();
            int iC = c(v4Var, (p) this.a.get(num), n9Var);
            if (iC == 2 || iC == -1) {
                cVar.f(bVarClone);
            }
        }
        Iterator it = this.f3700b.keySet().iterator();
        while (it.hasNext()) {
            c(v4Var, (p) this.f3700b.get((Integer) it.next()), n9Var);
        }
    }
}
