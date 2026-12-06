package kotlin.u.d;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: TypeIntrinsics.java */
/* JADX INFO: loaded from: classes3.dex */
public class b0 {
    public static Collection a(Object obj) {
        if (!(obj instanceof kotlin.u.d.c0.a) || (obj instanceof kotlin.u.d.c0.b)) {
            return d(obj);
        }
        j(obj, "kotlin.collections.MutableCollection");
        throw null;
    }

    public static List b(Object obj) {
        if (!(obj instanceof kotlin.u.d.c0.a) || (obj instanceof kotlin.u.d.c0.c)) {
            return e(obj);
        }
        j(obj, "kotlin.collections.MutableList");
        throw null;
    }

    public static Object c(Object obj, int i) {
        if (obj == null || g(obj, i)) {
            return obj;
        }
        j(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    public static Collection d(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e2) {
            i(e2);
            throw null;
        }
    }

    public static List e(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e2) {
            i(e2);
            throw null;
        }
    }

    public static int f(Object obj) {
        if (obj instanceof h) {
            return ((h) obj).getArity();
        }
        if (obj instanceof kotlin.u.c.a) {
            return 0;
        }
        if (obj instanceof kotlin.u.c.l) {
            return 1;
        }
        if (obj instanceof kotlin.u.c.p) {
            return 2;
        }
        if (obj instanceof kotlin.u.c.q) {
            return 3;
        }
        if (obj instanceof kotlin.u.c.r) {
            return 4;
        }
        if (obj instanceof kotlin.u.c.s) {
            return 5;
        }
        if (obj instanceof kotlin.u.c.t) {
            return 6;
        }
        if (obj instanceof kotlin.u.c.u) {
            return 7;
        }
        if (obj instanceof kotlin.u.c.v) {
            return 8;
        }
        if (obj instanceof kotlin.u.c.w) {
            return 9;
        }
        if (obj instanceof kotlin.u.c.b) {
            return 10;
        }
        if (obj instanceof kotlin.u.c.c) {
            return 11;
        }
        if (obj instanceof kotlin.u.c.d) {
            return 12;
        }
        if (obj instanceof kotlin.u.c.e) {
            return 13;
        }
        if (obj instanceof kotlin.u.c.f) {
            return 14;
        }
        if (obj instanceof kotlin.u.c.g) {
            return 15;
        }
        if (obj instanceof kotlin.u.c.h) {
            return 16;
        }
        if (obj instanceof kotlin.u.c.i) {
            return 17;
        }
        if (obj instanceof kotlin.u.c.j) {
            return 18;
        }
        if (obj instanceof kotlin.u.c.k) {
            return 19;
        }
        if (obj instanceof kotlin.u.c.m) {
            return 20;
        }
        if (obj instanceof kotlin.u.c.n) {
            return 21;
        }
        return obj instanceof kotlin.u.c.o ? 22 : -1;
    }

    public static boolean g(Object obj, int i) {
        return (obj instanceof kotlin.c) && f(obj) == i;
    }

    private static <T extends Throwable> T h(T t2) {
        l.k(t2, b0.class.getName());
        return t2;
    }

    public static ClassCastException i(ClassCastException classCastException) {
        h(classCastException);
        throw classCastException;
    }

    public static void j(Object obj, String str) {
        k((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        throw null;
    }

    public static void k(String str) {
        i(new ClassCastException(str));
        throw null;
    }
}
