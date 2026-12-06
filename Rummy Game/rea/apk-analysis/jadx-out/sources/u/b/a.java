package u.b;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ArrayMap.java */
/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends g<K, V> implements Map<K, V> {
    f<K, V> h;

    /* JADX INFO: renamed from: u.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayMap.java */
    class C0431a extends f<K, V> {
        C0431a() {
        }

        @Override // u.b.f
        protected void a() {
            a.this.clear();
        }

        @Override // u.b.f
        protected Object b(int i, int i2) {
            return a.this.f7025b[(i << 1) + i2];
        }

        @Override // u.b.f
        protected Map<K, V> c() {
            return a.this;
        }

        @Override // u.b.f
        protected int d() {
            return a.this.c;
        }

        @Override // u.b.f
        protected int e(Object obj) {
            return a.this.f(obj);
        }

        @Override // u.b.f
        protected int f(Object obj) {
            return a.this.h(obj);
        }

        @Override // u.b.f
        protected void g(K k, V v) {
            a.this.put(k, v);
        }

        @Override // u.b.f
        protected void h(int i) {
            a.this.k(i);
        }

        @Override // u.b.f
        protected V i(int i, V v) {
            return a.this.l(i, v);
        }
    }

    public a() {
    }

    private f<K, V> n() {
        if (this.h == null) {
            this.h = new C0431a();
        }
        return this.h;
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return n().l();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return n().m();
    }

    public boolean o(Collection<?> collection) {
        return f.p(this, collection);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        c(this.c + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return n().n();
    }

    public a(int i) {
        super(i);
    }

    public a(g gVar) {
        super(gVar);
    }
}
