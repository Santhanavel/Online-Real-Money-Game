package com.google.android.gms.internal.measurement;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 {
    public static q a(String str, f fVar, v4 v4Var, List list) {
        String str2;
        byte b2;
        String strH;
        j jVar;
        switch (str.hashCode()) {
            case -1776922004:
                str2 = "toString";
                b2 = str.equals(str2) ? (byte) 18 : (byte) -1;
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str2 = "toString";
                    b2 = 0;
                } else {
                    str2 = "toString";
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    str2 = "toString";
                    b2 = 2;
                } else {
                    str2 = "toString";
                }
                break;
            case -934873754:
                if (str.equals("reduce")) {
                    b2 = 10;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case -895859076:
                if (str.equals("splice")) {
                    b2 = 17;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case -678635926:
                if (str.equals("forEach")) {
                    b2 = 3;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b2 = 6;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case -277637751:
                if (str.equals("unshift")) {
                    b2 = 19;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 107868:
                if (str.equals("map")) {
                    b2 = 7;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 111185:
                if (str.equals("pop")) {
                    b2 = 8;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 3267882:
                if (str.equals("join")) {
                    b2 = 5;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 3452698:
                if (str.equals("push")) {
                    b2 = 9;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 3536116:
                if (str.equals("some")) {
                    b2 = 15;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 3536286:
                if (str.equals("sort")) {
                    b2 = 16;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 96891675:
                if (str.equals("every")) {
                    str2 = "toString";
                    b2 = 1;
                } else {
                    str2 = "toString";
                }
                break;
            case 109407362:
                if (str.equals("shift")) {
                    b2 = 13;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b2 = 14;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 965561430:
                if (str.equals("reduceRight")) {
                    b2 = 11;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 1099846370:
                if (str.equals("reverse")) {
                    b2 = 12;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    b2 = 4;
                    str2 = "toString";
                } else {
                    str2 = "toString";
                }
                break;
            default:
                str2 = "toString";
                break;
        }
        double dN = 0.0d;
        switch (b2) {
            case 0:
                q qVarF = fVar.F();
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        q qVarB = v4Var.b((q) it.next());
                        if (qVarB instanceof h) {
                            throw new IllegalStateException("Failed evaluation of arguments");
                        }
                        f fVar2 = (f) qVarF;
                        int iN = fVar2.n();
                        if (qVarB instanceof f) {
                            f fVar3 = (f) qVarB;
                            Iterator itR = fVar3.r();
                            while (itR.hasNext()) {
                                Integer num = (Integer) itR.next();
                                fVar2.x(num.intValue() + iN, fVar3.o(num.intValue()));
                            }
                        } else {
                            fVar2.x(iN, qVarB);
                        }
                    }
                }
                return qVarF;
            case 1:
                v5.h("every", 1, list);
                q qVarB2 = v4Var.b((q) list.get(0));
                if (!(qVarB2 instanceof p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (fVar.n() != 0 && b(fVar, v4Var, (p) qVarB2, Boolean.FALSE, Boolean.TRUE).n() != fVar.n()) {
                    return q.M;
                }
                return q.L;
            case 2:
                v5.h("filter", 1, list);
                q qVarB3 = v4Var.b((q) list.get(0));
                if (!(qVarB3 instanceof p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (fVar.k() == 0) {
                    return new f();
                }
                q qVarF2 = fVar.F();
                f fVarB = b(fVar, v4Var, (p) qVarB3, null, Boolean.TRUE);
                f fVar4 = new f();
                Iterator itR2 = fVarB.r();
                while (itR2.hasNext()) {
                    fVar4.x(fVar4.n(), ((f) qVarF2).o(((Integer) itR2.next()).intValue()));
                }
                return fVar4;
            case 3:
                v5.h("forEach", 1, list);
                q qVarB4 = v4Var.b((q) list.get(0));
                if (!(qVarB4 instanceof p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (fVar.k() == 0) {
                    return q.G;
                }
                b(fVar, v4Var, (p) qVarB4, null, null);
                return q.G;
            case 4:
                v5.j("indexOf", 2, list);
                q qVarB5 = q.G;
                if (!list.isEmpty()) {
                    qVarB5 = v4Var.b((q) list.get(0));
                }
                if (list.size() > 1) {
                    double dA = v5.a(v4Var.b((q) list.get(1)).g().doubleValue());
                    if (dA >= fVar.n()) {
                        return new i(Double.valueOf(-1.0d));
                    }
                    dN = dA < 0.0d ? ((double) fVar.n()) + dA : dA;
                }
                Iterator itR3 = fVar.r();
                while (itR3.hasNext()) {
                    int iIntValue = ((Integer) itR3.next()).intValue();
                    double d = iIntValue;
                    if (d >= dN && v5.l(fVar.o(iIntValue), qVarB5)) {
                        return new i(Double.valueOf(d));
                    }
                }
                return new i(Double.valueOf(-1.0d));
            case 5:
                v5.j("join", 1, list);
                if (fVar.n() == 0) {
                    return q.N;
                }
                if (list.isEmpty()) {
                    strH = Constants.ACCEPT_TIME_SEPARATOR_SP;
                } else {
                    q qVarB6 = v4Var.b((q) list.get(0));
                    strH = ((qVarB6 instanceof o) || (qVarB6 instanceof v)) ? "" : qVarB6.h();
                }
                return new u(fVar.q(strH));
            case 6:
                v5.j("lastIndexOf", 2, list);
                q qVarB7 = q.G;
                if (!list.isEmpty()) {
                    qVarB7 = v4Var.b((q) list.get(0));
                }
                double dN2 = fVar.n() - 1;
                if (list.size() > 1) {
                    q qVarB8 = v4Var.b((q) list.get(1));
                    dN2 = Double.isNaN(qVarB8.g().doubleValue()) ? fVar.n() - 1 : v5.a(qVarB8.g().doubleValue());
                    if (dN2 < 0.0d) {
                        dN2 += (double) fVar.n();
                    }
                }
                if (dN2 < 0.0d) {
                    return new i(Double.valueOf(-1.0d));
                }
                for (int iMin = (int) Math.min(fVar.n(), dN2); iMin >= 0; iMin--) {
                    if (fVar.A(iMin) && v5.l(fVar.o(iMin), qVarB7)) {
                        return new i(Double.valueOf(iMin));
                    }
                }
                return new i(Double.valueOf(-1.0d));
            case 7:
                v5.h("map", 1, list);
                q qVarB9 = v4Var.b((q) list.get(0));
                if (qVarB9 instanceof p) {
                    return fVar.n() == 0 ? new f() : b(fVar, v4Var, (p) qVarB9, null, null);
                }
                throw new IllegalArgumentException("Callback should be a method");
            case 8:
                v5.h("pop", 0, list);
                int iN2 = fVar.n();
                if (iN2 == 0) {
                    return q.G;
                }
                int i = iN2 - 1;
                q qVarO = fVar.o(i);
                fVar.w(i);
                return qVarO;
            case 9:
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        fVar.x(fVar.n(), v4Var.b((q) it2.next()));
                    }
                }
                return new i(Double.valueOf(fVar.n()));
            case 10:
                return c(fVar, v4Var, list, true);
            case 11:
                return c(fVar, v4Var, list, false);
            case 12:
                v5.h("reverse", 0, list);
                int iN3 = fVar.n();
                if (iN3 != 0) {
                    for (int i2 = 0; i2 < iN3 / 2; i2++) {
                        if (fVar.A(i2)) {
                            q qVarO2 = fVar.o(i2);
                            fVar.x(i2, null);
                            int i3 = (iN3 - 1) - i2;
                            if (fVar.A(i3)) {
                                fVar.x(i2, fVar.o(i3));
                            }
                            fVar.x(i3, qVarO2);
                        }
                    }
                }
                return fVar;
            case 13:
                v5.h("shift", 0, list);
                if (fVar.n() == 0) {
                    return q.G;
                }
                q qVarO3 = fVar.o(0);
                fVar.w(0);
                return qVarO3;
            case 14:
                v5.j("slice", 2, list);
                if (list.isEmpty()) {
                    return fVar.F();
                }
                double dN3 = fVar.n();
                double dA2 = v5.a(v4Var.b((q) list.get(0)).g().doubleValue());
                double dMax = dA2 < 0.0d ? Math.max(dA2 + dN3, 0.0d) : Math.min(dA2, dN3);
                if (list.size() == 2) {
                    double dA3 = v5.a(v4Var.b((q) list.get(1)).g().doubleValue());
                    dN3 = dA3 < 0.0d ? Math.max(dN3 + dA3, 0.0d) : Math.min(dN3, dA3);
                }
                f fVar5 = new f();
                for (int i4 = (int) dMax; i4 < dN3; i4++) {
                    fVar5.x(fVar5.n(), fVar.o(i4));
                }
                return fVar5;
            case 15:
                v5.h("some", 1, list);
                q qVarB10 = v4Var.b((q) list.get(0));
                if (!(qVarB10 instanceof j)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (fVar.n() == 0) {
                    return q.M;
                }
                j jVar2 = (j) qVarB10;
                Iterator itR4 = fVar.r();
                while (itR4.hasNext()) {
                    int iIntValue2 = ((Integer) itR4.next()).intValue();
                    if (fVar.A(iIntValue2) && jVar2.c(v4Var, Arrays.asList(fVar.o(iIntValue2), new i(Double.valueOf(iIntValue2)), fVar)).b().booleanValue()) {
                        return q.L;
                    }
                }
                return q.M;
            case 16:
                v5.j("sort", 1, list);
                if (fVar.n() >= 2) {
                    List listT = fVar.t();
                    if (list.isEmpty()) {
                        jVar = null;
                    } else {
                        q qVarB11 = v4Var.b((q) list.get(0));
                        if (!(qVarB11 instanceof j)) {
                            throw new IllegalArgumentException("Comparator should be a method");
                        }
                        jVar = (j) qVarB11;
                    }
                    Collections.sort(listT, new c0(jVar, v4Var));
                    fVar.u();
                    Iterator it3 = listT.iterator();
                    int i5 = 0;
                    while (it3.hasNext()) {
                        fVar.x(i5, (q) it3.next());
                        i5++;
                    }
                }
                return fVar;
            case 17:
                if (list.isEmpty()) {
                    return new f();
                }
                int iA = (int) v5.a(v4Var.b((q) list.get(0)).g().doubleValue());
                if (iA < 0) {
                    iA = Math.max(0, iA + fVar.n());
                } else if (iA > fVar.n()) {
                    iA = fVar.n();
                }
                int iN4 = fVar.n();
                f fVar6 = new f();
                if (list.size() > 1) {
                    int iMax = Math.max(0, (int) v5.a(v4Var.b((q) list.get(1)).g().doubleValue()));
                    if (iMax > 0) {
                        for (int i6 = iA; i6 < Math.min(iN4, iA + iMax); i6++) {
                            fVar6.x(fVar6.n(), fVar.o(iA));
                            fVar.w(iA);
                        }
                    }
                    if (list.size() > 2) {
                        for (int i7 = 2; i7 < list.size(); i7++) {
                            q qVarB12 = v4Var.b((q) list.get(i7));
                            if (qVarB12 instanceof h) {
                                throw new IllegalArgumentException("Failed to parse elements to add");
                            }
                            fVar.v((iA + i7) - 2, qVarB12);
                        }
                    }
                } else {
                    while (iA < iN4) {
                        fVar6.x(fVar6.n(), fVar.o(iA));
                        fVar.x(iA, null);
                        iA++;
                    }
                }
                return fVar6;
            case 18:
                v5.h(str2, 0, list);
                return new u(fVar.q(Constants.ACCEPT_TIME_SEPARATOR_SP));
            case 19:
                if (!list.isEmpty()) {
                    f fVar7 = new f();
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        q qVarB13 = v4Var.b((q) it4.next());
                        if (qVarB13 instanceof h) {
                            throw new IllegalStateException("Argument evaluation failed");
                        }
                        fVar7.x(fVar7.n(), qVarB13);
                    }
                    int iN5 = fVar7.n();
                    Iterator itR5 = fVar.r();
                    while (itR5.hasNext()) {
                        Integer num2 = (Integer) itR5.next();
                        fVar7.x(num2.intValue() + iN5, fVar.o(num2.intValue()));
                    }
                    fVar.u();
                    Iterator itR6 = fVar7.r();
                    while (itR6.hasNext()) {
                        Integer num3 = (Integer) itR6.next();
                        fVar.x(num3.intValue(), fVar7.o(num3.intValue()));
                    }
                }
                return new i(Double.valueOf(fVar.n()));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    private static f b(f fVar, v4 v4Var, j jVar, Boolean bool, Boolean bool2) {
        f fVar2 = new f();
        Iterator itR = fVar.r();
        while (itR.hasNext()) {
            int iIntValue = ((Integer) itR.next()).intValue();
            if (fVar.A(iIntValue)) {
                q qVarC = jVar.c(v4Var, Arrays.asList(fVar.o(iIntValue), new i(Double.valueOf(iIntValue)), fVar));
                if (qVarC.b().equals(bool)) {
                    return fVar2;
                }
                if (bool2 == null || qVarC.b().equals(bool2)) {
                    fVar2.x(iIntValue, qVarC);
                }
            }
        }
        return fVar2;
    }

    private static q c(f fVar, v4 v4Var, List list, boolean z) {
        q qVarC;
        v5.i("reduce", 1, list);
        v5.j("reduce", 2, list);
        q qVarB = v4Var.b((q) list.get(0));
        if (!(qVarB instanceof j)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            qVarC = v4Var.b((q) list.get(1));
            if (qVarC instanceof h) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (fVar.n() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            qVarC = null;
        }
        j jVar = (j) qVarB;
        int iN = fVar.n();
        int i = z ? 0 : iN - 1;
        int i2 = z ? iN - 1 : 0;
        int i3 = true == z ? 1 : -1;
        if (qVarC == null) {
            qVarC = fVar.o(i);
            i += i3;
        }
        while ((i2 - i) * i3 >= 0) {
            if (fVar.A(i)) {
                qVarC = jVar.c(v4Var, Arrays.asList(qVarC, fVar.o(i), new i(Double.valueOf(i)), fVar));
                if (qVarC instanceof h) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i += i3;
            } else {
                i += i3;
            }
        }
        return qVarC;
    }
}
