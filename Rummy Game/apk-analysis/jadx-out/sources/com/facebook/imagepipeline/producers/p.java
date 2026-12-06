package com.facebook.imagepipeline.producers;

/* JADX INFO: compiled from: DelegatingConsumer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class p<I, O> extends b<I> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l<O> f2932b;

    public p(l<O> lVar) {
        this.f2932b = lVar;
    }

    @Override // com.facebook.imagepipeline.producers.b
    protected void f() {
        this.f2932b.a();
    }

    @Override // com.facebook.imagepipeline.producers.b
    protected void g(Throwable th) {
        this.f2932b.onFailure(th);
    }

    @Override // com.facebook.imagepipeline.producers.b
    protected void i(float f) {
        this.f2932b.b(f);
    }

    public l<O> o() {
        return this.f2932b;
    }
}
