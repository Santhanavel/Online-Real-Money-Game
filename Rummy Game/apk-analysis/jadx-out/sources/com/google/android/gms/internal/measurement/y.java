package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class y {
    final Map a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final l0 f3804b = new l0();

    public y() {
        b(new w());
        b(new z());
        b(new a0());
        b(new e0());
        b(new j0());
        b(new k0());
        b(new m0());
    }

    public final q a(v4 v4Var, q qVar) {
        v5.c(v4Var);
        if (!(qVar instanceof r)) {
            return qVar;
        }
        r rVar = (r) qVar;
        ArrayList arrayListC = rVar.c();
        String strA = rVar.a();
        return (this.a.containsKey(strA) ? (x) this.a.get(strA) : this.f3804b).a(strA, v4Var, arrayListC);
    }

    final void b(x xVar) {
        Iterator it = xVar.a.iterator();
        while (it.hasNext()) {
            this.a.put(((zzbl) it.next()).zzb().toString(), xVar);
        }
    }
}
