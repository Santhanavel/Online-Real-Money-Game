package com.facebook.datasource;

import android.util.Pair;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import p1.b.d.c.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDataSource<T> implements com.facebook.datasource.b<T> {
    private static volatile c h;
    private Map<String, Object> a;
    private T d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Throwable f2689e = null;
    private float f = 0.0f;
    private boolean c = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DataSourceStatus f2688b = DataSourceStatus.IN_PROGRESS;
    private final ConcurrentLinkedQueue<Pair<d<T>, Executor>> g = new ConcurrentLinkedQueue<>();

    private enum DataSourceStatus {
        IN_PROGRESS,
        SUCCESS,
        FAILURE
    }

    class a implements Runnable {
        final /* synthetic */ boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f2690b;
        final /* synthetic */ boolean c;

        a(boolean z, d dVar, boolean z2) {
            this.a = z;
            this.f2690b = dVar;
            this.c = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a) {
                this.f2690b.b(AbstractDataSource.this);
            } else if (this.c) {
                this.f2690b.a(AbstractDataSource.this);
            } else {
                this.f2690b.c(AbstractDataSource.this);
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ d a;

        b(d dVar) {
            this.a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.d(AbstractDataSource.this);
        }
    }

    public interface c {
        Runnable a(Runnable runnable, String str);
    }

    protected AbstractDataSource() {
    }

    public static c h() {
        return h;
    }

    private void l() {
        boolean zI = i();
        boolean zV = v();
        for (Pair<d<T>, Executor> pair : this.g) {
            k((d) pair.first, (Executor) pair.second, zI, zV);
        }
    }

    private synchronized boolean q(Throwable th, Map<String, Object> map) {
        if (!this.c && this.f2688b == DataSourceStatus.IN_PROGRESS) {
            this.f2688b = DataSourceStatus.FAILURE;
            this.f2689e = th;
            this.a = map;
            return true;
        }
        return false;
    }

    private synchronized boolean s(float f) {
        if (!this.c && this.f2688b == DataSourceStatus.IN_PROGRESS) {
            if (f < this.f) {
                return false;
            }
            this.f = f;
            return true;
        }
        return false;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0039 */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x003a, code lost:
    
        r4 = th;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean u(T r4, boolean r5) {
        /*
            r3 = this;
            r0 = 0
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L3c
            boolean r1 = r3.c     // Catch: java.lang.Throwable -> L39
            if (r1 != 0) goto L2d
            com.facebook.datasource.AbstractDataSource$DataSourceStatus r1 = r3.f2688b     // Catch: java.lang.Throwable -> L39
            com.facebook.datasource.AbstractDataSource$DataSourceStatus r2 = com.facebook.datasource.AbstractDataSource.DataSourceStatus.IN_PROGRESS     // Catch: java.lang.Throwable -> L39
            if (r1 == r2) goto Ld
            goto L2d
        Ld:
            if (r5 == 0) goto L17
            com.facebook.datasource.AbstractDataSource$DataSourceStatus r5 = com.facebook.datasource.AbstractDataSource.DataSourceStatus.SUCCESS     // Catch: java.lang.Throwable -> L39
            r3.f2688b = r5     // Catch: java.lang.Throwable -> L39
            r5 = 1065353216(0x3f800000, float:1.0)
            r3.f = r5     // Catch: java.lang.Throwable -> L39
        L17:
            T r5 = r3.d     // Catch: java.lang.Throwable -> L39
            if (r5 == r4) goto L24
            T r5 = r3.d     // Catch: java.lang.Throwable -> L39
            r3.d = r4     // Catch: java.lang.Throwable -> L21
            r4 = r5
            goto L25
        L21:
            r4 = move-exception
            r0 = r5
            goto L3a
        L24:
            r4 = r0
        L25:
            r5 = 1
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            if (r4 == 0) goto L2c
            r3.g(r4)
        L2c:
            return r5
        L2d:
            r5 = 0
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L35
            if (r4 == 0) goto L34
            r3.g(r4)
        L34:
            return r5
        L35:
            r5 = move-exception
            r0 = r4
            r4 = r5
            goto L3a
        L39:
            r4 = move-exception
        L3a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            throw r4     // Catch: java.lang.Throwable -> L3c
        L3c:
            r4 = move-exception
            if (r0 == 0) goto L42
            r3.g(r0)
        L42:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.datasource.AbstractDataSource.u(java.lang.Object, boolean):boolean");
    }

    private synchronized boolean v() {
        return j() && !isFinished();
    }

    @Override // com.facebook.datasource.b
    public synchronized boolean a() {
        return this.d != null;
    }

    @Override // com.facebook.datasource.b
    public synchronized Throwable b() {
        return this.f2689e;
    }

    @Override // com.facebook.datasource.b
    public synchronized float c() {
        return this.f;
    }

    @Override // com.facebook.datasource.b
    public boolean close() {
        synchronized (this) {
            if (this.c) {
                return false;
            }
            this.c = true;
            T t2 = this.d;
            this.d = null;
            if (t2 != null) {
                g(t2);
            }
            if (!isFinished()) {
                l();
            }
            synchronized (this) {
                this.g.clear();
            }
            return true;
        }
    }

    @Override // com.facebook.datasource.b
    public boolean d() {
        return false;
    }

    @Override // com.facebook.datasource.b
    public synchronized T e() {
        return this.d;
    }

    @Override // com.facebook.datasource.b
    public void f(d<T> dVar, Executor executor) {
        k.g(dVar);
        k.g(executor);
        synchronized (this) {
            if (this.c) {
                return;
            }
            if (this.f2688b == DataSourceStatus.IN_PROGRESS) {
                this.g.add(Pair.create(dVar, executor));
            }
            boolean z = a() || isFinished() || v();
            if (z) {
                k(dVar, executor, i(), v());
            }
        }
    }

    protected void g(T t2) {
    }

    @Override // com.facebook.datasource.b
    public Map<String, Object> getExtras() {
        return this.a;
    }

    public synchronized boolean i() {
        return this.f2688b == DataSourceStatus.FAILURE;
    }

    @Override // com.facebook.datasource.b
    public synchronized boolean isFinished() {
        return this.f2688b != DataSourceStatus.IN_PROGRESS;
    }

    public synchronized boolean j() {
        return this.c;
    }

    protected void k(d<T> dVar, Executor executor, boolean z, boolean z2) {
        Runnable aVar = new a(z, dVar, z2);
        c cVarH = h();
        if (cVarH != null) {
            aVar = cVarH.a(aVar, "AbstractDataSource_notifyDataSubscriber");
        }
        executor.execute(aVar);
    }

    protected void m() {
        for (Pair<d<T>, Executor> pair : this.g) {
            ((Executor) pair.second).execute(new b((d) pair.first));
        }
    }

    protected void n(Map<String, Object> map) {
        this.a = map;
    }

    protected boolean o(Throwable th) {
        return p(th, null);
    }

    protected boolean p(Throwable th, Map<String, Object> map) {
        boolean zQ = q(th, map);
        if (zQ) {
            l();
        }
        return zQ;
    }

    protected boolean r(float f) {
        boolean zS = s(f);
        if (zS) {
            m();
        }
        return zS;
    }

    protected boolean t(T t2, boolean z, Map<String, Object> map) {
        n(map);
        boolean zU = u(t2, z);
        if (zU) {
            l();
        }
        return zU;
    }
}
