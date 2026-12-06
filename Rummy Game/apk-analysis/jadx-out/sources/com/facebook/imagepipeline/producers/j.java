package com.facebook.imagepipeline.producers;

import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: compiled from: BitmapProbeProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
    private final com.facebook.imagepipeline.cache.s<com.facebook.cache.common.b, PooledByteBuffer> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.imagepipeline.cache.e f2912b;
    private final com.facebook.imagepipeline.cache.e c;
    private final com.facebook.imagepipeline.cache.f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> f2913e;
    private final com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> f;
    private final com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> g;

    /* JADX INFO: compiled from: BitmapProbeProducer.java */
    private static class a extends p<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>, com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
        private final o0 c;
        private final com.facebook.imagepipeline.cache.s<com.facebook.cache.common.b, PooledByteBuffer> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.facebook.imagepipeline.cache.e f2914e;
        private final com.facebook.imagepipeline.cache.e f;
        private final com.facebook.imagepipeline.cache.f g;
        private final com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> h;
        private final com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> i;

        public a(l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, o0 o0Var, com.facebook.imagepipeline.cache.s<com.facebook.cache.common.b, PooledByteBuffer> sVar, com.facebook.imagepipeline.cache.e eVar, com.facebook.imagepipeline.cache.e eVar2, com.facebook.imagepipeline.cache.f fVar, com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> dVar, com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> dVar2) {
            super(lVar);
            this.c = o0Var;
            this.d = sVar;
            this.f2914e = eVar;
            this.f = eVar2;
            this.g = fVar;
            this.h = dVar;
            this.i = dVar2;
        }

        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar, int i) {
            boolean zD;
            try {
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.a("BitmapProbeProducer#onNewResultImpl");
                }
                if (!b.e(i) && aVar != null && !b.l(i, 8)) {
                    ImageRequest imageRequestE = this.c.e();
                    com.facebook.cache.common.b bVarD = this.g.d(imageRequestE, this.c.b());
                    String str = (String) this.c.l("origin");
                    if (str != null && str.equals("memory_bitmap")) {
                        if (this.c.g().C().r() && !this.h.b(bVarD)) {
                            this.d.b(bVarD);
                            this.h.a(bVarD);
                        }
                        if (this.c.g().C().p() && !this.i.b(bVarD)) {
                            (imageRequestE.c() == ImageRequest.CacheChoice.SMALL ? this.f : this.f2914e).h(bVarD);
                            this.i.a(bVarD);
                        }
                    }
                    o().c(aVar, i);
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
                o().c(aVar, i);
            } finally {
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                }
            }
        }
    }

    public j(com.facebook.imagepipeline.cache.s<com.facebook.cache.common.b, PooledByteBuffer> sVar, com.facebook.imagepipeline.cache.e eVar, com.facebook.imagepipeline.cache.e eVar2, com.facebook.imagepipeline.cache.f fVar, com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> dVar, com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> dVar2, n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        this.a = sVar;
        this.f2912b = eVar;
        this.c = eVar2;
        this.d = fVar;
        this.f = dVar;
        this.g = dVar2;
        this.f2913e = n0Var;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, o0 o0Var) {
        try {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("BitmapProbeProducer#produceResults");
            }
            q0 q0VarO = o0Var.o();
            q0VarO.e(o0Var, c());
            a aVar = new a(lVar, o0Var, this.a, this.f2912b, this.c, this.d, this.f, this.g);
            q0VarO.j(o0Var, "BitmapProbeProducer", null);
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("mInputProducer.produceResult");
            }
            this.f2913e.b(aVar, o0Var);
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        } finally {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
    }

    protected String c() {
        return "BitmapProbeProducer";
    }
}
