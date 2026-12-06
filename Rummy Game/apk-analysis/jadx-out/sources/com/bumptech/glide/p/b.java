package com.bumptech.glide.p;

/* JADX INFO: compiled from: CachedHashCodeArrayMap.java */
/* JADX INFO: loaded from: classes.dex */
public final class b<K, V> extends u.b.a<K, V> {
    private int i;

    @Override // u.b.g, java.util.Map
    public void clear() {
        this.i = 0;
        super.clear();
    }

    @Override // u.b.g, java.util.Map
    public int hashCode() {
        if (this.i == 0) {
            this.i = super.hashCode();
        }
        return this.i;
    }

    @Override // u.b.g
    public void j(u.b.g<? extends K, ? extends V> gVar) {
        this.i = 0;
        super.j(gVar);
    }

    @Override // u.b.g
    public V k(int i) {
        this.i = 0;
        return (V) super.k(i);
    }

    @Override // u.b.g
    public V l(int i, V v) {
        this.i = 0;
        return (V) super.l(i, v);
    }

    @Override // u.b.g, java.util.Map
    public V put(K k, V v) {
        this.i = 0;
        return (V) super.put(k, v);
    }
}
