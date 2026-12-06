package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class z extends x {
    public z() {
        this.a.add(zzbl.EQUALS);
        this.a.add(zzbl.GREATER_THAN);
        this.a.add(zzbl.GREATER_THAN_EQUALS);
        this.a.add(zzbl.IDENTITY_EQUALS);
        this.a.add(zzbl.IDENTITY_NOT_EQUALS);
        this.a.add(zzbl.LESS_THAN);
        this.a.add(zzbl.LESS_THAN_EQUALS);
        this.a.add(zzbl.NOT_EQUALS);
    }

    private static boolean c(q qVar, q qVar2) {
        if (qVar.getClass().equals(qVar2.getClass())) {
            if ((qVar instanceof v) || (qVar instanceof o)) {
                return true;
            }
            if (qVar instanceof i) {
                return (Double.isNaN(qVar.g().doubleValue()) || Double.isNaN(qVar2.g().doubleValue()) || qVar.g().doubleValue() != qVar2.g().doubleValue()) ? false : true;
            }
            if (qVar instanceof u) {
                return qVar.h().equals(qVar2.h());
            }
            if (qVar instanceof g) {
                return qVar.b().equals(qVar2.b());
            }
            return qVar == qVar2;
        }
        if (((qVar instanceof v) || (qVar instanceof o)) && ((qVar2 instanceof v) || (qVar2 instanceof o))) {
            return true;
        }
        boolean z = qVar instanceof i;
        if (z && (qVar2 instanceof u)) {
            return c(qVar, new i(qVar2.g()));
        }
        boolean z2 = qVar instanceof u;
        if (z2 && (qVar2 instanceof i)) {
            return c(new i(qVar.g()), qVar2);
        }
        if (qVar instanceof g) {
            return c(new i(qVar.g()), qVar2);
        }
        if (qVar2 instanceof g) {
            return c(qVar, new i(qVar2.g()));
        }
        if ((z2 || z) && (qVar2 instanceof m)) {
            return c(qVar, new u(qVar2.h()));
        }
        if ((qVar instanceof m) && ((qVar2 instanceof u) || (qVar2 instanceof i))) {
            return c(new u(qVar.h()), qVar2);
        }
        return false;
    }

    private static boolean d(q qVar, q qVar2) {
        if (qVar instanceof m) {
            qVar = new u(qVar.h());
        }
        if (qVar2 instanceof m) {
            qVar2 = new u(qVar2.h());
        }
        if ((qVar instanceof u) && (qVar2 instanceof u)) {
            return qVar.h().compareTo(qVar2.h()) < 0;
        }
        double dDoubleValue = qVar.g().doubleValue();
        double dDoubleValue2 = qVar2.g().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    private static boolean e(q qVar, q qVar2) {
        if (qVar instanceof m) {
            qVar = new u(qVar.h());
        }
        if (qVar2 instanceof m) {
            qVar2 = new u(qVar2.h());
        }
        return (((qVar instanceof u) && (qVar2 instanceof u)) || !(Double.isNaN(qVar.g().doubleValue()) || Double.isNaN(qVar2.g().doubleValue()))) && !d(qVar2, qVar);
    }

    @Override // com.google.android.gms.internal.measurement.x
    public final q a(String str, v4 v4Var, List list) {
        boolean zC;
        boolean zC2;
        v5.h(v5.e(str).name(), 2, list);
        q qVarB = v4Var.b((q) list.get(0));
        q qVarB2 = v4Var.b((q) list.get(1));
        int iOrdinal = v5.e(str).ordinal();
        if (iOrdinal != 23) {
            if (iOrdinal == 48) {
                zC2 = c(qVarB, qVarB2);
            } else if (iOrdinal == 42) {
                zC = d(qVarB, qVarB2);
            } else if (iOrdinal != 43) {
                switch (iOrdinal) {
                    case 37:
                        zC = d(qVarB2, qVarB);
                        break;
                    case 38:
                        zC = e(qVarB2, qVarB);
                        break;
                    case 39:
                        zC = v5.l(qVarB, qVarB2);
                        break;
                    case 40:
                        zC2 = v5.l(qVarB, qVarB2);
                        break;
                    default:
                        super.b(str);
                        throw null;
                }
            } else {
                zC = e(qVarB, qVarB2);
            }
            zC = !zC2;
        } else {
            zC = c(qVarB, qVarB2);
        }
        return zC ? q.L : q.M;
    }
}
