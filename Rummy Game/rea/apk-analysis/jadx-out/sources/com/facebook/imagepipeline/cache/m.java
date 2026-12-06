package com.facebook.imagepipeline.cache;

import com.facebook.common.memory.PooledByteBuffer;

/* JADX INFO: compiled from: EncodedCountingMemoryCacheFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: compiled from: EncodedCountingMemoryCacheFactory.java */
    static class a implements y<PooledByteBuffer> {
        a() {
        }

        @Override // com.facebook.imagepipeline.cache.y
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(PooledByteBuffer pooledByteBuffer) {
            return pooledByteBuffer.size();
        }
    }

    public static i<com.facebook.cache.common.b, PooledByteBuffer> a(p1.b.d.c.n<t> nVar, com.facebook.common.memory.c cVar) {
        r rVar = new r(new a(), new v(), nVar, null);
        cVar.a(rVar);
        return rVar;
    }
}
