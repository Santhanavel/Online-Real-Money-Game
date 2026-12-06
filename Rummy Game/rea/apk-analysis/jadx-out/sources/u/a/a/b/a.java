package u.a.a.b;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FastSafeIterableMap.java */
/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends b<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap<K, b.c<K, V>> f7008e = new HashMap<>();

    public boolean contains(K k) {
        return this.f7008e.containsKey(k);
    }

    @Override // u.a.a.b.b
    protected b.c<K, V> d(K k) {
        return this.f7008e.get(k);
    }

    @Override // u.a.a.b.b
    public V j(K k, V v) {
        b.c<K, V> cVarD = d(k);
        if (cVarD != null) {
            return cVarD.f7010b;
        }
        this.f7008e.put(k, i(k, v));
        return null;
    }

    @Override // u.a.a.b.b
    public V k(K k) {
        V v = (V) super.k(k);
        this.f7008e.remove(k);
        return v;
    }

    public Map.Entry<K, V> n(K k) {
        if (contains(k)) {
            return this.f7008e.get(k).d;
        }
        return null;
    }
}
