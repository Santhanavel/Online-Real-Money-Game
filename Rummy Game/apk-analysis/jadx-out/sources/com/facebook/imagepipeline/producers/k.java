package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: compiled from: BranchOnSeparateImagesProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements n0<com.facebook.imagepipeline.image.d> {
    private final n0<com.facebook.imagepipeline.image.d> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n0<com.facebook.imagepipeline.image.d> f2915b;

    /* JADX INFO: compiled from: BranchOnSeparateImagesProducer.java */
    private class b extends p<com.facebook.imagepipeline.image.d, com.facebook.imagepipeline.image.d> {
        private o0 c;

        @Override // com.facebook.imagepipeline.producers.p, com.facebook.imagepipeline.producers.b
        protected void g(Throwable th) {
            k.this.f2915b.b(o(), this.c);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.d dVar, int i) {
            ImageRequest imageRequestE = this.c.e();
            boolean zD = com.facebook.imagepipeline.producers.b.d(i);
            boolean zC = d1.c(dVar, imageRequestE.n());
            if (dVar != null && (zC || imageRequestE.f())) {
                if (zD && zC) {
                    o().c(dVar, i);
                } else {
                    o().c(dVar, com.facebook.imagepipeline.producers.b.n(i, 1));
                }
            }
            if (!zD || zC) {
                return;
            }
            com.facebook.imagepipeline.image.d.c(dVar);
            k.this.f2915b.b(o(), this.c);
        }

        private b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
            super(lVar);
            this.c = o0Var;
        }
    }

    public k(n0<com.facebook.imagepipeline.image.d> n0Var, n0<com.facebook.imagepipeline.image.d> n0Var2) {
        this.a = n0Var;
        this.f2915b = n0Var2;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        this.a.b(new b(lVar, o0Var), o0Var);
    }
}
