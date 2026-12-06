package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends x {
    protected e0() {
        this.a.add(zzbl.AND);
        this.a.add(zzbl.NOT);
        this.a.add(zzbl.OR);
    }

    @Override // com.google.android.gms.internal.measurement.x
    public final q a(String str, v4 v4Var, List list) {
        zzbl zzblVar = zzbl.ADD;
        int iOrdinal = v5.e(str).ordinal();
        if (iOrdinal == 1) {
            v5.h(zzbl.AND.name(), 2, list);
            q qVarB = v4Var.b((q) list.get(0));
            return !qVarB.b().booleanValue() ? qVarB : v4Var.b((q) list.get(1));
        }
        if (iOrdinal == 47) {
            v5.h(zzbl.NOT.name(), 1, list);
            return new g(Boolean.valueOf(!v4Var.b((q) list.get(0)).b().booleanValue()));
        }
        if (iOrdinal != 50) {
            super.b(str);
            throw null;
        }
        v5.h(zzbl.OR.name(), 2, list);
        q qVarB2 = v4Var.b((q) list.get(0));
        return qVarB2.b().booleanValue() ? qVarB2 : v4Var.b((q) list.get(1));
    }
}
