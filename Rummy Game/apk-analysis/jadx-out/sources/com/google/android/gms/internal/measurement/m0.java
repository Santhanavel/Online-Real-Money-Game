package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 extends x {
    protected m0() {
        this.a.add(zzbl.ASSIGN);
        this.a.add(zzbl.CONST);
        this.a.add(zzbl.CREATE_ARRAY);
        this.a.add(zzbl.CREATE_OBJECT);
        this.a.add(zzbl.EXPRESSION_LIST);
        this.a.add(zzbl.GET);
        this.a.add(zzbl.GET_INDEX);
        this.a.add(zzbl.GET_PROPERTY);
        this.a.add(zzbl.NULL);
        this.a.add(zzbl.SET_PROPERTY);
        this.a.add(zzbl.TYPEOF);
        this.a.add(zzbl.UNDEFINED);
        this.a.add(zzbl.VAR);
    }

    @Override // com.google.android.gms.internal.measurement.x
    public final q a(String str, v4 v4Var, List list) {
        String str2;
        zzbl zzblVar = zzbl.ADD;
        int iOrdinal = v5.e(str).ordinal();
        int i = 0;
        if (iOrdinal == 3) {
            v5.h(zzbl.ASSIGN.name(), 2, list);
            q qVarB = v4Var.b((q) list.get(0));
            if (!(qVarB instanceof u)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", qVarB.getClass().getCanonicalName()));
            }
            if (!v4Var.h(qVarB.h())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", qVarB.h()));
            }
            q qVarB2 = v4Var.b((q) list.get(1));
            v4Var.g(qVarB.h(), qVarB2);
            return qVarB2;
        }
        if (iOrdinal == 14) {
            v5.i(zzbl.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            for (int i2 = 0; i2 < list.size() - 1; i2 += 2) {
                q qVarB3 = v4Var.b((q) list.get(i2));
                if (!(qVarB3 instanceof u)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", qVarB3.getClass().getCanonicalName()));
                }
                v4Var.f(qVarB3.h(), v4Var.b((q) list.get(i2 + 1)));
            }
            return q.G;
        }
        if (iOrdinal == 24) {
            v5.i(zzbl.EXPRESSION_LIST.name(), 1, list);
            q qVarB4 = q.G;
            while (i < list.size()) {
                qVarB4 = v4Var.b((q) list.get(i));
                if (qVarB4 instanceof h) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i++;
            }
            return qVarB4;
        }
        if (iOrdinal == 33) {
            v5.h(zzbl.GET.name(), 1, list);
            q qVarB5 = v4Var.b((q) list.get(0));
            if (qVarB5 instanceof u) {
                return v4Var.d(qVarB5.h());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", qVarB5.getClass().getCanonicalName()));
        }
        if (iOrdinal == 49) {
            v5.h(zzbl.NULL.name(), 0, list);
            return q.H;
        }
        if (iOrdinal == 58) {
            v5.h(zzbl.SET_PROPERTY.name(), 3, list);
            q qVarB6 = v4Var.b((q) list.get(0));
            q qVarB7 = v4Var.b((q) list.get(1));
            q qVarB8 = v4Var.b((q) list.get(2));
            if (qVarB6 == q.G || qVarB6 == q.H) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", qVarB7.h(), qVarB6.h()));
            }
            if ((qVarB6 instanceof f) && (qVarB7 instanceof i)) {
                ((f) qVarB6).x(qVarB7.g().intValue(), qVarB8);
            } else if (qVarB6 instanceof m) {
                ((m) qVarB6).d(qVarB7.h(), qVarB8);
            }
            return qVarB8;
        }
        if (iOrdinal == 17) {
            if (list.isEmpty()) {
                return new f();
            }
            f fVar = new f();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                q qVarB9 = v4Var.b((q) it.next());
                if (qVarB9 instanceof h) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                fVar.x(i, qVarB9);
                i++;
            }
            return fVar;
        }
        if (iOrdinal == 18) {
            if (list.isEmpty()) {
                return new n();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            n nVar = new n();
            while (i < list.size() - 1) {
                q qVarB10 = v4Var.b((q) list.get(i));
                q qVarB11 = v4Var.b((q) list.get(i + 1));
                if ((qVarB10 instanceof h) || (qVarB11 instanceof h)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                nVar.d(qVarB10.h(), qVarB11);
                i += 2;
            }
            return nVar;
        }
        if (iOrdinal == 35 || iOrdinal == 36) {
            v5.h(zzbl.GET_PROPERTY.name(), 2, list);
            q qVarB12 = v4Var.b((q) list.get(0));
            q qVarB13 = v4Var.b((q) list.get(1));
            if ((qVarB12 instanceof f) && v5.k(qVarB13)) {
                return ((f) qVarB12).o(qVarB13.g().intValue());
            }
            if (qVarB12 instanceof m) {
                return ((m) qVarB12).e(qVarB13.h());
            }
            if (qVarB12 instanceof u) {
                if ("length".equals(qVarB13.h())) {
                    return new i(Double.valueOf(qVarB12.h().length()));
                }
                if (v5.k(qVarB13) && qVarB13.g().doubleValue() < qVarB12.h().length()) {
                    return new u(String.valueOf(qVarB12.h().charAt(qVarB13.g().intValue())));
                }
            }
            return q.G;
        }
        switch (iOrdinal) {
            case 62:
                v5.h(zzbl.TYPEOF.name(), 1, list);
                q qVarB14 = v4Var.b((q) list.get(0));
                if (qVarB14 instanceof v) {
                    str2 = "undefined";
                } else if (qVarB14 instanceof g) {
                    str2 = "boolean";
                } else if (qVarB14 instanceof i) {
                    str2 = "number";
                } else if (qVarB14 instanceof u) {
                    str2 = "string";
                } else if (qVarB14 instanceof p) {
                    str2 = "function";
                } else {
                    if ((qVarB14 instanceof r) || (qVarB14 instanceof h)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", qVarB14));
                    }
                    str2 = "object";
                }
                return new u(str2);
            case 63:
                v5.h(zzbl.UNDEFINED.name(), 0, list);
                return q.G;
            case 64:
                v5.i(zzbl.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    q qVarB15 = v4Var.b((q) it2.next());
                    if (!(qVarB15 instanceof u)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", qVarB15.getClass().getCanonicalName()));
                    }
                    v4Var.e(qVarB15.h(), q.G);
                }
                return q.G;
            default:
                super.b(str);
                throw null;
        }
    }
}
