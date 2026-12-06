package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
class wa extends AbstractMap {
    private final int a;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile ua f3798e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f3797b = Collections.emptyList();
    private Map c = Collections.emptyMap();
    private Map f = Collections.emptyMap();

    private final int k(Comparable comparable) {
        int size = this.f3797b.size() - 1;
        int i = 0;
        if (size >= 0) {
            int iCompareTo = comparable.compareTo(((qa) this.f3797b.get(size)).a());
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        while (i <= size) {
            int i2 = (i + size) / 2;
            int iCompareTo2 = comparable.compareTo(((qa) this.f3797b.get(i2)).a());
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
    public final Object l(int i) {
        n();
        Object value = ((qa) this.f3797b.remove(i)).getValue();
        if (!this.c.isEmpty()) {
            Iterator it = m().entrySet().iterator();
            List list = this.f3797b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new qa(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return value;
    }

    private final SortedMap m() {
        n();
        if (this.c.isEmpty() && !(this.c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.c = treeMap;
            this.f = treeMap.descendingMap();
        }
        return (SortedMap) this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        if (this.d) {
            throw new UnsupportedOperationException();
        }
    }

    public void a() {
        if (this.d) {
            return;
        }
        this.c = this.c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.c);
        this.f = this.f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f);
        this.d = true;
    }

    public final int b() {
        return this.f3797b.size();
    }

    public final Iterable c() {
        return this.c.isEmpty() ? pa.a() : this.c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        n();
        if (!this.f3797b.isEmpty()) {
            this.f3797b.clear();
        }
        if (this.c.isEmpty()) {
            return;
        }
        this.c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return k(comparable) >= 0 || this.c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        n();
        int iK = k(comparable);
        if (iK >= 0) {
            return ((qa) this.f3797b.get(iK)).setValue(obj);
        }
        n();
        if (this.f3797b.isEmpty() && !(this.f3797b instanceof ArrayList)) {
            this.f3797b = new ArrayList(this.a);
        }
        int i = -(iK + 1);
        if (i >= this.a) {
            return m().put(comparable, obj);
        }
        int size = this.f3797b.size();
        int i2 = this.a;
        if (size == i2) {
            qa qaVar = (qa) this.f3797b.remove(i2 - 1);
            m().put(qaVar.a(), qaVar.getValue());
        }
        this.f3797b.add(i, new qa(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f3798e == null) {
            this.f3798e = new ua(this, null);
        }
        return this.f3798e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wa)) {
            return super.equals(obj);
        }
        wa waVar = (wa) obj;
        int size = size();
        if (size != waVar.size()) {
            return false;
        }
        int iB = b();
        if (iB != waVar.b()) {
            return entrySet().equals(waVar.entrySet());
        }
        for (int i = 0; i < iB; i++) {
            if (!g(i).equals(waVar.g(i))) {
                return false;
            }
        }
        if (iB != size) {
            return this.c.equals(waVar.c);
        }
        return true;
    }

    public final Map.Entry g(int i) {
        return (Map.Entry) this.f3797b.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iK = k(comparable);
        return iK >= 0 ? ((qa) this.f3797b.get(iK)).getValue() : this.c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iB = b();
        int iHashCode = 0;
        for (int i = 0; i < iB; i++) {
            iHashCode += ((qa) this.f3797b.get(i)).hashCode();
        }
        return this.c.size() > 0 ? iHashCode + this.c.hashCode() : iHashCode;
    }

    public final boolean j() {
        return this.d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        n();
        Comparable comparable = (Comparable) obj;
        int iK = k(comparable);
        if (iK >= 0) {
            return l(iK);
        }
        if (this.c.isEmpty()) {
            return null;
        }
        return this.c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f3797b.size() + this.c.size();
    }
}
