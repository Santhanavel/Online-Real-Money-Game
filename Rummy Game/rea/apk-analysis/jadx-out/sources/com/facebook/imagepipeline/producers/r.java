package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: compiled from: DiskCacheWriteProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class r implements n0<com.facebook.imagepipeline.image.d> {
    private final com.facebook.imagepipeline.cache.e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.imagepipeline.cache.e f2935b;
    private final com.facebook.imagepipeline.cache.f c;
    private final n0<com.facebook.imagepipeline.image.d> d;

    /* JADX INFO: compiled from: DiskCacheWriteProducer.java */
    private static class b extends p<com.facebook.imagepipeline.image.d, com.facebook.imagepipeline.image.d> {
        private final o0 c;
        private final com.facebook.imagepipeline.cache.e d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.facebook.imagepipeline.cache.e f2936e;
        private final com.facebook.imagepipeline.cache.f f;

        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.d dVar, int i) {
            this.c.o().e(this.c, "DiskCacheWriteProducer");
            if (com.facebook.imagepipeline.producers.b.e(i) || dVar == null || com.facebook.imagepipeline.producers.b.l(i, 10) || dVar.x() == p1.b.h.c.f6941b) {
                this.c.o().j(this.c, "DiskCacheWriteProducer", null);
                o().c(dVar, i);
                return;
            }
            ImageRequest imageRequestE = this.c.e();
            com.facebook.cache.common.b bVarD = this.f.d(imageRequestE, this.c.b());
            if (imageRequestE.c() == ImageRequest.CacheChoice.SMALL) {
                this.f2936e.p(bVarD, dVar);
            } else {
                this.d.p(bVarD, dVar);
            }
            this.c.o().j(this.c, "DiskCacheWriteProducer", null);
            o().c(dVar, i);
        }

        private b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var, com.facebook.imagepipeline.cache.e eVar, com.facebook.imagepipeline.cache.e eVar2, com.facebook.imagepipeline.cache.f fVar) {
            super(lVar);
            this.c = o0Var;
            this.d = eVar;
            this.f2936e = eVar2;
            this.f = fVar;
        }
    }

    public r(com.facebook.imagepipeline.cache.e eVar, com.facebook.imagepipeline.cache.e eVar2, com.facebook.imagepipeline.cache.f fVar, n0<com.facebook.imagepipeline.image.d> n0Var) {
        this.a = eVar;
        this.f2935b = eVar2;
        this.c = fVar;
        this.d = n0Var;
    }

    private void c(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        if (o0Var.q().getValue() >= ImageRequest.RequestLevel.DISK_CACHE.getValue()) {
            o0Var.i("disk", "nil-result_write");
            lVar.c(null, 1);
        } else {
            if (o0Var.e().u()) {
                lVar = new b(lVar, o0Var, this.a, this.f2935b, this.c);
            }
            this.d.b(lVar, o0Var);
        }
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        c(lVar, o0Var);
    }
}
