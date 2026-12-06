package com.facebook.common.references;

import android.graphics.Bitmap;
import java.io.Closeable;
import java.io.IOException;
import p1.b.d.c.k;

/* JADX INFO: compiled from: CloseableReference.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> implements Cloneable, Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Class<a> f2683e = a.class;
    private static int f = 0;
    private static final h<Closeable> g = new C0161a();
    private static final c h = new b();
    protected boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final SharedReference<T> f2684b;
    protected final c c;
    protected final Throwable d;

    /* JADX INFO: renamed from: com.facebook.common.references.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CloseableReference.java */
    static class C0161a implements h<Closeable> {
        C0161a() {
        }

        @Override // com.facebook.common.references.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Closeable closeable) {
            try {
                p1.b.d.c.b.a(closeable, true);
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: CloseableReference.java */
    static class b implements c {
        b() {
        }

        @Override // com.facebook.common.references.a.c
        public void a(SharedReference<Object> sharedReference, Throwable th) {
            Object objF = sharedReference.f();
            Class cls = a.f2683e;
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(System.identityHashCode(this));
            objArr[1] = Integer.valueOf(System.identityHashCode(sharedReference));
            objArr[2] = objF == null ? null : objF.getClass().getName();
            p1.b.d.d.a.D(cls, "Finalized without closing: %x %x (type = %s)", objArr);
        }

        @Override // com.facebook.common.references.a.c
        public boolean b() {
            return false;
        }
    }

    /* JADX INFO: compiled from: CloseableReference.java */
    public interface c {
        void a(SharedReference<Object> sharedReference, Throwable th);

        boolean b();
    }

    protected a(SharedReference<T> sharedReference, c cVar, Throwable th) {
        k.g(sharedReference);
        this.f2684b = sharedReference;
        sharedReference.b();
        this.c = cVar;
        this.d = th;
    }

    public static <T> a<T> D(T t2, h<T> hVar, c cVar) {
        if (t2 == null) {
            return null;
        }
        return E(t2, hVar, cVar, cVar.b() ? new Throwable() : null);
    }

    public static <T> a<T> E(T t2, h<T> hVar, c cVar, Throwable th) {
        if (t2 == null) {
            return null;
        }
        if ((t2 instanceof Bitmap) || (t2 instanceof d)) {
            int i = f;
            if (i == 1) {
                return new com.facebook.common.references.c(t2, hVar, cVar, th);
            }
            if (i == 2) {
                return new g(t2, hVar, cVar, th);
            }
            if (i == 3) {
                return new e(t2, hVar, cVar, th);
            }
        }
        return new com.facebook.common.references.b(t2, hVar, cVar, th);
    }

    public static void J(int i) {
        f = i;
    }

    public static boolean N() {
        return f == 3;
    }

    public static <T> a<T> f(a<T> aVar) {
        if (aVar != null) {
            return aVar.c();
        }
        return null;
    }

    public static void g(a<?> aVar) {
        if (aVar != null) {
            aVar.close();
        }
    }

    public static boolean s(a<?> aVar) {
        return aVar != null && aVar.p();
    }

    /* JADX WARN: Incorrect types in method signature: <T::Ljava/io/Closeable;>(TT;)Lcom/facebook/common/references/a<TT;>; */
    public static a x(Closeable closeable) {
        return z(closeable, g);
    }

    /* JADX WARN: Incorrect types in method signature: <T::Ljava/io/Closeable;>(TT;Lcom/facebook/common/references/a$c;)Lcom/facebook/common/references/a<TT;>; */
    public static a y(Closeable closeable, c cVar) {
        if (closeable == null) {
            return null;
        }
        return E(closeable, g, cVar, cVar.b() ? new Throwable() : null);
    }

    public static <T> a<T> z(T t2, h<T> hVar) {
        return D(t2, hVar, h);
    }

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract a<T> clone();

    public synchronized a<T> c() {
        if (!p()) {
            return null;
        }
        return clone();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            if (this.a) {
                return;
            }
            this.a = true;
            this.f2684b.d();
        }
    }

    protected void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.a) {
                    super.finalize();
                    return;
                }
                this.c.a(this.f2684b, this.d);
                close();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    public synchronized T l() {
        T tF;
        k.i(!this.a);
        tF = this.f2684b.f();
        k.g(tF);
        return tF;
    }

    public int m() {
        if (p()) {
            return System.identityHashCode(this.f2684b.f());
        }
        return 0;
    }

    public synchronized boolean p() {
        return !this.a;
    }

    protected a(T t2, h<T> hVar, c cVar, Throwable th) {
        this.f2684b = new SharedReference<>(t2, hVar);
        this.c = cVar;
        this.d = th;
    }
}
