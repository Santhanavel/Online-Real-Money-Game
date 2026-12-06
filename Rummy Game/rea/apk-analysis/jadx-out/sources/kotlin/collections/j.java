package kotlin.collections;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Arrays.kt */
/* JADX INFO: loaded from: classes3.dex */
public class j extends i {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.kt */
    public static final class a<T> implements Iterable<T>, kotlin.u.d.c0.a {
        final /* synthetic */ Object[] a;

        public a(Object[] objArr) {
            this.a = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return kotlin.u.d.b.a(this.a);
        }
    }

    public static /* synthetic */ String A(int[] iArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, kotlin.u.c.l lVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            lVar = null;
        }
        return x(iArr, charSequence, charSequence5, charSequence6, i3, charSequence7, lVar);
    }

    public static /* synthetic */ String B(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, kotlin.u.c.l lVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            lVar = null;
        }
        return y(objArr, charSequence, charSequence5, charSequence6, i3, charSequence7, lVar);
    }

    public static char C(char[] cArr) {
        kotlin.u.d.l.e(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static <T> T D(T[] tArr) {
        kotlin.u.d.l.e(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static final <T> T[] E(T[] tArr, Comparator<? super T> comparator) {
        kotlin.u.d.l.e(tArr, "<this>");
        kotlin.u.d.l.e(comparator, "comparator");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        kotlin.u.d.l.d(tArr2, "copyOf(this, size)");
        i.k(tArr2, comparator);
        return tArr2;
    }

    public static <T> List<T> F(T[] tArr, Comparator<? super T> comparator) {
        kotlin.u.d.l.e(tArr, "<this>");
        kotlin.u.d.l.e(comparator, "comparator");
        return i.b(E(tArr, comparator));
    }

    public static <T> List<T> G(T[] tArr) {
        kotlin.u.d.l.e(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? H(tArr) : n.d(tArr[0]);
        }
        return o.i();
    }

    public static <T> List<T> H(T[] tArr) {
        kotlin.u.d.l.e(tArr, "<this>");
        return new ArrayList(o.f(tArr));
    }

    public static <T> Iterable<T> m(T[] tArr) {
        kotlin.u.d.l.e(tArr, "<this>");
        return tArr.length == 0 ? o.i() : new a(tArr);
    }

    public static <T> boolean n(T[] tArr, T t2) {
        kotlin.u.d.l.e(tArr, "<this>");
        return s(tArr, t2) >= 0;
    }

    public static final <T> List<T> o(T[] tArr) {
        kotlin.u.d.l.e(tArr, "<this>");
        ArrayList arrayList = new ArrayList();
        p(tArr, arrayList);
        return arrayList;
    }

    public static final <C extends Collection<? super T>, T> C p(T[] tArr, C c) {
        kotlin.u.d.l.e(tArr, "<this>");
        kotlin.u.d.l.e(c, "destination");
        int length = tArr.length;
        int i = 0;
        while (i < length) {
            T t2 = tArr[i];
            i++;
            if (t2 != null) {
                c.add(t2);
            }
        }
        return c;
    }

    public static <T> kotlin.x.f q(T[] tArr) {
        kotlin.u.d.l.e(tArr, "<this>");
        return new kotlin.x.f(0, r(tArr));
    }

    public static <T> int r(T[] tArr) {
        kotlin.u.d.l.e(tArr, "<this>");
        return tArr.length - 1;
    }

    public static final <T> int s(T[] tArr, T t2) {
        kotlin.u.d.l.e(tArr, "<this>");
        int i = 0;
        if (t2 == null) {
            int length = tArr.length;
            while (i < length) {
                int i2 = i + 1;
                if (tArr[i] == null) {
                    return i;
                }
                i = i2;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i < length2) {
            int i3 = i + 1;
            if (kotlin.u.d.l.a(t2, tArr[i])) {
                return i;
            }
            i = i3;
        }
        return -1;
    }

    public static final <A extends Appendable> A t(byte[] bArr, A a2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, kotlin.u.c.l<? super Byte, ? extends CharSequence> lVar) throws IOException {
        kotlin.u.d.l.e(bArr, "<this>");
        kotlin.u.d.l.e(a2, "buffer");
        kotlin.u.d.l.e(charSequence, "separator");
        kotlin.u.d.l.e(charSequence2, "prefix");
        kotlin.u.d.l.e(charSequence3, "postfix");
        kotlin.u.d.l.e(charSequence4, "truncated");
        a2.append(charSequence2);
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            byte b2 = bArr[i2];
            i2++;
            i3++;
            if (i3 > 1) {
                a2.append(charSequence);
            }
            if (i >= 0 && i3 > i) {
                break;
            }
            if (lVar != null) {
                a2.append(lVar.invoke(Byte.valueOf(b2)));
            } else {
                a2.append(String.valueOf((int) b2));
            }
        }
        if (i >= 0 && i3 > i) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    public static final <A extends Appendable> A u(int[] iArr, A a2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, kotlin.u.c.l<? super Integer, ? extends CharSequence> lVar) throws IOException {
        kotlin.u.d.l.e(iArr, "<this>");
        kotlin.u.d.l.e(a2, "buffer");
        kotlin.u.d.l.e(charSequence, "separator");
        kotlin.u.d.l.e(charSequence2, "prefix");
        kotlin.u.d.l.e(charSequence3, "postfix");
        kotlin.u.d.l.e(charSequence4, "truncated");
        a2.append(charSequence2);
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            i2++;
            i3++;
            if (i3 > 1) {
                a2.append(charSequence);
            }
            if (i >= 0 && i3 > i) {
                break;
            }
            if (lVar != null) {
                a2.append(lVar.invoke(Integer.valueOf(i4)));
            } else {
                a2.append(String.valueOf(i4));
            }
        }
        if (i >= 0 && i3 > i) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    public static final <T, A extends Appendable> A v(T[] tArr, A a2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, kotlin.u.c.l<? super T, ? extends CharSequence> lVar) throws IOException {
        kotlin.u.d.l.e(tArr, "<this>");
        kotlin.u.d.l.e(a2, "buffer");
        kotlin.u.d.l.e(charSequence, "separator");
        kotlin.u.d.l.e(charSequence2, "prefix");
        kotlin.u.d.l.e(charSequence3, "postfix");
        kotlin.u.d.l.e(charSequence4, "truncated");
        a2.append(charSequence2);
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            T t2 = tArr[i2];
            i2++;
            i3++;
            if (i3 > 1) {
                a2.append(charSequence);
            }
            if (i >= 0 && i3 > i) {
                break;
            }
            kotlin.text.h.a(a2, t2, lVar);
        }
        if (i >= 0 && i3 > i) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    public static final String w(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, kotlin.u.c.l<? super Byte, ? extends CharSequence> lVar) throws IOException {
        kotlin.u.d.l.e(bArr, "<this>");
        kotlin.u.d.l.e(charSequence, "separator");
        kotlin.u.d.l.e(charSequence2, "prefix");
        kotlin.u.d.l.e(charSequence3, "postfix");
        kotlin.u.d.l.e(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        t(bArr, sb, charSequence, charSequence2, charSequence3, i, charSequence4, lVar);
        String string = sb.toString();
        kotlin.u.d.l.d(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public static final String x(int[] iArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, kotlin.u.c.l<? super Integer, ? extends CharSequence> lVar) throws IOException {
        kotlin.u.d.l.e(iArr, "<this>");
        kotlin.u.d.l.e(charSequence, "separator");
        kotlin.u.d.l.e(charSequence2, "prefix");
        kotlin.u.d.l.e(charSequence3, "postfix");
        kotlin.u.d.l.e(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        u(iArr, sb, charSequence, charSequence2, charSequence3, i, charSequence4, lVar);
        String string = sb.toString();
        kotlin.u.d.l.d(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public static final <T> String y(T[] tArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, kotlin.u.c.l<? super T, ? extends CharSequence> lVar) throws IOException {
        kotlin.u.d.l.e(tArr, "<this>");
        kotlin.u.d.l.e(charSequence, "separator");
        kotlin.u.d.l.e(charSequence2, "prefix");
        kotlin.u.d.l.e(charSequence3, "postfix");
        kotlin.u.d.l.e(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        v(tArr, sb, charSequence, charSequence2, charSequence3, i, charSequence4, lVar);
        String string = sb.toString();
        kotlin.u.d.l.d(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public static /* synthetic */ String z(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, kotlin.u.c.l lVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            lVar = null;
        }
        return w(bArr, charSequence, charSequence5, charSequence6, i3, charSequence7, lVar);
    }
}
