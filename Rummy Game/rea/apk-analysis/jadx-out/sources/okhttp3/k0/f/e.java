package okhttp3.k0.f;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.q;
import kotlin.u.d.g;
import kotlin.u.d.l;

/* JADX INFO: compiled from: TaskRunner.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static final Logger i;
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6701b;
    private long c;
    private final List<okhttp3.k0.f.d> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<okhttp3.k0.f.d> f6702e;
    private final Runnable f;
    private final a g;
    public static final b j = new b(null);
    public static final e h = new e(new c(okhttp3.k0.c.J(okhttp3.k0.c.h + " TaskRunner", true)));

    /* JADX INFO: compiled from: TaskRunner.kt */
    public interface a {
        void a(e eVar);

        long b();

        void c(e eVar, long j);

        void execute(Runnable runnable);
    }

    /* JADX INFO: compiled from: TaskRunner.kt */
    public static final class b {
        private b() {
        }

        public final Logger a() {
            return e.i;
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: TaskRunner.kt */
    public static final class c implements a {
        private final ThreadPoolExecutor a;

        public c(ThreadFactory threadFactory) {
            l.e(threadFactory, "threadFactory");
            this.a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // okhttp3.k0.f.e.a
        public void a(e eVar) {
            l.e(eVar, "taskRunner");
            eVar.notify();
        }

        @Override // okhttp3.k0.f.e.a
        public long b() {
            return System.nanoTime();
        }

        @Override // okhttp3.k0.f.e.a
        public void c(e eVar, long j) throws InterruptedException {
            l.e(eVar, "taskRunner");
            long j2 = j / 1000000;
            long j3 = j - (1000000 * j2);
            if (j2 > 0 || j > 0) {
                eVar.wait(j2, (int) j3);
            }
        }

        @Override // okhttp3.k0.f.e.a
        public void execute(Runnable runnable) {
            l.e(runnable, "runnable");
            this.a.execute(runnable);
        }
    }

    /* JADX INFO: compiled from: TaskRunner.kt */
    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            okhttp3.k0.f.a aVarD;
            while (true) {
                synchronized (e.this) {
                    aVarD = e.this.d();
                }
                if (aVarD == null) {
                    return;
                }
                okhttp3.k0.f.d dVarD = aVarD.d();
                l.c(dVarD);
                long jB = -1;
                boolean zIsLoggable = e.j.a().isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jB = dVarD.h().g().b();
                    okhttp3.k0.f.b.c(aVarD, dVarD, "starting");
                }
                try {
                    e.this.j(aVarD);
                    try {
                        q qVar = q.a;
                        if (zIsLoggable) {
                            okhttp3.k0.f.b.c(aVarD, dVarD, "finished run in " + okhttp3.k0.f.b.b(dVarD.h().g().b() - jB));
                        }
                    } catch (Throwable th) {
                        if (zIsLoggable) {
                            okhttp3.k0.f.b.c(aVarD, dVarD, "failed a run in " + okhttp3.k0.f.b.b(dVarD.h().g().b() - jB));
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    e.this.g().execute(this);
                    throw th2;
                }
            }
        }
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        l.d(logger, "Logger.getLogger(TaskRunner::class.java.name)");
        i = logger;
    }

    public e(a aVar) {
        l.e(aVar, "backend");
        this.g = aVar;
        this.a = 10000;
        this.d = new ArrayList();
        this.f6702e = new ArrayList();
        this.f = new d();
    }

    private final void c(okhttp3.k0.f.a aVar, long j2) {
        if (okhttp3.k0.c.g && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        okhttp3.k0.f.d dVarD = aVar.d();
        l.c(dVarD);
        if (!(dVarD.c() == aVar)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean zD = dVarD.d();
        dVarD.m(false);
        dVarD.l(null);
        this.d.remove(dVarD);
        if (j2 != -1 && !zD && !dVarD.g()) {
            dVarD.k(aVar, j2, true);
        }
        if (!dVarD.e().isEmpty()) {
            this.f6702e.add(dVarD);
        }
    }

    private final void e(okhttp3.k0.f.a aVar) {
        if (!okhttp3.k0.c.g || Thread.holdsLock(this)) {
            aVar.g(-1L);
            okhttp3.k0.f.d dVarD = aVar.d();
            l.c(dVarD);
            dVarD.e().remove(aVar);
            this.f6702e.remove(dVarD);
            dVarD.l(aVar);
            this.d.add(dVarD);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        l.d(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(okhttp3.k0.f.a aVar) {
        if (okhttp3.k0.c.g && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        l.d(threadCurrentThread2, "currentThread");
        String name = threadCurrentThread2.getName();
        threadCurrentThread2.setName(aVar.b());
        try {
            long jF = aVar.f();
            synchronized (this) {
                c(aVar, jF);
                q qVar = q.a;
            }
        } finally {
            synchronized (this) {
                c(aVar, -1L);
                q qVar2 = q.a;
                threadCurrentThread2.setName(name);
            }
        }
    }

    public final okhttp3.k0.f.a d() {
        boolean z;
        if (okhttp3.k0.c.g && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        while (!this.f6702e.isEmpty()) {
            long jB = this.g.b();
            long jMin = Long.MAX_VALUE;
            Iterator<okhttp3.k0.f.d> it = this.f6702e.iterator();
            okhttp3.k0.f.a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                okhttp3.k0.f.a aVar2 = it.next().e().get(0);
                long jMax = Math.max(0L, aVar2.c() - jB);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar != null) {
                        z = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            if (aVar != null) {
                e(aVar);
                if (z || (!this.f6701b && (!this.f6702e.isEmpty()))) {
                    this.g.execute(this.f);
                }
                return aVar;
            }
            if (this.f6701b) {
                if (jMin < this.c - jB) {
                    this.g.a(this);
                }
                return null;
            }
            this.f6701b = true;
            this.c = jB + jMin;
            try {
                try {
                    this.g.c(this, jMin);
                } catch (InterruptedException unused) {
                    f();
                }
                this.f6701b = false;
            } catch (Throwable th) {
                this.f6701b = false;
                throw th;
            }
        }
        return null;
    }

    public final void f() {
        for (int size = this.d.size() - 1; size >= 0; size--) {
            this.d.get(size).b();
        }
        for (int size2 = this.f6702e.size() - 1; size2 >= 0; size2--) {
            okhttp3.k0.f.d dVar = this.f6702e.get(size2);
            dVar.b();
            if (dVar.e().isEmpty()) {
                this.f6702e.remove(size2);
            }
        }
    }

    public final a g() {
        return this.g;
    }

    public final void h(okhttp3.k0.f.d dVar) {
        l.e(dVar, "taskQueue");
        if (okhttp3.k0.c.g && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        if (dVar.c() == null) {
            if (!dVar.e().isEmpty()) {
                okhttp3.k0.c.a(this.f6702e, dVar);
            } else {
                this.f6702e.remove(dVar);
            }
        }
        if (this.f6701b) {
            this.g.a(this);
        } else {
            this.g.execute(this.f);
        }
    }

    public final okhttp3.k0.f.d i() {
        int i2;
        synchronized (this) {
            i2 = this.a;
            this.a = i2 + 1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append('Q');
        sb.append(i2);
        return new okhttp3.k0.f.d(this, sb.toString());
    }
}
