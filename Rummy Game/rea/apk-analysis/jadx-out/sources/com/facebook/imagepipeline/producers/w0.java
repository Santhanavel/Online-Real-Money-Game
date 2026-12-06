package com.facebook.imagepipeline.producers;

/* JADX INFO: compiled from: SwallowResultProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class w0<T> implements n0<Void> {
    private final n0<T> a;

    /* JADX INFO: compiled from: SwallowResultProducer.java */
    class a extends p<T, Void> {
        a(w0 w0Var, l lVar) {
            super(lVar);
        }

        @Override // com.facebook.imagepipeline.producers.b
        protected void h(T t2, int i) {
            if (b.d(i)) {
                o().c(null, i);
            }
        }
    }

    public w0(n0<T> n0Var) {
        this.a = n0Var;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<Void> lVar, o0 o0Var) {
        this.a.b(new a(this, lVar), o0Var);
    }
}
