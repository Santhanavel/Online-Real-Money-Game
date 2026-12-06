package com.facebook.imagepipeline.d;

import com.facebook.imagepipeline.producers.n0;
import com.facebook.imagepipeline.producers.o0;
import com.facebook.imagepipeline.producers.u0;

/* JADX INFO: compiled from: CloseableProducerToDataSourceAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class c<T> extends a<com.facebook.common.references.a<T>> {
    private c(n0<com.facebook.common.references.a<T>> n0Var, u0 u0Var, com.facebook.imagepipeline.h.d dVar) {
        super(n0Var, u0Var, dVar);
    }

    public static <T> com.facebook.datasource.b<com.facebook.common.references.a<T>> H(n0<com.facebook.common.references.a<T>> n0Var, u0 u0Var, com.facebook.imagepipeline.h.d dVar) {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("CloseableProducerToDataSourceAdapter#create");
        }
        c cVar = new c(n0Var, u0Var, dVar);
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.datasource.AbstractDataSource
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void g(com.facebook.common.references.a<T> aVar) {
        com.facebook.common.references.a.g(aVar);
    }

    @Override // com.facebook.datasource.AbstractDataSource, com.facebook.datasource.b
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public com.facebook.common.references.a<T> e() {
        return com.facebook.common.references.a.f((com.facebook.common.references.a) super.e());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.d.a
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void E(com.facebook.common.references.a<T> aVar, int i, o0 o0Var) {
        super.E(com.facebook.common.references.a.f(aVar), i, o0Var);
    }
}
