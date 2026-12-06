package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class ka {
    private static final Class a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final za f3724b;
    private static final za c;
    private static final za d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        f3724b = C(false);
        c = C(true);
        d = new bb();
    }

    static int A(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (d8.a(i << 3) + 1);
    }

    static void B(s9 s9Var, Object obj, Object obj2, long j) {
        jb.x(obj, j, s9.b(jb.k(obj, j), jb.k(obj2, j)));
    }

    private static za C(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (za) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    static int D(List list) {
        return list.size();
    }

    static int E(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = size * d8.D(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iD += d8.x((w7) list.get(i2));
        }
        return iD;
    }

    static int F(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return G(list) + (size * d8.D(i));
    }

    static int G(List list) {
        int iZ;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w8) {
            w8 w8Var = (w8) list;
            iZ = 0;
            while (i < size) {
                iZ += d8.z(w8Var.b(i));
                i++;
            }
        } else {
            iZ = 0;
            while (i < size) {
                iZ += d8.z(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZ;
    }

    static int H(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (d8.a(i << 3) + 4);
    }

    static int I(List list) {
        return list.size() * 4;
    }

    static int J(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (d8.a(i << 3) + 8);
    }

    static int K(List list) {
        return list.size() * 8;
    }

    static int L(int i, List list, ia iaVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iY += d8.y(i, (x9) list.get(i2), iaVar);
        }
        return iY;
    }

    static int M(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return N(list) + (size * d8.D(i));
    }

    static int N(List list) {
        int iZ;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w8) {
            w8 w8Var = (w8) list;
            iZ = 0;
            while (i < size) {
                iZ += d8.z(w8Var.b(i));
                i++;
            }
        } else {
            iZ = 0;
            while (i < size) {
                iZ += d8.z(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iZ;
    }

    static int O(int i, List list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return P(list) + (list.size() * d8.D(i));
    }

    static int P(List list) {
        int iB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof l9) {
            l9 l9Var = (l9) list;
            iB = 0;
            while (i < size) {
                iB += d8.b(l9Var.l(i));
                i++;
            }
        } else {
            iB = 0;
            while (i < size) {
                iB += d8.b(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iB;
    }

    static int Q(int i, Object obj, ia iaVar) {
        if (!(obj instanceof c9)) {
            return d8.a(i << 3) + d8.B((x9) obj, iaVar);
        }
        int iA = d8.a(i << 3);
        int iA2 = ((c9) obj).a();
        return iA + d8.a(iA2) + iA2;
    }

    static int R(int i, List list, ia iaVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = d8.D(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iD += obj instanceof c9 ? d8.A((c9) obj) : d8.B((x9) obj, iaVar);
        }
        return iD;
    }

    static int S(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return T(list) + (size * d8.D(i));
    }

    static int T(List list) {
        int iA;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w8) {
            w8 w8Var = (w8) list;
            iA = 0;
            while (i < size) {
                int iB = w8Var.b(i);
                iA += d8.a((iB >> 31) ^ (iB + iB));
                i++;
            }
        } else {
            iA = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iA += d8.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
        }
        return iA;
    }

    static int U(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return V(list) + (size * d8.D(i));
    }

    static int V(List list) {
        int iB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof l9) {
            l9 l9Var = (l9) list;
            iB = 0;
            while (i < size) {
                long jL = l9Var.l(i);
                iB += d8.b((jL >> 63) ^ (jL + jL));
                i++;
            }
        } else {
            iB = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iB += d8.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
        }
        return iB;
    }

    static int W(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iD = d8.D(i) * size;
        if (list instanceof e9) {
            e9 e9Var = (e9) list;
            while (i2 < size) {
                Object objN = e9Var.N(i2);
                iD += objN instanceof w7 ? d8.x((w7) objN) : d8.C((String) objN);
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iD += obj instanceof w7 ? d8.x((w7) obj) : d8.C((String) obj);
                i2++;
            }
        }
        return iD;
    }

    static int X(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return Y(list) + (size * d8.D(i));
    }

    static int Y(List list) {
        int iA;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w8) {
            w8 w8Var = (w8) list;
            iA = 0;
            while (i < size) {
                iA += d8.a(w8Var.b(i));
                i++;
            }
        } else {
            iA = 0;
            while (i < size) {
                iA += d8.a(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iA;
    }

    static int Z(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return a0(list) + (size * d8.D(i));
    }

    public static za a() {
        return c;
    }

    static int a0(List list) {
        int iB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof l9) {
            l9 l9Var = (l9) list;
            iB = 0;
            while (i < size) {
                iB += d8.b(l9Var.l(i));
                i++;
            }
        } else {
            iB = 0;
            while (i < size) {
                iB += d8.b(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iB;
    }

    public static za b() {
        return d;
    }

    public static za b0() {
        return f3724b;
    }

    static Object c(int i, List list, x8 x8Var, Object obj, za zaVar) {
        if (x8Var == null) {
            return obj;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = ((Integer) list.get(i3)).intValue();
                if (x8Var.l(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    obj = d(i, iIntValue, obj, zaVar);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
                return obj;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!x8Var.l(iIntValue2)) {
                    obj = d(i, iIntValue2, obj, zaVar);
                    it.remove();
                }
            }
        }
        return obj;
    }

    static Object d(int i, int i2, Object obj, za zaVar) {
        if (obj == null) {
            obj = zaVar.e();
        }
        zaVar.f(obj, i, i2);
        return obj;
    }

    static void e(j8 j8Var, Object obj, Object obj2) {
        j8Var.a(obj2);
        throw null;
    }

    static void f(za zaVar, Object obj, Object obj2) {
        zaVar.h(obj, zaVar.d(zaVar.c(obj), zaVar.c(obj2)));
    }

    public static void g(Class cls) {
        Class cls2;
        if (!v8.class.isAssignableFrom(cls) && (cls2 = a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void h(int i, List list, qb qbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.k(i, list, z);
    }

    public static void i(int i, List list, qb qbVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.c(i, list);
    }

    public static void j(int i, List list, qb qbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.B(i, list, z);
    }

    public static void k(int i, List list, qb qbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.q(i, list, z);
    }

    public static void l(int i, List list, qb qbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.n(i, list, z);
    }

    public static void m(int i, List list, qb qbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.u(i, list, z);
    }

    public static void n(int i, List list, qb qbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.E(i, list, z);
    }

    public static void o(int i, List list, qb qbVar, ia iaVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((e8) qbVar).H(i, list.get(i2), iaVar);
        }
    }

    public static void p(int i, List list, qb qbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.o(i, list, z);
    }

    public static void q(int i, List list, qb qbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.y(i, list, z);
    }

    public static void r(int i, List list, qb qbVar, ia iaVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((e8) qbVar).d(i, list.get(i2), iaVar);
        }
    }

    public static void s(int i, List list, qb qbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.A(i, list, z);
    }

    public static void t(int i, List list, qb qbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.b(i, list, z);
    }

    public static void u(int i, List list, qb qbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.x(i, list, z);
    }

    public static void v(int i, List list, qb qbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.G(i, list, z);
    }

    public static void w(int i, List list, qb qbVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.s(i, list);
    }

    public static void x(int i, List list, qb qbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.m(i, list, z);
    }

    public static void y(int i, List list, qb qbVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        qbVar.z(i, list, z);
    }

    static boolean z(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
