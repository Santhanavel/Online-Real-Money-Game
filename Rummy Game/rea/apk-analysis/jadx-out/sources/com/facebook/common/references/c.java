package com.facebook.common.references;

/* JADX INFO: compiled from: FinalizerCloseableReference.java */
/* JADX INFO: loaded from: classes.dex */
public class c<T> extends a<T> {
    c(T t2, h<T> hVar, a.c cVar, Throwable th) {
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
                p1.b.d.d.a.H("FinalizerCloseableReference", "Finalized without closing: %x %x (type = %s)", objArr);
                this.f2684b.d();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }
}
