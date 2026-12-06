package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: compiled from: PostprocessedBitmapMemoryCacheProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class l0 implements n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
    private final com.facebook.imagepipeline.cache.s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.imagepipeline.cache.f f2921b;
    private final n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> c;

    /* JADX INFO: compiled from: PostprocessedBitmapMemoryCacheProducer.java */
    public static class a extends p<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>, com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
        private final com.facebook.cache.common.b c;
        private final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.facebook.imagepipeline.cache.s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> f2922e;
        private final boolean f;

        public a(l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, com.facebook.cache.common.b bVar, boolean z, com.facebook.imagepipeline.cache.s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> sVar, boolean z2) {
            super(lVar);
            this.c = bVar;
            this.d = z;
            this.f2922e = sVar;
            this.f = z2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar, int i) {
            if (aVar == null) {
                if (b.d(i)) {
                    o().c(null, i);
                }
            } else if (!b.e(i) || this.d) {
                com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVarC = this.f ? this.f2922e.c(this.c, aVar) : null;
                try {
                    o().b(1.0f);
                    l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVarO = o();
                    if (aVarC != null) {
                        aVar = aVarC;
                    }
                    lVarO.c(aVar, i);
                } finally {
                    com.facebook.common.references.a.g(aVarC);
                }
            }
        }
    }

    public l0(com.facebook.imagepipeline.cache.s<com.facebook.cache.common.b, com.facebook.imagepipeline.image.b> sVar, com.facebook.imagepipeline.cache.f fVar, n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var) {
        this.a = sVar;
        this.f2921b = fVar;
        this.c = n0Var;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, o0 o0Var) {
        q0 q0VarO = o0Var.o();
        ImageRequest imageRequestE = o0Var.e();
        Object objB = o0Var.b();
        com.facebook.imagepipeline.request.b bVarH = imageRequestE.h();
        if (bVarH == null || bVarH.getPostprocessorCacheKey() == null) {
            this.c.b(lVar, o0Var);
            return;
        }
        q0VarO.e(o0Var, c());
        com.facebook.cache.common.b bVarC = this.f2921b.c(imageRequestE, objB);
        com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar = this.a.get(bVarC);
        if (aVar == null) {
            a aVar2 = new a(lVar, bVarC, bVarH instanceof com.facebook.imagepipeline.request.c, this.a, o0Var.e().v());
            q0VarO.j(o0Var, c(), q0VarO.g(o0Var, c()) ? p1.b.d.c.g.of("cached_value_found", "false") : null);
            this.c.b(aVar2, o0Var);
        } else {
            q0VarO.j(o0Var, c(), q0VarO.g(o0Var, c()) ? p1.b.d.c.g.of("cached_value_found", "true") : null);
            q0VarO.c(o0Var, "PostprocessedBitmapMemoryCacheProducer", true);
            o0Var.i("memory_bitmap", "postprocessed");
            lVar.b(1.0f);
            lVar.c(aVar, 1);
            aVar.close();
        }
    }

    protected String c() {
        return "PostprocessedBitmapMemoryCacheProducer";
    }
}
