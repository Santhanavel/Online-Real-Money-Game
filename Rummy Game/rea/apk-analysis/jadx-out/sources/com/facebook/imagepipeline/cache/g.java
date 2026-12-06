package com.facebook.imagepipeline.cache;

/* JADX INFO: compiled from: CountingLruBitmapMemoryCacheFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements com.facebook.imagepipeline.cache.a {

    /* JADX INFO: compiled from: CountingLruBitmapMemoryCacheFactory.java */
    class a implements y<com.facebook.imagepipeline.image.b> {
        a(g gVar) {
        }

        @Override // com.facebook.imagepipeline.cache.y
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(com.facebook.imagepipeline.image.b bVar) {
            return bVar.f();
        }
    }

    @Override // com.facebook.imagepipeline.cache.a
    public i<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> a(p1.b.d.c.n<t> nVar, com.facebook.common.memory.c cVar, s.a aVar, i.b<com.facebook.cache.common.b> bVar) {
        r rVar = new r(new a(this), aVar, nVar, bVar);
        cVar.a(rVar);
        return rVar;
    }
}
