package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends x {
    protected k0() {
        this.a.add(zzbl.ADD);
        this.a.add(zzbl.DIVIDE);
        this.a.add(zzbl.MODULUS);
        this.a.add(zzbl.MULTIPLY);
        this.a.add(zzbl.NEGATE);
        this.a.add(zzbl.POST_DECREMENT);
        this.a.add(zzbl.POST_INCREMENT);
        this.a.add(zzbl.PRE_DECREMENT);
        this.a.add(zzbl.PRE_INCREMENT);
        this.a.add(zzbl.SUBTRACT);
    }

    @Override // com.google.android.gms.internal.measurement.x
    public final q a(String str, v4 v4Var, List list) {
        zzbl zzblVar = zzbl.ADD;
        int iOrdinal = v5.e(str).ordinal();
        if (iOrdinal == 0) {
            v5.h(zzbl.ADD.name(), 2, list);
            q qVarB = v4Var.b((q) list.get(0));
            q qVarB2 = v4Var.b((q) list.get(1));
            return ((qVarB instanceof m) || (qVarB instanceof u) || (qVarB2 instanceof m) || (qVarB2 instanceof u)) ? new u(String.valueOf(qVarB.h()).concat(String.valueOf(qVarB2.h()))) : new i(Double.valueOf(qVarB.g().doubleValue() + qVarB2.g().doubleValue()));
        }
        if (iOrdinal == 21) {
            v5.h(zzbl.DIVIDE.name(), 2, list);
            return new i(Double.valueOf(v4Var.b((q) list.get(0)).g().doubleValue() / v4Var.b((q) list.get(1)).g().doubleValue()));
        }
        if (iOrdinal == 59) {
            v5.h(zzbl.SUBTRACT.name(), 2, list);
            return new i(Double.valueOf(v4Var.b((q) list.get(0)).g().doubleValue() + new i(Double.valueOf(-v4Var.b((q) list.get(1)).g().doubleValue())).g().doubleValue()));
        }
        if (iOrdinal == 52 || iOrdinal == 53) {
            v5.h(str, 2, list);
            q qVarB3 = v4Var.b((q) list.get(0));
            v4Var.b((q) list.get(1));
            return qVarB3;
        }
        if (iOrdinal == 55 || iOrdinal == 56) {
            v5.h(str, 1, list);
            return v4Var.b((q) list.get(0));
        }
        switch (iOrdinal) {
            case 44:
                v5.h(zzbl.MODULUS.name(), 2, list);
                return new i(Double.valueOf(v4Var.b((q) list.get(0)).g().doubleValue() % v4Var.b((q) list.get(1)).g().doubleValue()));
            case 45:
                v5.h(zzbl.MULTIPLY.name(), 2, list);
                return new i(Double.valueOf(v4Var.b((q) list.get(0)).g().doubleValue() * v4Var.b((q) list.get(1)).g().doubleValue()));
            case 46:
                v5.h(zzbl.NEGATE.name(), 1, list);
                return new i(Double.valueOf(-v4Var.b((q) list.get(0)).g().doubleValue()));
            default:
                super.b(str);
                throw null;
        }
    }
}
