package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class oa extends j {
    final /* synthetic */ nc c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    oa(ob obVar, String str, nc ncVar) {
        super("getValue");
        this.c = ncVar;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final q c(v4 v4Var, List list) {
        v5.h("getValue", 2, list);
        q qVarB = v4Var.b((q) list.get(0));
        q qVarB2 = v4Var.b((q) list.get(1));
        String strA = this.c.a(qVarB.h());
        return strA != null ? new u(strA) : qVarB2;
    }
}
