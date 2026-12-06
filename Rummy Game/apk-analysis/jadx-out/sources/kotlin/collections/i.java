package kotlin.collections;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _ArraysJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
public class i extends h {
    public static <T> List<T> b(T[] tArr) {
        kotlin.u.d.l.e(tArr, "<this>");
        List<T> listA = k.a(tArr);
        kotlin.u.d.l.d(listA, "asList(this)");
        return listA;
    }

    public static byte[] c(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        kotlin.u.d.l.e(bArr, "<this>");
        kotlin.u.d.l.e(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
        return bArr2;
    }

    public static <T> T[] d(T[] tArr, T[] tArr2, int i, int i2, int i3) {
        kotlin.u.d.l.e(tArr, "<this>");
        kotlin.u.d.l.e(tArr2, "destination");
        System.arraycopy(tArr, i2, tArr2, i, i3 - i2);
        return tArr2;
    }

    public static /* synthetic */ byte[] e(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        f.c(bArr, bArr2, i, i2, i3);
        return bArr2;
    }

    public static /* synthetic */ Object[] f(Object[] objArr, Object[] objArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        f.d(objArr, objArr2, i, i2, i3);
        return objArr2;
    }

    public static byte[] g(byte[] bArr, int i, int i2) {
        kotlin.u.d.l.e(bArr, "<this>");
        g.a(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        kotlin.u.d.l.d(bArrCopyOfRange, "copyOfRange(this, fromIndex, toIndex)");
        return bArrCopyOfRange;
    }

    public static <T> T[] h(T[] tArr, int i, int i2) {
        kotlin.u.d.l.e(tArr, "<this>");
        g.a(i2, tArr.length);
        T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i, i2);
        kotlin.u.d.l.d(tArr2, "copyOfRange(this, fromIndex, toIndex)");
        return tArr2;
    }

    public static <T> void i(T[] tArr, T t2, int i, int i2) {
        kotlin.u.d.l.e(tArr, "<this>");
        Arrays.fill(tArr, i, i2, t2);
    }

    public static /* synthetic */ void j(Object[] objArr, Object obj, int i, int i2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        i(objArr, obj, i, i2);
    }

    public static final <T> void k(T[] tArr, Comparator<? super T> comparator) {
        kotlin.u.d.l.e(tArr, "<this>");
        kotlin.u.d.l.e(comparator, "comparator");
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }

    public static <T> void l(T[] tArr, Comparator<? super T> comparator, int i, int i2) {
        kotlin.u.d.l.e(tArr, "<this>");
        kotlin.u.d.l.e(comparator, "comparator");
        Arrays.sort(tArr, i, i2, comparator);
    }
}
