package com.facebook.common.references;

/* JADX INFO: compiled from: NoOpCloseableReference.java */
/* JADX INFO: loaded from: classes.dex */
public class e<T> extends a<T> {
    e(T t2, h<T> hVar, a.c cVar, Throwable th) {
        super(t2, hVar, cVar, th);
    }

    @Override // com.facebook.common.references.a
    /* JADX INFO: renamed from: b */
    public a<T> clone() {
        return this;
    }

    @Override // com.facebook.common.references.a
    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        clone();
        return this;
    }

    @Override // com.facebook.common.references.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
