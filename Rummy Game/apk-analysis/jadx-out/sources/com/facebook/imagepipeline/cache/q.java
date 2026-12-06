package com.facebook.imagepipeline.cache;

/* JADX INFO: compiled from: InstrumentedMemoryCacheBitmapMemoryCacheFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: compiled from: InstrumentedMemoryCacheBitmapMemoryCacheFactory.java */
    static class a implements u<com.facebook.cache.common.b> {
        final /* synthetic */ o a;

        a(o oVar) {
            this.a = oVar;
        }

        @Override // com.facebook.imagepipeline.cache.u
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(com.facebook.cache.common.b bVar) {
            this.a.d(bVar);
        }

        @Override // com.facebook.imagepipeline.cache.u
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(com.facebook.cache.common.b bVar) {
            this.a.c(bVar);
        }

        @Override // com.facebook.imagepipeline.cache.u
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void c(com.facebook.cache.common.b bVar) {
            this.a.j(bVar);
        }
    }

    public static p<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> a(s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> sVar, o oVar) {
        oVar.g(sVar);
        return new p<>(sVar, new a(oVar));
    }
}
