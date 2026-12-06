package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k {
    public static q a(m mVar, q qVar, v4 v4Var, List list) {
        if (mVar.a(qVar.h())) {
            q qVarE = mVar.e(qVar.h());
            if (qVarE instanceof j) {
                return ((j) qVarE).c(v4Var, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", qVar.h()));
        }
        if (!"hasOwnProperty".equals(qVar.h())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", qVar.h()));
        }
        v5.h("hasOwnProperty", 1, list);
        return mVar.a(v4Var.b((q) list.get(0)).h()) ? q.L : q.M;
    }

    public static Iterator b(Map map) {
        return new l(map.keySet().iterator());
    }
}
