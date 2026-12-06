package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Collections.kt */
/* JADX INFO: loaded from: classes3.dex */
public class o extends n {
    public static <T> ArrayList<T> e(T... tArr) {
        kotlin.u.d.l.e(tArr, "elements");
        return tArr.length == 0 ? new ArrayList<>() : new ArrayList<>(new d(tArr, true));
    }

    public static final <T> Collection<T> f(T[] tArr) {
        kotlin.u.d.l.e(tArr, "<this>");
        return new d(tArr, false);
    }

    public static final <T extends Comparable<? super T>> int g(List<? extends T> list, T t2, int i, int i2) {
        kotlin.u.d.l.e(list, "<this>");
        o(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int iA = kotlin.s.b.a(list.get(i4), t2);
            if (iA < 0) {
                i = i4 + 1;
            } else {
                if (iA <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    public static /* synthetic */ int h(List list, Comparable comparable, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = list.size();
        }
        return g(list, comparable, i, i2);
    }

    public static <T> List<T> i() {
        return y.a;
    }

    public static <T> int j(List<? extends T> list) {
        kotlin.u.d.l.e(list, "<this>");
        return list.size() - 1;
    }

    public static <T> List<T> k(T... tArr) {
        kotlin.u.d.l.e(tArr, "elements");
        return tArr.length > 0 ? i.b(tArr) : i();
    }

    public static <T> List<T> l(T... tArr) {
        kotlin.u.d.l.e(tArr, "elements");
        return j.o(tArr);
    }

    public static <T> List<T> m(T... tArr) {
        kotlin.u.d.l.e(tArr, "elements");
        return tArr.length == 0 ? new ArrayList() : new ArrayList(new d(tArr, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> List<T> n(List<? extends T> list) {
        kotlin.u.d.l.e(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : n.d(list.get(0));
        }
        return i();
    }

    private static final void o(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException("fromIndex (" + i2 + ") is greater than toIndex (" + i3 + ").");
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i2 + ") is less than zero.");
        }
        if (i3 <= i) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i + ").");
    }

    public static final void p() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void q() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
