package com.facebook.imagepipeline.producers;

/* JADX INFO: compiled from: AddImageTransformMetaDataProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements n0<com.facebook.imagepipeline.image.d> {
    private final n0<com.facebook.imagepipeline.image.d> a;

    /* JADX INFO: compiled from: AddImageTransformMetaDataProducer.java */
    private static class b extends p<com.facebook.imagepipeline.image.d, com.facebook.imagepipeline.image.d> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.d dVar, int i) {
            if (dVar == null) {
                o().c(null, i);
                return;
            }
            if (!com.facebook.imagepipeline.image.d.N(dVar)) {
                dVar.Y();
            }
            o().c(dVar, i);
        }

        private b(l<com.facebook.imagepipeline.image.d> lVar) {
            super(lVar);
        }
    }

    public a(n0<com.facebook.imagepipeline.image.d> n0Var) {
        this.a = n0Var;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        this.a.b(new b(lVar), o0Var);
    }
}
