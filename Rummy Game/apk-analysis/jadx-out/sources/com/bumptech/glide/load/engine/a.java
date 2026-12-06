package com.bumptech.glide.load.engine;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: ActiveResources.java */
/* JADX INFO: loaded from: classes.dex */
final class a {
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f2243b;
    final Map<com.bumptech.glide.load.c, d> c;
    private final ReferenceQueue<o<?>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o.a f2244e;
    private volatile boolean f;
    private volatile c g;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActiveResources.java */
    class ThreadFactoryC0119a implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ActiveResources.java */
        class RunnableC0120a implements Runnable {
            final /* synthetic */ Runnable a;

            RunnableC0120a(ThreadFactoryC0119a threadFactoryC0119a, Runnable runnable) {
                this.a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.a.run();
            }
        }

        ThreadFactoryC0119a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0120a(this, runnable), "glide-active-resources");
        }
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    interface c {
        void a();
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    static final class d extends WeakReference<o<?>> {
        final com.bumptech.glide.load.c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f2245b;
        t<?> c;

        d(com.bumptech.glide.load.c cVar, o<?> oVar, ReferenceQueue<? super o<?>> referenceQueue, boolean z) {
            t<?> tVar;
            super(oVar, referenceQueue);
            com.bumptech.glide.p.j.d(cVar);
            this.a = cVar;
            if (oVar.e() && z) {
                t<?> tVarD = oVar.d();
                com.bumptech.glide.p.j.d(tVarD);
                tVar = tVarD;
            } else {
                tVar = null;
            }
            this.c = tVar;
            this.f2245b = oVar.e();
        }

        void a() {
            this.c = null;
            clear();
        }
    }

    a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC0119a()));
    }

    synchronized void a(com.bumptech.glide.load.c cVar, o<?> oVar) {
        d dVarPut = this.c.put(cVar, new d(cVar, oVar, this.d, this.a));
        if (dVarPut != null) {
            dVarPut.a();
        }
    }

    void b() {
        while (!this.f) {
            try {
                c((d) this.d.remove());
                c cVar = this.g;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(d dVar) {
        synchronized (this) {
            this.c.remove(dVar.a);
            if (dVar.f2245b && dVar.c != null) {
                this.f2244e.d(dVar.a, new o<>(dVar.c, true, false, dVar.a, this.f2244e));
            }
        }
    }

    synchronized void d(com.bumptech.glide.load.c cVar) {
        d dVarRemove = this.c.remove(cVar);
        if (dVarRemove != null) {
            dVarRemove.a();
        }
    }

    synchronized o<?> e(com.bumptech.glide.load.c cVar) {
        d dVar = this.c.get(cVar);
        if (dVar == null) {
            return null;
        }
        o<?> oVar = dVar.get();
        if (oVar == null) {
            c(dVar);
        }
        return oVar;
    }

    void f(o.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f2244e = aVar;
            }
        }
    }

    void g() {
        this.f = true;
        Executor executor = this.f2243b;
        if (executor instanceof ExecutorService) {
            com.bumptech.glide.p.e.c((ExecutorService) executor);
        }
    }

    a(boolean z, Executor executor) {
        this.c = new HashMap();
        this.d = new ReferenceQueue<>();
        this.a = z;
        this.f2243b = executor;
        executor.execute(new b());
    }
}
