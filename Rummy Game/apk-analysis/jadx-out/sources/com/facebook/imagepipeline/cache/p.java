package com.facebook.imagepipeline.cache;

/* JADX INFO: compiled from: InstrumentedMemoryCache.java */
/* JADX INFO: loaded from: classes.dex */
public class p<K, V> implements s<K, V> {
    private final s<K, V> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f2825b;

    public p(s<K, V> sVar, u uVar) {
        this.a = sVar;
        this.f2825b = uVar;
    }

    @Override // com.facebook.imagepipeline.cache.s
    public void b(K k) {
        this.a.b(k);
    }

    @Override // com.facebook.imagepipeline.cache.s
    public com.facebook.common.references.a<V> c(K k, com.facebook.common.references.a<V> aVar) {
        this.f2825b.c(k);
        return this.a.c(k, aVar);
    }

    @Override // com.facebook.imagepipeline.cache.s
    public int d(p1.b.d.c.l<K> lVar) {
        return this.a.d(lVar);
    }

    @Override // com.facebook.imagepipeline.cache.s
    public boolean e(p1.b.d.c.l<K> lVar) {
        return this.a.e(lVar);
    }

    @Override // com.facebook.imagepipeline.cache.s
    public com.facebook.common.references.a<V> get(K k) {
        com.facebook.common.references.a<V> aVar = this.a.get(k);
        if (aVar == null) {
            this.f2825b.b(k);
        } else {
            this.f2825b.a(k);
        }
        return aVar;
    }
}
