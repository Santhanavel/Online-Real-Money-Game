package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: compiled from: EncodedProbeProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class u implements n0<com.facebook.imagepipeline.image.d> {
    private final com.facebook.imagepipeline.cache.e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.imagepipeline.cache.e f2943b;
    private final com.facebook.imagepipeline.cache.f c;
    private final n0<com.facebook.imagepipeline.image.d> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> f2944e;
    private final com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> f;

    /* JADX INFO: compiled from: EncodedProbeProducer.java */
    private static class a extends p<com.facebook.imagepipeline.image.d, com.facebook.imagepipeline.image.d> {
        private final o0 c;
        private final com.facebook.imagepipeline.cache.e d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.facebook.imagepipeline.cache.e f2945e;
        private final com.facebook.imagepipeline.cache.f f;
        private final com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> g;
        private final com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> h;

        public a(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var, com.facebook.imagepipeline.cache.e eVar, com.facebook.imagepipeline.cache.e eVar2, com.facebook.imagepipeline.cache.f fVar, com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> dVar, com.facebook.imagepipeline.cache.d<com.facebook.cache.common.b> dVar2) {
            super(lVar);
            this.c = o0Var;
            this.d = eVar;
            this.f2945e = eVar2;
            this.f = fVar;
            this.g = dVar;
            this.h = dVar2;
        }

        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.d dVar, int i) {
            boolean zD;
            try {
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.a("EncodedProbeProducer#onNewResultImpl");
                }
                if (!b.e(i) && dVar != null && !b.l(i, 10) && dVar.x() != p1.b.h.c.f6941b) {
                    ImageRequest imageRequestE = this.c.e();
                    com.facebook.cache.common.b bVarD = this.f.d(imageRequestE, this.c.b());
                    this.g.a(bVarD);
                    if ("memory_encoded".equals(this.c.l("origin"))) {
                        if (!this.h.b(bVarD)) {
                            (imageRequestE.c() == ImageRequest.CacheChoice.SMALL ? this.f2945e : this.d).h(bVarD);
                            this.h.a(bVarD);
                        }
                    } else if ("disk".equals(this.c.l("origin"))) {
                        this.h.a(bVarD);
                    }
                    o().c(dVar, i);
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
                o().c(dVar, i);
            } finally {
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                }
            }
        }
    }

    public u(com.facebook.imagepipeline.cache.e eVar, com.facebook.imagepipeline.cache.e eVar2, com.facebook.imagepipeline.cache.f fVar, com.facebook.imagepipeline.cache.d dVar, com.facebook.imagepipeline.cache.d dVar2, n0<com.facebook.imagepipeline.image.d> n0Var) {
        this.a = eVar;
        this.f2943b = eVar2;
        this.c = fVar;
        this.f2944e = dVar;
        this.f = dVar2;
        this.d = n0Var;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        try {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("EncodedProbeProducer#produceResults");
            }
            q0 q0VarO = o0Var.o();
            q0VarO.e(o0Var, c());
            a aVar = new a(lVar, o0Var, this.a, this.f2943b, this.c, this.f2944e, this.f);
            q0VarO.j(o0Var, "EncodedProbeProducer", null);
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("mInputProducer.produceResult");
            }
            this.d.b(aVar, o0Var);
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
        return "EncodedProbeProducer";
    }
}
