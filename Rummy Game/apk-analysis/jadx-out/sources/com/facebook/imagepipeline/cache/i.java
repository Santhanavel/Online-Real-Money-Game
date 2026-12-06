package com.facebook.imagepipeline.cache;

/* JADX INFO: compiled from: CountingMemoryCache.java */
/* JADX INFO: loaded from: classes.dex */
public interface i<K, V> extends s<K, V>, com.facebook.common.memory.b {

    /* JADX INFO: compiled from: CountingMemoryCache.java */
    public static class a<K, V> {
        public final K a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.facebook.common.references.a<V> f2822b;
        public int c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b<K> f2823e;

        private a(K k, com.facebook.common.references.a<V> aVar, b<K> bVar) {
            p1.b.d.c.k.g(k);
            this.a = k;
            com.facebook.common.references.a<V> aVarF = com.facebook.common.references.a.f(aVar);
            p1.b.d.c.k.g(aVarF);
            this.f2822b = aVarF;
            this.c = 0;
            this.d = false;
            this.f2823e = bVar;
        }

        public static <K, V> a<K, V> a(K k, com.facebook.common.references.a<V> aVar, b<K> bVar) {
            return new a<>(k, aVar, bVar);
        }
    }

    /* JADX INFO: compiled from: CountingMemoryCache.java */
    public interface b<K> {
        void a(K k, boolean z);
    }
}
