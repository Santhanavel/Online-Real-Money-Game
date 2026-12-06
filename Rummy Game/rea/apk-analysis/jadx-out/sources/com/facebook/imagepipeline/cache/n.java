package com.facebook.imagepipeline.cache;

import com.facebook.common.memory.PooledByteBuffer;

/* JADX INFO: compiled from: EncodedMemoryCacheFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: compiled from: EncodedMemoryCacheFactory.java */
    static class a implements u<com.facebook.cache.common.b> {
        final /* synthetic */ o a;

        a(o oVar) {
            this.a = oVar;
        }

        @Override // com.facebook.imagepipeline.cache.u
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(com.facebook.cache.common.b bVar) {
            this.a.f(bVar);
        }

        @Override // com.facebook.imagepipeline.cache.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(com.facebook.cache.common.b bVar) {
            this.a.b(bVar);
        }

        @Override // com.facebook.imagepipeline.cache.u
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(com.facebook.cache.common.b bVar) {
            this.a.l(bVar);
        }
    }

    public static p<com.facebook.cache.common.b, PooledByteBuffer> a(s<com.facebook.cache.common.b, PooledByteBuffer> sVar, o oVar) {
        oVar.a(sVar);
        return new p<>(sVar, new a(oVar));
    }
}
