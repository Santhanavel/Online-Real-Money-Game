package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class j0 extends x {
    protected j0() {
        this.a.add(zzbl.FOR_IN);
        this.a.add(zzbl.FOR_IN_CONST);
        this.a.add(zzbl.FOR_IN_LET);
        this.a.add(zzbl.FOR_LET);
        this.a.add(zzbl.FOR_OF);
        this.a.add(zzbl.FOR_OF_CONST);
        this.a.add(zzbl.FOR_OF_LET);
        this.a.add(zzbl.WHILE);
    }

    private static q c(h0 h0Var, Iterator it, q qVar) {
        if (it != null) {
            while (it.hasNext()) {
                q qVarC = h0Var.a((q) it.next()).c((f) qVar);
                if (qVarC instanceof h) {
                    h hVar = (h) qVarC;
                    if ("break".equals(hVar.c())) {
                        return q.G;
                    }
                    if ("return".equals(hVar.c())) {
                        return hVar;
                    }
                }
            }
        }
        return q.G;
    }

    private static q d(h0 h0Var, q qVar, q qVar2) {
        return c(h0Var, qVar.i(), qVar2);
    }

    private static q e(h0 h0Var, q qVar, q qVar2) {
        if (qVar instanceof Iterable) {
            return c(h0Var, ((Iterable) qVar).iterator(), qVar2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    @Override // com.google.android.gms.internal.measurement.x
    public final q a(String str, v4 v4Var, List list) {
        zzbl zzblVar = zzbl.ADD;
        int iOrdinal = v5.e(str).ordinal();
        if (iOrdinal == 65) {
            v5.h(zzbl.WHILE.name(), 4, list);
            q qVar = (q) list.get(0);
            q qVar2 = (q) list.get(1);
            q qVar3 = (q) list.get(2);
            q qVarB = v4Var.b((q) list.get(3));
            if (v4Var.b(qVar3).b().booleanValue()) {
                q qVarC = v4Var.c((f) qVarB);
                if (qVarC instanceof h) {
                    h hVar = (h) qVarC;
                    if ("break".equals(hVar.c())) {
                        return q.G;
                    }
                    if ("return".equals(hVar.c())) {
                        return hVar;
                    }
                }
            }
            while (v4Var.b(qVar).b().booleanValue()) {
                q qVarC2 = v4Var.c((f) qVarB);
                if (qVarC2 instanceof h) {
                    h hVar2 = (h) qVarC2;
                    if ("break".equals(hVar2.c())) {
                        return q.G;
                    }
                    if ("return".equals(hVar2.c())) {
                        return hVar2;
                    }
                }
                v4Var.b(qVar2);
            }
            return q.G;
        }
        switch (iOrdinal) {
            case 26:
                v5.h(zzbl.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                String strH = ((q) list.get(0)).h();
                return d(new i0(v4Var, strH), v4Var.b((q) list.get(1)), v4Var.b((q) list.get(2)));
            case 27:
                v5.h(zzbl.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                String strH2 = ((q) list.get(0)).h();
                return d(new f0(v4Var, strH2), v4Var.b((q) list.get(1)), v4Var.b((q) list.get(2)));
            case 28:
                v5.h(zzbl.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                String strH3 = ((q) list.get(0)).h();
                return d(new g0(v4Var, strH3), v4Var.b((q) list.get(1)), v4Var.b((q) list.get(2)));
            case 29:
                v5.h(zzbl.FOR_LET.name(), 4, list);
                q qVarB2 = v4Var.b((q) list.get(0));
                if (!(qVarB2 instanceof f)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                f fVar = (f) qVarB2;
                q qVar4 = (q) list.get(1);
                q qVar5 = (q) list.get(2);
                q qVarB3 = v4Var.b((q) list.get(3));
                v4 v4VarA = v4Var.a();
                for (int i = 0; i < fVar.n(); i++) {
                    String strH4 = fVar.o(i).h();
                    v4VarA.g(strH4, v4Var.d(strH4));
                }
                while (v4Var.b(qVar4).b().booleanValue()) {
                    q qVarC3 = v4Var.c((f) qVarB3);
                    if (qVarC3 instanceof h) {
                        h hVar3 = (h) qVarC3;
                        if ("break".equals(hVar3.c())) {
                            return q.G;
                        }
                        if ("return".equals(hVar3.c())) {
                            return hVar3;
                        }
                    }
                    v4 v4VarA2 = v4Var.a();
                    for (int i2 = 0; i2 < fVar.n(); i2++) {
                        String strH5 = fVar.o(i2).h();
                        v4VarA2.g(strH5, v4VarA.d(strH5));
                    }
                    v4VarA2.b(qVar5);
                    v4VarA = v4VarA2;
                }
                return q.G;
            case 30:
                v5.h(zzbl.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                String strH6 = ((q) list.get(0)).h();
                return e(new i0(v4Var, strH6), v4Var.b((q) list.get(1)), v4Var.b((q) list.get(2)));
            case 31:
                v5.h(zzbl.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                String strH7 = ((q) list.get(0)).h();
                return e(new f0(v4Var, strH7), v4Var.b((q) list.get(1)), v4Var.b((q) list.get(2)));
            case 32:
                v5.h(zzbl.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                String strH8 = ((q) list.get(0)).h();
                return e(new g0(v4Var, strH8), v4Var.b((q) list.get(1)), v4Var.b((q) list.get(2)));
            default:
                super.b(str);
                throw null;
        }
    }
}
