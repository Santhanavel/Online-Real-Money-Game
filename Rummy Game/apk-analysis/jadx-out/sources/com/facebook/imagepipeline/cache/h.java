package com.facebook.imagepipeline.cache;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: CountingLruMap.java */
/* JADX INFO: loaded from: classes.dex */
public class h<K, V> {
    private final y<V> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashMap<K, V> f2821b = new LinkedHashMap<>();
    private int c = 0;

    public h(y<V> yVar) {
        this.a = yVar;
    }

    private int f(V v) {
        if (v == null) {
            return 0;
        }
        return this.a.a(v);
    }

    public synchronized V a(K k) {
        return this.f2821b.get(k);
    }

    public synchronized int b() {
        return this.f2821b.size();
    }

    public synchronized K c() {
        return this.f2821b.isEmpty() ? null : this.f2821b.keySet().iterator().next();
    }

    public synchronized ArrayList<Map.Entry<K, V>> d(p1.b.d.c.l<K> lVar) {
        ArrayList<Map.Entry<K, V>> arrayList;
        arrayList = new ArrayList<>(this.f2821b.entrySet().size());
        for (Map.Entry<K, V> entry : this.f2821b.entrySet()) {
            if (lVar == null || lVar.apply(entry.getKey())) {
                arrayList.add(entry);
            }
        }
        return arrayList;
    }

    public synchronized int e() {
        return this.c;
    }

    public synchronized V g(K k, V v) {
        V vRemove;
        vRemove = this.f2821b.remove(k);
        this.c -= f(vRemove);
        this.f2821b.put(k, v);
        this.c += f(v);
        return vRemove;
    }

    public synchronized V h(K k) {
        V vRemove;
        vRemove = this.f2821b.remove(k);
        this.c -= f(vRemove);
        return vRemove;
    }

    public synchronized ArrayList<V> i(p1.b.d.c.l<K> lVar) {
        ArrayList<V> arrayList;
        arrayList = new ArrayList<>();
        Iterator<Map.Entry<K, V>> it = this.f2821b.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (lVar == null || lVar.apply(next.getKey())) {
                arrayList.add(next.getValue());
                this.c -= f(next.getValue());
                it.remove();
            }
        }
        return arrayList;
    }
}
