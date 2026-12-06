package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class w extends x {
    public w() {
        this.a.add(zzbl.BITWISE_AND);
        this.a.add(zzbl.BITWISE_LEFT_SHIFT);
        this.a.add(zzbl.BITWISE_NOT);
        this.a.add(zzbl.BITWISE_OR);
        this.a.add(zzbl.BITWISE_RIGHT_SHIFT);
        this.a.add(zzbl.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.a.add(zzbl.BITWISE_XOR);
    }

    @Override // com.google.android.gms.internal.measurement.x
    public final q a(String str, v4 v4Var, List list) {
        zzbl zzblVar = zzbl.ADD;
        switch (v5.e(str).ordinal()) {
            case 4:
                v5.h(zzbl.BITWISE_AND.name(), 2, list);
                return new i(Double.valueOf(v5.b(v4Var.b((q) list.get(0)).g().doubleValue()) & v5.b(v4Var.b((q) list.get(1)).g().doubleValue())));
            case 5:
                v5.h(zzbl.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new i(Double.valueOf(v5.b(v4Var.b((q) list.get(0)).g().doubleValue()) << ((int) (v5.d(v4Var.b((q) list.get(1)).g().doubleValue()) & 31))));
            case 6:
                v5.h(zzbl.BITWISE_NOT.name(), 1, list);
                return new i(Double.valueOf(~v5.b(v4Var.b((q) list.get(0)).g().doubleValue())));
            case 7:
                v5.h(zzbl.BITWISE_OR.name(), 2, list);
                return new i(Double.valueOf(v5.b(v4Var.b((q) list.get(0)).g().doubleValue()) | v5.b(v4Var.b((q) list.get(1)).g().doubleValue())));
            case 8:
                v5.h(zzbl.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new i(Double.valueOf(v5.b(v4Var.b((q) list.get(0)).g().doubleValue()) >> ((int) (v5.d(v4Var.b((q) list.get(1)).g().doubleValue()) & 31))));
            case 9:
                v5.h(zzbl.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new i(Double.valueOf(v5.d(v4Var.b((q) list.get(0)).g().doubleValue()) >>> ((int) (v5.d(v4Var.b((q) list.get(1)).g().doubleValue()) & 31))));
            case 10:
                v5.h(zzbl.BITWISE_XOR.name(), 2, list);
                return new i(Double.valueOf(v5.b(v4Var.b((q) list.get(0)).g().doubleValue()) ^ v5.b(v4Var.b((q) list.get(1)).g().doubleValue())));
            default:
                super.b(str);
                throw null;
        }
    }
}
