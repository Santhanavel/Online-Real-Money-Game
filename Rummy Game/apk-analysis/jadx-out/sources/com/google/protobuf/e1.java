package com.google.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: SchemaUtil.java */
/* JADX INFO: loaded from: classes2.dex */
final class e1 {
    private static final Class<?> a = B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i1<?, ?> f4927b = C(false);
    private static final i1<?, ?> c = C(true);
    private static final i1<?, ?> d = new k1();

    static <UT, UB> UB A(int i, List<Integer> list, x.e eVar, UB ub, i1<UT, UB> i1Var) {
        if (eVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (eVar.a(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) L(i, iIntValue, ub, i1Var);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!eVar.a(iIntValue2)) {
                    ub = (UB) L(i, iIntValue2, ub, i1Var);
                    it.remove();
                }
            }
        }
        return ub;
    }

    private static Class<?> B() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static i1<?, ?> C(boolean z) {
        try {
            Class<?> clsD = D();
            if (clsD == null) {
                return null;
            }
            return (i1) clsD.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> D() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static <T, FT extends t.b<FT>> void E(p<FT> pVar, T t2, T t3) {
        t<T> tVarC = pVar.c(t3);
        if (tVarC.n()) {
            return;
        }
        pVar.d(t2).u(tVarC);
    }

    static <T> void F(i0 i0Var, T t2, T t3, long j) {
        m1.S(t2, j, i0Var.a(m1.C(t2, j), m1.C(t3, j)));
    }

    static <T, UT, UB> void G(i1<UT, UB> i1Var, T t2, T t3) {
        i1Var.p(t2, i1Var.k(i1Var.g(t2), i1Var.g(t3)));
    }

    public static i1<?, ?> H() {
        return f4927b;
    }

    public static i1<?, ?> I() {
        return c;
    }

    public static void J(Class<?> cls) {
        Class<?> cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean K(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    static <UT, UB> UB L(int i, int i2, UB ub, i1<UT, UB> i1Var) {
        if (ub == null) {
            ub = i1Var.n();
        }
        i1Var.e(ub, i, i2);
        return ub;
    }

    public static i1<?, ?> M() {
        return d;
    }

    public static void N(int i, List<Boolean> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.B(i, list, z);
    }

    public static void O(int i, List<h> list, Writer writer) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.O(i, list);
    }

    public static void P(int i, List<Double> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.M(i, list, z);
    }

    public static void Q(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.L(i, list, z);
    }

    public static void R(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.A(i, list, z);
    }

    public static void S(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.x(i, list, z);
    }

    public static void T(int i, List<Float> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.c(i, list, z);
    }

    public static void U(int i, List<?> list, Writer writer, c1 c1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.b(i, list, c1Var);
    }

    public static void V(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.p(i, list, z);
    }

    public static void W(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.K(i, list, z);
    }

    public static void X(int i, List<?> list, Writer writer, c1 c1Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.a(i, list, c1Var);
    }

    public static void Y(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.y(i, list, z);
    }

    public static void Z(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.h(i, list, z);
    }

    static int a(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? CodedOutputStream.U(i) + CodedOutputStream.C(size) : size * CodedOutputStream.d(i, true);
    }

    public static void a0(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.I(i, list, z);
    }

    static int b(List<?> list) {
        return list.size();
    }

    public static void b0(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.E(i, list, z);
    }

    static int c(int i, List<h> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = size * CodedOutputStream.U(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iU += CodedOutputStream.h(list.get(i2));
        }
        return iU;
    }

    public static void c0(int i, List<String> list, Writer writer) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.m(i, list);
    }

    static int d(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        return z ? CodedOutputStream.U(i) + CodedOutputStream.C(iE) : iE + (size * CodedOutputStream.U(i));
    }

    public static void d0(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.D(i, list, z);
    }

    static int e(List<Integer> list) {
        int iL;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w) {
            w wVar = (w) list;
            iL = 0;
            while (i < size) {
                iL += CodedOutputStream.l(wVar.getInt(i));
                i++;
            }
        } else {
            iL = 0;
            while (i < size) {
                iL += CodedOutputStream.l(list.get(i).intValue());
                i++;
            }
        }
        return iL;
    }

    public static void e0(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.i(i, list, z);
    }

    static int f(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? CodedOutputStream.U(i) + CodedOutputStream.C(size * 4) : size * CodedOutputStream.m(i, 0);
    }

    static int g(List<?> list) {
        return list.size() * 4;
    }

    static int h(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? CodedOutputStream.U(i) + CodedOutputStream.C(size * 8) : size * CodedOutputStream.o(i, 0L);
    }

    static int i(List<?> list) {
        return list.size() * 8;
    }

    static int j(int i, List<n0> list, c1 c1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iS += CodedOutputStream.s(i, list.get(i2), c1Var);
        }
        return iS;
    }

    static int k(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = l(list);
        return z ? CodedOutputStream.U(i) + CodedOutputStream.C(iL) : iL + (size * CodedOutputStream.U(i));
    }

    static int l(List<Integer> list) {
        int iW;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w) {
            w wVar = (w) list;
            iW = 0;
            while (i < size) {
                iW += CodedOutputStream.w(wVar.getInt(i));
                i++;
            }
        } else {
            iW = 0;
            while (i < size) {
                iW += CodedOutputStream.w(list.get(i).intValue());
                i++;
            }
        }
        return iW;
    }

    static int m(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        int iN = n(list);
        return z ? CodedOutputStream.U(i) + CodedOutputStream.C(iN) : iN + (list.size() * CodedOutputStream.U(i));
    }

    static int n(List<Long> list) {
        int iY;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof e0) {
            e0 e0Var = (e0) list;
            iY = 0;
            while (i < size) {
                iY += CodedOutputStream.y(e0Var.k(i));
                i++;
            }
        } else {
            iY = 0;
            while (i < size) {
                iY += CodedOutputStream.y(list.get(i).longValue());
                i++;
            }
        }
        return iY;
    }

    static int o(int i, Object obj, c1 c1Var) {
        return obj instanceof a0 ? CodedOutputStream.A(i, (a0) obj) : CodedOutputStream.F(i, (n0) obj, c1Var);
    }

    static int p(int i, List<?> list, c1 c1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iU = CodedOutputStream.U(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iU += obj instanceof a0 ? CodedOutputStream.B((a0) obj) : CodedOutputStream.H((n0) obj, c1Var);
        }
        return iU;
    }

    static int q(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = r(list);
        return z ? CodedOutputStream.U(i) + CodedOutputStream.C(iR) : iR + (size * CodedOutputStream.U(i));
    }

    static int r(List<Integer> list) {
        int iP;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w) {
            w wVar = (w) list;
            iP = 0;
            while (i < size) {
                iP += CodedOutputStream.P(wVar.getInt(i));
                i++;
            }
        } else {
            iP = 0;
            while (i < size) {
                iP += CodedOutputStream.P(list.get(i).intValue());
                i++;
            }
        }
        return iP;
    }

    static int s(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z ? CodedOutputStream.U(i) + CodedOutputStream.C(iT) : iT + (size * CodedOutputStream.U(i));
    }

    static int t(List<Long> list) {
        int iR;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof e0) {
            e0 e0Var = (e0) list;
            iR = 0;
            while (i < size) {
                iR += CodedOutputStream.R(e0Var.k(i));
                i++;
            }
        } else {
            iR = 0;
            while (i < size) {
                iR += CodedOutputStream.R(list.get(i).longValue());
                i++;
            }
        }
        return iR;
    }

    static int u(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iU = CodedOutputStream.U(i) * size;
        if (list instanceof c0) {
            c0 c0Var = (c0) list;
            while (i2 < size) {
                Object objA0 = c0Var.A0(i2);
                iU += objA0 instanceof h ? CodedOutputStream.h((h) objA0) : CodedOutputStream.T((String) objA0);
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iU += obj instanceof h ? CodedOutputStream.h((h) obj) : CodedOutputStream.T((String) obj);
                i2++;
            }
        }
        return iU;
    }

    static int v(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = w(list);
        return z ? CodedOutputStream.U(i) + CodedOutputStream.C(iW) : iW + (size * CodedOutputStream.U(i));
    }

    static int w(List<Integer> list) {
        int iW;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w) {
            w wVar = (w) list;
            iW = 0;
            while (i < size) {
                iW += CodedOutputStream.W(wVar.getInt(i));
                i++;
            }
        } else {
            iW = 0;
            while (i < size) {
                iW += CodedOutputStream.W(list.get(i).intValue());
                i++;
            }
        }
        return iW;
    }

    static int x(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return z ? CodedOutputStream.U(i) + CodedOutputStream.C(iY) : iY + (size * CodedOutputStream.U(i));
    }

    static int y(List<Long> list) {
        int iY;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof e0) {
            e0 e0Var = (e0) list;
            iY = 0;
            while (i < size) {
                iY += CodedOutputStream.Y(e0Var.k(i));
                i++;
            }
        } else {
            iY = 0;
            while (i < size) {
                iY += CodedOutputStream.Y(list.get(i).longValue());
                i++;
            }
        }
        return iY;
    }

    static <UT, UB> UB z(int i, List<Integer> list, x.d<?> dVar, UB ub, i1<UT, UB> i1Var) {
        if (dVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (dVar.a(iIntValue) != null) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) L(i, iIntValue, ub, i1Var);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (dVar.a(iIntValue2) == null) {
                    ub = (UB) L(i, iIntValue2, ub, i1Var);
                    it.remove();
                }
            }
        }
        return ub;
    }
}
