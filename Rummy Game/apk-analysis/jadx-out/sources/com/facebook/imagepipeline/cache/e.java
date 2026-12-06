package com.facebook.imagepipeline.cache;

import com.facebook.common.memory.PooledByteBuffer;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: BufferedDiskCache.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    private static final Class<?> h = e.class;
    private final p1.b.b.a.i a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.common.memory.g f2814b;
    private final com.facebook.common.memory.j c;
    private final Executor d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f2815e;
    private final x f = x.d();
    private final o g;

    /* JADX INFO: compiled from: BufferedDiskCache.java */
    class a implements Callable<com.facebook.imagepipeline.image.d> {
        final /* synthetic */ Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f2816b;
        final /* synthetic */ com.facebook.cache.common.b c;

        a(Object obj, AtomicBoolean atomicBoolean, com.facebook.cache.common.b bVar) {
            this.a = obj;
            this.f2816b = atomicBoolean;
            this.c = bVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.imagepipeline.image.d call() throws Exception {
            Object objE = com.facebook.imagepipeline.g.a.e(this.a, null);
            try {
                if (this.f2816b.get()) {
                    throw new CancellationException();
                }
                com.facebook.imagepipeline.image.d dVarC = e.this.f.c(this.c);
                if (dVarC != null) {
                    p1.b.d.d.a.v(e.h, "Found image for %s in staging area", this.c.c());
                    e.this.g.m(this.c);
                } else {
                    p1.b.d.d.a.v(e.h, "Did not find image for %s in staging area", this.c.c());
                    e.this.g.h(this.c);
                    try {
                        PooledByteBuffer pooledByteBufferQ = e.this.q(this.c);
                        if (pooledByteBufferQ == null) {
                            com.facebook.imagepipeline.g.a.f(objE);
                            return null;
                        }
                        com.facebook.common.references.a aVarX = com.facebook.common.references.a.x(pooledByteBufferQ);
                        try {
                            com.facebook.imagepipeline.image.d dVar = new com.facebook.imagepipeline.image.d((com.facebook.common.references.a<PooledByteBuffer>) aVarX);
                            com.facebook.common.references.a.g(aVarX);
                            dVarC = dVar;
                        } catch (Throwable th) {
                            com.facebook.common.references.a.g(aVarX);
                            throw th;
                        }
                    } catch (Exception unused) {
                        com.facebook.imagepipeline.g.a.f(objE);
                        return null;
                    }
                }
                if (!Thread.interrupted()) {
                    com.facebook.imagepipeline.g.a.f(objE);
                    return dVarC;
                }
                p1.b.d.d.a.u(e.h, "Host thread was interrupted, decreasing reference count");
                if (dVarC != null) {
                    dVarC.close();
                }
                throw new InterruptedException();
            } catch (Throwable th2) {
                try {
                    com.facebook.imagepipeline.g.a.c(this.a, th2);
                    throw th2;
                } catch (Throwable th3) {
                    com.facebook.imagepipeline.g.a.f(objE);
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: compiled from: BufferedDiskCache.java */
    class b implements Runnable {
        final /* synthetic */ Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.facebook.cache.common.b f2817b;
        final /* synthetic */ com.facebook.imagepipeline.image.d c;

        b(Object obj, com.facebook.cache.common.b bVar, com.facebook.imagepipeline.image.d dVar) {
            this.a = obj;
            this.f2817b = bVar;
            this.c = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objE = com.facebook.imagepipeline.g.a.e(this.a, null);
            try {
                e.this.s(this.f2817b, this.c);
                e.this.f.h(this.f2817b, this.c);
                com.facebook.imagepipeline.image.d.c(this.c);
                com.facebook.imagepipeline.g.a.f(objE);
            } catch (Throwable th) {
                try {
                    com.facebook.imagepipeline.g.a.c(this.a, th);
                    throw th;
                } catch (Throwable th2) {
                    e.this.f.h(this.f2817b, this.c);
                    com.facebook.imagepipeline.image.d.c(this.c);
                    com.facebook.imagepipeline.g.a.f(objE);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: BufferedDiskCache.java */
    class c implements Callable<Void> {
        final /* synthetic */ Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.facebook.cache.common.b f2818b;

        c(Object obj, com.facebook.cache.common.b bVar) {
            this.a = obj;
            this.f2818b = bVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            Object objE = com.facebook.imagepipeline.g.a.e(this.a, null);
            try {
                e.this.f.g(this.f2818b);
                e.this.a.e(this.f2818b);
                com.facebook.imagepipeline.g.a.f(objE);
                return null;
            } catch (Throwable th) {
                try {
                    com.facebook.imagepipeline.g.a.c(this.a, th);
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.g.a.f(objE);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: BufferedDiskCache.java */
    class d implements Callable<Void> {
        final /* synthetic */ Object a;

        d(Object obj) {
            this.a = obj;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            Object objE = com.facebook.imagepipeline.g.a.e(this.a, null);
            try {
                e.this.f.a();
                e.this.a.a();
                com.facebook.imagepipeline.g.a.f(objE);
                return null;
            } catch (Throwable th) {
                try {
                    com.facebook.imagepipeline.g.a.c(this.a, th);
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.g.a.f(objE);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.cache.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BufferedDiskCache.java */
    class C0172e implements com.facebook.cache.common.h {
        final /* synthetic */ com.facebook.imagepipeline.image.d a;

        C0172e(com.facebook.imagepipeline.image.d dVar) {
            this.a = dVar;
        }

        @Override // com.facebook.cache.common.h
        public void a(OutputStream outputStream) throws IOException {
            InputStream inputStreamY = this.a.y();
            p1.b.d.c.k.g(inputStreamY);
            e.this.c.a(inputStreamY, outputStream);
        }
    }

    public e(p1.b.b.a.i iVar, com.facebook.common.memory.g gVar, com.facebook.common.memory.j jVar, Executor executor, Executor executor2, o oVar) {
        this.a = iVar;
        this.f2814b = gVar;
        this.c = jVar;
        this.d = executor;
        this.f2815e = executor2;
        this.g = oVar;
    }

    private boolean i(com.facebook.cache.common.b bVar) {
        com.facebook.imagepipeline.image.d dVarC = this.f.c(bVar);
        if (dVarC != null) {
            dVarC.close();
            p1.b.d.d.a.v(h, "Found image for %s in staging area", bVar.c());
            this.g.m(bVar);
            return true;
        }
        p1.b.d.d.a.v(h, "Did not find image for %s in staging area", bVar.c());
        this.g.h(bVar);
        try {
            return this.a.f(bVar);
        } catch (Exception unused) {
            return false;
        }
    }

    private bolts.e<com.facebook.imagepipeline.image.d> m(com.facebook.cache.common.b bVar, com.facebook.imagepipeline.image.d dVar) {
        p1.b.d.d.a.v(h, "Found image for %s in staging area", bVar.c());
        this.g.m(bVar);
        return bolts.e.h(dVar);
    }

    private bolts.e<com.facebook.imagepipeline.image.d> o(com.facebook.cache.common.b bVar, AtomicBoolean atomicBoolean) {
        try {
            return bolts.e.b(new a(com.facebook.imagepipeline.g.a.d("BufferedDiskCache_getAsync"), atomicBoolean, bVar), this.d);
        } catch (Exception e2) {
            p1.b.d.d.a.E(h, e2, "Failed to schedule disk-cache read for %s", bVar.c());
            return bolts.e.g(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PooledByteBuffer q(com.facebook.cache.common.b bVar) throws IOException {
        try {
            p1.b.d.d.a.v(h, "Disk cache read for %s", bVar.c());
            p1.b.a.a aVarC = this.a.c(bVar);
            if (aVarC == null) {
                p1.b.d.d.a.v(h, "Disk cache miss for %s", bVar.c());
                this.g.i(bVar);
                return null;
            }
            p1.b.d.d.a.v(h, "Found entry in disk cache for %s", bVar.c());
            this.g.e(bVar);
            InputStream inputStreamA = aVarC.a();
            try {
                PooledByteBuffer pooledByteBufferD = this.f2814b.d(inputStreamA, (int) aVarC.size());
                inputStreamA.close();
                p1.b.d.d.a.v(h, "Successful read from disk cache for %s", bVar.c());
                return pooledByteBufferD;
            } catch (Throwable th) {
                inputStreamA.close();
                throw th;
            }
        } catch (IOException e2) {
            p1.b.d.d.a.E(h, e2, "Exception reading from cache for %s", bVar.c());
            this.g.n(bVar);
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(com.facebook.cache.common.b bVar, com.facebook.imagepipeline.image.d dVar) {
        p1.b.d.d.a.v(h, "About to write to disk-cache for key %s", bVar.c());
        try {
            this.a.g(bVar, new C0172e(dVar));
            this.g.k(bVar);
            p1.b.d.d.a.v(h, "Successful disk-cache write for key %s", bVar.c());
        } catch (IOException e2) {
            p1.b.d.d.a.E(h, e2, "Failed to write to disk-cache for key %s", bVar.c());
        }
    }

    public void h(com.facebook.cache.common.b bVar) {
        p1.b.d.c.k.g(bVar);
        this.a.b(bVar);
    }

    public bolts.e<Void> j() {
        this.f.a();
        try {
            return bolts.e.b(new d(com.facebook.imagepipeline.g.a.d("BufferedDiskCache_clearAll")), this.f2815e);
        } catch (Exception e2) {
            p1.b.d.d.a.E(h, e2, "Failed to schedule disk-cache clear", new Object[0]);
            return bolts.e.g(e2);
        }
    }

    public boolean k(com.facebook.cache.common.b bVar) {
        return this.f.b(bVar) || this.a.d(bVar);
    }

    public boolean l(com.facebook.cache.common.b bVar) {
        if (k(bVar)) {
            return true;
        }
        return i(bVar);
    }

    public bolts.e<com.facebook.imagepipeline.image.d> n(com.facebook.cache.common.b bVar, AtomicBoolean atomicBoolean) {
        try {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("BufferedDiskCache#get");
            }
            com.facebook.imagepipeline.image.d dVarC = this.f.c(bVar);
            return dVarC != null ? m(bVar, dVarC) : o(bVar, atomicBoolean);
        } finally {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        }
    }

    public void p(com.facebook.cache.common.b bVar, com.facebook.imagepipeline.image.d dVar) {
        try {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("BufferedDiskCache#put");
            }
            p1.b.d.c.k.g(bVar);
            p1.b.d.c.k.b(Boolean.valueOf(com.facebook.imagepipeline.image.d.W(dVar)));
            this.f.f(bVar, dVar);
            com.facebook.imagepipeline.image.d dVarB = com.facebook.imagepipeline.image.d.b(dVar);
            try {
                this.f2815e.execute(new b(com.facebook.imagepipeline.g.a.d("BufferedDiskCache_putAsync"), bVar, dVarB));
            } catch (Exception e2) {
                p1.b.d.d.a.E(h, e2, "Failed to schedule disk-cache write for %s", bVar.c());
                this.f.h(bVar, dVar);
                com.facebook.imagepipeline.image.d.c(dVarB);
            }
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        } catch (Throwable th) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
            throw th;
        }
    }

    public bolts.e<Void> r(com.facebook.cache.common.b bVar) {
        p1.b.d.c.k.g(bVar);
        this.f.g(bVar);
        try {
            return bolts.e.b(new c(com.facebook.imagepipeline.g.a.d("BufferedDiskCache_remove"), bVar), this.f2815e);
        } catch (Exception e2) {
            p1.b.d.d.a.E(h, e2, "Failed to schedule disk-cache remove for %s", bVar.c());
            return bolts.e.g(e2);
        }
    }
}
