package kotlin.collections;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Collections.kt */
/* JADX INFO: loaded from: classes3.dex */
public class w extends v {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    public static final class a<T> implements kotlin.y.d<T> {
        final /* synthetic */ Iterable a;

        public a(Iterable iterable) {
            this.a = iterable;
        }

        @Override // kotlin.y.d
        public Iterator<T> iterator() {
            return this.a.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: _Collections.kt */
    static final class b<T> extends kotlin.u.d.m implements kotlin.u.c.l<Integer, T> {
        final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i) {
            super(1);
            this.a = i;
        }

        public final T a(int i) {
            throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + this.a + '.');
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            a(num.intValue());
            throw null;
        }
    }

    public static double A(Iterable<Double> iterable) {
        kotlin.u.d.l.e(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        double dDoubleValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dDoubleValue += it.next().doubleValue();
            i++;
            if (i < 0) {
                o.p();
                throw null;
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dDoubleValue / ((double) i);
    }

    public static <T> boolean B(Iterable<? extends T> iterable, T t2) {
        kotlin.u.d.l.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(t2);
        }
        return I(iterable, t2) >= 0;
    }

    public static <T> List<T> C(List<? extends T> list, int i) {
        kotlin.u.d.l.e(list, "<this>");
        if (i >= 0) {
            return Y(list, kotlin.x.i.b(list.size() - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static final <T> T D(Iterable<? extends T> iterable, int i) {
        kotlin.u.d.l.e(iterable, "<this>");
        return iterable instanceof List ? (T) ((List) iterable).get(i) : (T) E(iterable, i, new b(i));
    }

    public static final <T> T E(Iterable<? extends T> iterable, int i, kotlin.u.c.l<? super Integer, ? extends T> lVar) {
        kotlin.u.d.l.e(iterable, "<this>");
        kotlin.u.d.l.e(lVar, "defaultValue");
        if (iterable instanceof List) {
            List list = (List) iterable;
            return (i < 0 || i > o.j(list)) ? lVar.invoke(Integer.valueOf(i)) : (T) list.get(i);
        }
        if (i < 0) {
            return lVar.invoke(Integer.valueOf(i));
        }
        int i2 = 0;
        for (T t2 : iterable) {
            int i3 = i2 + 1;
            if (i == i2) {
                return t2;
            }
            i2 = i3;
        }
        return lVar.invoke(Integer.valueOf(i));
    }

    public static final <T> T F(Iterable<? extends T> iterable) {
        kotlin.u.d.l.e(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) m.G((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static <T> T G(List<? extends T> list) {
        kotlin.u.d.l.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static <T> T H(List<? extends T> list, int i) {
        kotlin.u.d.l.e(list, "<this>");
        if (i < 0 || i > o.j(list)) {
            return null;
        }
        return list.get(i);
    }

    public static final <T> int I(Iterable<? extends T> iterable, T t2) {
        kotlin.u.d.l.e(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t2);
        }
        int i = 0;
        for (T t3 : iterable) {
            if (i < 0) {
                m.q();
                throw null;
            }
            if (kotlin.u.d.l.a(t2, t3)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final <T, A extends Appendable> A J(Iterable<? extends T> iterable, A a2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, kotlin.u.c.l<? super T, ? extends CharSequence> lVar) throws IOException {
        kotlin.u.d.l.e(iterable, "<this>");
        kotlin.u.d.l.e(a2, "buffer");
        kotlin.u.d.l.e(charSequence, "separator");
        kotlin.u.d.l.e(charSequence2, "prefix");
        kotlin.u.d.l.e(charSequence3, "postfix");
        kotlin.u.d.l.e(charSequence4, "truncated");
        a2.append(charSequence2);
        int i2 = 0;
        for (T t2 : iterable) {
            i2++;
            if (i2 > 1) {
                a2.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            kotlin.text.h.a(a2, t2, lVar);
        }
        if (i >= 0 && i2 > i) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    public static /* synthetic */ Appendable K(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, kotlin.u.c.l lVar, int i2, Object obj) throws IOException {
        J(iterable, appendable, (i2 & 2) != 0 ? ", " : charSequence, (i2 & 4) != 0 ? "" : charSequence2, (i2 & 8) == 0 ? charSequence3 : "", (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? "..." : charSequence4, (i2 & 64) != 0 ? null : lVar);
        return appendable;
    }

    public static final <T> String L(Iterable<? extends T> iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, kotlin.u.c.l<? super T, ? extends CharSequence> lVar) throws IOException {
        kotlin.u.d.l.e(iterable, "<this>");
        kotlin.u.d.l.e(charSequence, "separator");
        kotlin.u.d.l.e(charSequence2, "prefix");
        kotlin.u.d.l.e(charSequence3, "postfix");
        kotlin.u.d.l.e(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        J(iterable, sb, charSequence, charSequence2, charSequence3, i, charSequence4, lVar);
        String string = sb.toString();
        kotlin.u.d.l.d(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public static /* synthetic */ String M(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, kotlin.u.c.l lVar, int i2, Object obj) {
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
        return L(iterable, charSequence, charSequence5, charSequence6, i3, charSequence7, lVar);
    }

    public static <T> T N(List<? extends T> list) {
        kotlin.u.d.l.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(o.j(list));
    }

    public static <T> T O(List<? extends T> list) {
        kotlin.u.d.l.e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static <T extends Comparable<? super T>> T P(Iterable<? extends T> iterable) {
        kotlin.u.d.l.e(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    public static <T> List<T> Q(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        kotlin.u.d.l.e(iterable, "<this>");
        kotlin.u.d.l.e(iterable2, "elements");
        if (iterable instanceof Collection) {
            return R((Collection) iterable, iterable2);
        }
        ArrayList arrayList = new ArrayList();
        t.u(arrayList, iterable);
        t.u(arrayList, iterable2);
        return arrayList;
    }

    public static <T> List<T> R(Collection<? extends T> collection, Iterable<? extends T> iterable) {
        kotlin.u.d.l.e(collection, "<this>");
        kotlin.u.d.l.e(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            t.u(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static <T> List<T> S(Collection<? extends T> collection, T t2) {
        kotlin.u.d.l.e(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t2);
        return arrayList;
    }

    public static <T> T T(Collection<? extends T> collection, kotlin.w.c cVar) {
        kotlin.u.d.l.e(collection, "<this>");
        kotlin.u.d.l.e(cVar, "random");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return (T) D(collection, cVar.c(collection.size()));
    }

    public static <T> T U(Iterable<? extends T> iterable) {
        kotlin.u.d.l.e(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) V((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static final <T> T V(List<? extends T> list) {
        kotlin.u.d.l.e(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static <T> List<T> W(List<? extends T> list, kotlin.x.f fVar) {
        kotlin.u.d.l.e(list, "<this>");
        kotlin.u.d.l.e(fVar, "indices");
        return fVar.isEmpty() ? o.i() : a0(list.subList(fVar.j().intValue(), fVar.i().intValue() + 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> List<T> X(Iterable<? extends T> iterable, Comparator<? super T> comparator) {
        kotlin.u.d.l.e(iterable, "<this>");
        kotlin.u.d.l.e(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List<T> listB0 = b0(iterable);
            s.t(listB0, comparator);
            return listB0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return a0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        i.k(array, comparator);
        return i.b(array);
    }

    public static final <T> List<T> Y(Iterable<? extends T> iterable, int i) {
        kotlin.u.d.l.e(iterable, "<this>");
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return o.i();
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return a0(iterable);
            }
            if (i == 1) {
                return n.d(F(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return o.n(arrayList);
    }

    public static final <T, C extends Collection<? super T>> C Z(Iterable<? extends T> iterable, C c) {
        kotlin.u.d.l.e(iterable, "<this>");
        kotlin.u.d.l.e(c, "destination");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            c.add(it.next());
        }
        return c;
    }

    public static <T> List<T> a0(Iterable<? extends T> iterable) {
        kotlin.u.d.l.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return o.n(b0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return o.i();
        }
        if (size != 1) {
            return c0(collection);
        }
        return n.d(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static final <T> List<T> b0(Iterable<? extends T> iterable) {
        kotlin.u.d.l.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return c0((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        Z(iterable, arrayList);
        return arrayList;
    }

    public static <T> List<T> c0(Collection<? extends T> collection) {
        kotlin.u.d.l.e(collection, "<this>");
        return new ArrayList(collection);
    }

    public static <T> Set<T> d0(Iterable<? extends T> iterable) {
        kotlin.u.d.l.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Z(iterable, linkedHashSet);
            return l0.c(linkedHashSet);
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return l0.b();
        }
        if (size == 1) {
            return k0.a(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(f0.a(collection.size()));
        Z(iterable, linkedHashSet2);
        return linkedHashSet2;
    }

    public static <T> kotlin.y.d<T> z(Iterable<? extends T> iterable) {
        kotlin.u.d.l.e(iterable, "<this>");
        return new a(iterable);
    }
}
