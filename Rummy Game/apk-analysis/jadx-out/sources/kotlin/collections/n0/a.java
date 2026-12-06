package kotlin.collections.n0;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.collections.c;
import kotlin.collections.e;
import kotlin.collections.f;
import kotlin.u.d.l;

/* JADX INFO: compiled from: ListBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a<E> extends c<E> implements List<E>, RandomAccess, Serializable, kotlin.u.d.c0.c {
    private E[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5827b;
    private int c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a<E> f5828e;
    private final a<E> f;

    /* JADX INFO: renamed from: kotlin.collections.n0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ListBuilder.kt */
    private static final class C0326a<E> implements ListIterator<E>, Object {
        private final a<E> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5829b;
        private int c;

        public C0326a(a<E> aVar, int i) {
            l.e(aVar, "list");
            this.a = aVar;
            this.f5829b = i;
            this.c = -1;
        }

        @Override // java.util.ListIterator
        public void add(E e2) {
            a<E> aVar = this.a;
            int i = this.f5829b;
            this.f5829b = i + 1;
            aVar.add(i, e2);
            this.c = -1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f5829b < ((a) this.a).c;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f5829b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            if (this.f5829b >= ((a) this.a).c) {
                throw new NoSuchElementException();
            }
            int i = this.f5829b;
            this.f5829b = i + 1;
            this.c = i;
            return (E) ((a) this.a).a[((a) this.a).f5827b + this.c];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f5829b;
        }

        @Override // java.util.ListIterator
        public E previous() {
            int i = this.f5829b;
            if (i <= 0) {
                throw new NoSuchElementException();
            }
            int i2 = i - 1;
            this.f5829b = i2;
            this.c = i2;
            return (E) ((a) this.a).a[((a) this.a).f5827b + this.c];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f5829b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            if (!(this.c != -1)) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
            }
            this.a.remove(this.c);
            this.f5829b = this.c;
            this.c = -1;
        }

        @Override // java.util.ListIterator
        public void set(E e2) {
            if (!(this.c != -1)) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
            }
            this.a.set(this.c, e2);
        }
    }

    private a(E[] eArr, int i, int i2, boolean z, a<E> aVar, a<E> aVar2) {
        this.a = eArr;
        this.f5827b = i;
        this.c = i2;
        this.d = z;
        this.f5828e = aVar;
        this.f = aVar2;
    }

    private final void i(int i, Collection<? extends E> collection, int i2) {
        a<E> aVar = this.f5828e;
        if (aVar != null) {
            aVar.i(i, collection, i2);
            this.a = this.f5828e.a;
            this.c += i2;
        } else {
            t(i, i2);
            Iterator<? extends E> it = collection.iterator();
            for (int i3 = 0; i3 < i2; i3++) {
                this.a[i + i3] = it.next();
            }
        }
    }

    private final void j(int i, E e2) {
        a<E> aVar = this.f5828e;
        if (aVar == null) {
            t(i, 1);
            this.a[i] = e2;
        } else {
            aVar.j(i, e2);
            this.a = this.f5828e.a;
            this.c++;
        }
    }

    private final void n() {
        if (u()) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean o(List<?> list) {
        return b.h(this.a, this.f5827b, this.c, list);
    }

    private final void q(int i) {
        if (this.f5828e != null) {
            throw new IllegalStateException();
        }
        if (i < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.a;
        if (i > eArr.length) {
            this.a = (E[]) b.e(this.a, e.a.a(eArr.length, i));
        }
    }

    private final void r(int i) {
        q(this.c + i);
    }

    private final void t(int i, int i2) {
        r(i2);
        E[] eArr = this.a;
        f.d(eArr, eArr, i + i2, i, this.f5827b + this.c);
        this.c += i2;
    }

    private final boolean u() {
        a<E> aVar;
        return this.d || ((aVar = this.f) != null && aVar.d);
    }

    private final E v(int i) {
        a<E> aVar = this.f5828e;
        if (aVar != null) {
            E eV = aVar.v(i);
            this.c--;
            return eV;
        }
        E[] eArr = this.a;
        E e2 = eArr[i];
        f.d(eArr, eArr, i, i + 1, this.f5827b + this.c);
        b.f(this.a, (this.f5827b + this.c) - 1);
        this.c--;
        return e2;
    }

    private final void w(int i, int i2) {
        a<E> aVar = this.f5828e;
        if (aVar != null) {
            aVar.w(i, i2);
        } else {
            E[] eArr = this.a;
            f.d(eArr, eArr, i, i + i2, this.c);
            E[] eArr2 = this.a;
            int i3 = this.c;
            b.g(eArr2, i3 - i2, i3);
        }
        this.c -= i2;
    }

    private final int x(int i, int i2, Collection<? extends E> collection, boolean z) {
        a<E> aVar = this.f5828e;
        if (aVar != null) {
            int iX = aVar.x(i, i2, collection, z);
            this.c -= iX;
            return iX;
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i + i3;
            if (collection.contains(this.a[i5]) == z) {
                E[] eArr = this.a;
                i3++;
                eArr[i4 + i] = eArr[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        E[] eArr2 = this.a;
        f.d(eArr2, eArr2, i + i4, i2 + i, this.c);
        E[] eArr3 = this.a;
        int i7 = this.c;
        b.g(eArr3, i7 - i6, i7);
        this.c -= i6;
        return i6;
    }

    @Override // kotlin.collections.c
    public int a() {
        return this.c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e2) {
        n();
        j(this.f5827b + this.c, e2);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> collection) {
        l.e(collection, "elements");
        n();
        int size = collection.size();
        i(this.f5827b + this.c, collection, size);
        return size > 0;
    }

    @Override // kotlin.collections.c
    public E b(int i) {
        n();
        kotlin.collections.b.a.a(i, this.c);
        return v(this.f5827b + i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        n();
        w(this.f5827b, this.c);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof List) && o((List) obj));
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        kotlin.collections.b.a.a(i, this.c);
        return this.a[this.f5827b + i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return b.i(this.a, this.f5827b, this.c);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i = 0; i < this.c; i++) {
            if (l.a(this.a[this.f5827b + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new C0326a(this, 0);
    }

    public final List<E> k() {
        if (this.f5828e != null) {
            throw new IllegalStateException();
        }
        n();
        this.d = true;
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i = this.c - 1; i >= 0; i--) {
            if (l.a(this.a[this.f5827b + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator() {
        return new C0326a(this, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        n();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            remove(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<? extends Object> collection) {
        l.e(collection, "elements");
        n();
        return x(this.f5827b, this.c, collection, false) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<? extends Object> collection) {
        l.e(collection, "elements");
        n();
        return x(this.f5827b, this.c, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i, E e2) {
        n();
        kotlin.collections.b.a.a(i, this.c);
        E[] eArr = this.a;
        int i2 = this.f5827b;
        E e3 = eArr[i2 + i];
        eArr[i2 + i] = e2;
        return e3;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<E> subList(int i, int i2) {
        kotlin.collections.b.a.c(i, i2, this.c);
        E[] eArr = this.a;
        int i3 = this.f5827b + i;
        int i4 = i2 - i;
        boolean z = this.d;
        a<E> aVar = this.f;
        return new a(eArr, i3, i4, z, this, aVar == null ? this : aVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        l.e(tArr, "destination");
        int length = tArr.length;
        int i = this.c;
        if (length < i) {
            E[] eArr = this.a;
            int i2 = this.f5827b;
            T[] tArr2 = (T[]) Arrays.copyOfRange(eArr, i2, i + i2, tArr.getClass());
            l.d(tArr2, "copyOfRange(array, offse…h, destination.javaClass)");
            return tArr2;
        }
        E[] eArr2 = this.a;
        int i3 = this.f5827b;
        f.d(eArr2, tArr, 0, i3, i + i3);
        int length2 = tArr.length;
        int i4 = this.c;
        if (length2 > i4) {
            tArr[i4] = null;
        }
        return tArr;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return b.j(this.a, this.f5827b, this.c);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int i) {
        kotlin.collections.b.a.b(i, this.c);
        return new C0326a(this, i);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, E e2) {
        n();
        kotlin.collections.b.a.b(i, this.c);
        j(this.f5827b + i, e2);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        l.e(collection, "elements");
        n();
        kotlin.collections.b.a.b(i, this.c);
        int size = collection.size();
        i(this.f5827b + i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        E[] eArr = this.a;
        int i = this.f5827b;
        return f.h(eArr, i, this.c + i);
    }

    public a() {
        this(10);
    }

    public a(int i) {
        this(b.d(i), 0, 0, false, null, null);
    }
}
