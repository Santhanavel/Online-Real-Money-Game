package com.facebook.imagepipeline.d;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: BaseBitmapDataSubscriber.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends com.facebook.datasource.a<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> {
    @Override // com.facebook.datasource.a
    public void f(com.facebook.datasource.b<com.facebook.common.references.a<com.facebook.imagepipeline.image.b>> bVar) {
        if (bVar.isFinished()) {
            com.facebook.common.references.a<com.facebook.imagepipeline.image.b> aVarE = bVar.e();
            Bitmap bitmapP = null;
            if (aVarE != null && (aVarE.l() instanceof com.facebook.imagepipeline.image.a)) {
                bitmapP = ((com.facebook.imagepipeline.image.a) aVarE.l()).p();
            }
            try {
                g(bitmapP);
            } finally {
                com.facebook.common.references.a.g(aVarE);
            }
        }
    }

    protected abstract void g(Bitmap bitmap);
}
