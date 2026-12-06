package com.facebook.common.references;

import p1.b.d.c.k;

/* JADX INFO: compiled from: RefCountCloseableReference.java */
/* JADX INFO: loaded from: classes.dex */
public class g<T> extends a<T> {
    private g(SharedReference<T> sharedReference, a.c cVar, Throwable th) {
        super(sharedReference, cVar, th);
    }

    @Override // com.facebook.common.references.a
    /* JADX INFO: renamed from: b */
    public a<T> clone() {
        k.i(p());
        return new g(this.f2684b, this.c, this.d);
    }

    g(T t2, h<T> hVar, a.c cVar, Throwable th) {
        super(t2, hVar, cVar, th);
    }
}
