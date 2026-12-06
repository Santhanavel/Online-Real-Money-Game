package com.facebook.common.references;

import p1.b.d.c.k;

/* JADX INFO: compiled from: DefaultCloseableReference.java */
/* JADX INFO: loaded from: classes.dex */
public class b<T> extends a<T> {
    private b(SharedReference<T> sharedReference, a.c cVar, Throwable th) {
        super(sharedReference, cVar, th);
    }

    @Override // com.facebook.common.references.a
    /* JADX INFO: renamed from: b */
    public a<T> clone() {
        k.i(p());
        return new b(this.f2684b, this.c, this.d != null ? new Throwable(this.d) : null);
    }

    @Override // com.facebook.common.references.a
    protected void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.a) {
                    super.finalize();
                    return;
                }
                T tF = this.f2684b.f();
                Object[] objArr = new Object[3];
                objArr[0] = Integer.valueOf(System.identityHashCode(this));
                objArr[1] = Integer.valueOf(System.identityHashCode(this.f2684b));
                objArr[2] = tF == null ? null : tF.getClass().getName();
                p1.b.d.d.a.H("DefaultCloseableReference", "Finalized without closing: %x %x (type = %s)", objArr);
                this.c.a(this.f2684b, this.d);
                close();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    b(T t2, h<T> hVar, a.c cVar, Throwable th) {
        super(t2, hVar, cVar, th);
    }
}
