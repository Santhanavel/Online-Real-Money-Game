package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: BitmapPrepareProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
    private final n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2909b;
    private final int c;
    private final boolean d;

    /* JADX INFO: compiled from: BitmapPrepareProducer.java */
    private static class a extends p<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>, com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
        private final int c;
        private final int d;

        a(l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, int i, int i2) {
            super(lVar);
            this.c = i;
            this.d = i2;
        }

        private void p(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar) {
            com.facebook.imagepipeline.image.b bVarL;
            Bitmap bitmapP;
            int rowBytes;
            if (aVar == null || !aVar.p() || (bVarL = aVar.l()) == null || bVarL.isClosed() || !(bVarL instanceof com.facebook.imagepipeline.image.c) || (bitmapP = ((com.facebook.imagepipeline.image.c) bVarL).p()) == null || (rowBytes = bitmapP.getRowBytes() * bitmapP.getHeight()) < this.c || rowBytes > this.d) {
                return;
            }
            bitmapP.prepareToDraw();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVar, int i) {
            p(aVar);
            o().c(aVar, i);
        }
    }

    public i(n0<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> n0Var, int i, int i2, boolean z) {
        p1.b.d.c.k.b(Boolean.valueOf(i <= i2));
        p1.b.d.c.k.g(n0Var);
        this.a = n0Var;
        this.f2909b = i;
        this.c = i2;
        this.d = z;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> lVar, o0 o0Var) {
        if (!o0Var.k() || this.d) {
            this.a.b(new a(lVar, this.f2909b, this.c), o0Var);
        } else {
            this.a.b(lVar, o0Var);
        }
    }
}
