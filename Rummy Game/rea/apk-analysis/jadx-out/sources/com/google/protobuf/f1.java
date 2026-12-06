package com.google.protobuf;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SmallSortedMap.java */
/* JADX INFO: loaded from: classes2.dex */
class f1<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<f1<K, V>.e> f4930b;
    private Map<K, V> c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile f1<K, V>.g f4931e;
    private Map<K, V> f;
    private volatile f1<K, V>.c g;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    /* JADX INFO: compiled from: SmallSortedMap.java */
    static class a<FieldDescriptorType> extends f1<FieldDescriptorType, Object> {
        a(int i) {
            super(i, null);
        }

        @Override // com.google.protobuf.f1
        public void p() {
            if (!o()) {
                for (int i = 0; i < k(); i++) {
                    Map.Entry<FieldDescriptorType, Object> entryJ = j(i);
                    if (((t.b) entryJ.getKey()).I()) {
                        entryJ.setValue(Collections.unmodifiableList((List) entryJ.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : m()) {
                    if (((t.b) entry.getKey()).I()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.p();
        }

        @Override // com.google.protobuf.f1, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.put((t.b) obj, obj2);
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class c extends f1<K, V>.g {
        private c() {
            super(f1.this, null);
        }

        @Override // com.google.protobuf.f1.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(f1.this, null);
        }

        /* synthetic */ c(f1 f1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private static class d {
        private static final Iterator<Object> a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable<Object> f4934b = new b();

        /* JADX INFO: compiled from: SmallSortedMap.java */
        static class a implements Iterator<Object> {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: compiled from: SmallSortedMap.java */
        static class b implements Iterable<Object> {
            b() {
            }

            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.a;
            }
        }

        static <T> Iterable<T> b() {
            return (Iterable<T>) f4934b;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class e implements Map.Entry<K, V>, Comparable<f1<K, V>.e> {
        private final K a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private V f4935b;

        e(f1 f1Var, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        private boolean b(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(f1<K, V>.e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b(this.a, entry.getKey()) && b(this.f4935b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f4935b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.a;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.f4935b;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            f1.this.g();
            V v2 = this.f4935b;
            this.f4935b = v;
            return v2;
        }

        public String toString() {
            return this.a + "=" + this.f4935b;
        }

        e(K k, V v) {
            this.a = k;
            this.f4935b = v;
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class g extends AbstractSet<Map.Entry<K, V>> {
        private g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            f1.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            f1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = f1.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(f1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            f1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return f1.this.size();
        }

        /* synthetic */ g(f1 f1Var, a aVar) {
            this();
        }
    }

    /* synthetic */ f1(int i, a aVar) {
        this(i);
    }

    private int f(K k) {
        int size = this.f4930b.size() - 1;
        if (size >= 0) {
            int iCompareTo = k.compareTo(this.f4930b.get(size).getKey());
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) / 2;
            int iCompareTo2 = k.compareTo(this.f4930b.get(i2).getKey());
            if (iCompareTo2 < 0) {
                size = i2 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i2;
                }
                i = i2 + 1;
            }
        }
        return -(i + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.d) {
            throw new UnsupportedOperationException();
        }
    }

    private void i() {
        g();
        if (!this.f4930b.isEmpty() || (this.f4930b instanceof ArrayList)) {
            return;
        }
        this.f4930b = new ArrayList(this.a);
    }

    private SortedMap<K, V> n() {
        g();
        if (this.c.isEmpty() && !(this.c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.c = treeMap;
            this.f = treeMap.descendingMap();
        }
        return (SortedMap) this.c;
    }

    static <FieldDescriptorType extends t.b<FieldDescriptorType>> f1<FieldDescriptorType, Object> q(int i) {
        return new a(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V s(int i) {
        g();
        V value = this.f4930b.remove(i).getValue();
        if (!this.c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = n().entrySet().iterator();
            this.f4930b.add(new e(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f4930b.isEmpty()) {
            this.f4930b.clear();
        }
        if (this.c.isEmpty()) {
            return;
        }
        this.c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f4931e == null) {
            this.f4931e = new g(this, null);
        }
        return this.f4931e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return super.equals(obj);
        }
        f1 f1Var = (f1) obj;
        int size = size();
        if (size != f1Var.size()) {
            return false;
        }
        int iK = k();
        if (iK != f1Var.k()) {
            return entrySet().equals(f1Var.entrySet());
        }
        for (int i = 0; i < iK; i++) {
            if (!j(i).equals(f1Var.j(i))) {
                return false;
            }
        }
        if (iK != size) {
            return this.c.equals(f1Var.c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        return iF >= 0 ? this.f4930b.get(iF).getValue() : this.c.get(comparable);
    }

    Set<Map.Entry<K, V>> h() {
        if (this.g == null) {
            this.g = new c(this, null);
        }
        return this.g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iK = k();
        int iHashCode = 0;
        for (int i = 0; i < iK; i++) {
            iHashCode += this.f4930b.get(i).hashCode();
        }
        return l() > 0 ? iHashCode + this.c.hashCode() : iHashCode;
    }

    public Map.Entry<K, V> j(int i) {
        return this.f4930b.get(i);
    }

    public int k() {
        return this.f4930b.size();
    }

    public int l() {
        return this.c.size();
    }

    public Iterable<Map.Entry<K, V>> m() {
        return this.c.isEmpty() ? d.b() : this.c.entrySet();
    }

    public boolean o() {
        return this.d;
    }

    public void p() {
        if (this.d) {
            return;
        }
        this.c = this.c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.c);
        this.f = this.f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f);
        this.d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public V put(K k, V v) {
        g();
        int iF = f(k);
        if (iF >= 0) {
            return this.f4930b.get(iF).setValue(v);
        }
        i();
        int i = -(iF + 1);
        if (i >= this.a) {
            return n().put(k, v);
        }
        int size = this.f4930b.size();
        int i2 = this.a;
        if (size == i2) {
            f1<K, V>.e eVarRemove = this.f4930b.remove(i2 - 1);
            n().put(eVarRemove.getKey(), eVarRemove.getValue());
        }
        this.f4930b.add(i, new e(k, v));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        if (iF >= 0) {
            return s(iF);
        }
        if (this.c.isEmpty()) {
            return null;
        }
        return this.c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f4930b.size() + this.c.size();
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class b implements Iterator<Map.Entry<K, V>> {
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f4932b;

        private b() {
            this.a = f1.this.f4930b.size();
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.f4932b == null) {
                this.f4932b = f1.this.f.entrySet().iterator();
            }
            return this.f4932b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (a().hasNext()) {
                return a().next();
            }
            List list = f1.this.f4930b;
            int i = this.a - 1;
            this.a = i;
            return (Map.Entry) list.get(i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i = this.a;
            return (i > 0 && i <= f1.this.f4930b.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(f1 f1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SmallSortedMap.java */
    private class f implements Iterator<Map.Entry<K, V>> {
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4936b;
        private Iterator<Map.Entry<K, V>> c;

        private f() {
            this.a = -1;
        }

        private Iterator<Map.Entry<K, V>> a() {
            if (this.c == null) {
                this.c = f1.this.c.entrySet().iterator();
            }
            return this.c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f4936b = true;
            int i = this.a + 1;
            this.a = i;
            return i < f1.this.f4930b.size() ? (Map.Entry) f1.this.f4930b.get(this.a) : a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a + 1 >= f1.this.f4930b.size()) {
                return !f1.this.c.isEmpty() && a().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f4936b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f4936b = false;
            f1.this.g();
            if (this.a >= f1.this.f4930b.size()) {
                a().remove();
                return;
            }
            f1 f1Var = f1.this;
            int i = this.a;
            this.a = i - 1;
            f1Var.s(i);
        }

        /* synthetic */ f(f1 f1Var, a aVar) {
            this();
        }
    }

    private f1(int i) {
        this.a = i;
        this.f4930b = Collections.emptyList();
        this.c = Collections.emptyMap();
        this.f = Collections.emptyMap();
    }
}
