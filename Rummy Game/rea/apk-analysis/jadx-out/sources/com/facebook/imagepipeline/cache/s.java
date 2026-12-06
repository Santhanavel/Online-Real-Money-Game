package com.facebook.imagepipeline.cache;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
/* JADX INFO: compiled from: MemoryCache.java */
/* JADX INFO: loaded from: classes.dex */
public interface s<K, V> extends com.facebook.common.memory.b {

    /* JADX INFO: compiled from: MemoryCache.java */
    public interface a {
    }

    void b(K k);

    com.facebook.common.references.a<V> c(K k, com.facebook.common.references.a<V> aVar);

    int d(p1.b.d.c.l<K> lVar);

    boolean e(p1.b.d.c.l<K> lVar);

    com.facebook.common.references.a<V> get(K k);
}
