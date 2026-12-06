package androidx.work.impl.utils;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: WorkTimer.java */
/* JADX INFO: loaded from: classes.dex */
public class o {
    private static final String f = androidx.work.m.f("WorkTimer");
    private final ThreadFactory a = new a(this);
    final Map<String, c> c = new HashMap();
    final Map<String, b> d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Object f1869e = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f1868b = Executors.newSingleThreadScheduledExecutor(this.a);

    /* JADX INFO: compiled from: WorkTimer.java */
    class a implements ThreadFactory {
        private int a = 0;

        a(o oVar) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            threadNewThread.setName("WorkManager-WorkTimer-thread-" + this.a);
            this.a = this.a + 1;
            return threadNewThread;
        }
    }

    /* JADX INFO: compiled from: WorkTimer.java */
    public interface b {
        void a(String str);
    }

    /* JADX INFO: compiled from: WorkTimer.java */
    public static class c implements Runnable {
        private final o a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f1870b;

        c(o oVar, String str) {
            this.a = oVar;
            this.f1870b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.f1869e) {
                if (this.a.c.remove(this.f1870b) != null) {
                    b bVarRemove = this.a.d.remove(this.f1870b);
                    if (bVarRemove != null) {
                        bVarRemove.a(this.f1870b);
                    }
                } else {
                    androidx.work.m.c().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f1870b), new Throwable[0]);
                }
            }
        }
    }

    public void a() {
        if (this.f1868b.isShutdown()) {
            return;
        }
        this.f1868b.shutdownNow();
    }

    public void b(String str, long j, b bVar) {
        synchronized (this.f1869e) {
            androidx.work.m.c().a(f, String.format("Starting timer for %s", str), new Throwable[0]);
            c(str);
            c cVar = new c(this, str);
            this.c.put(str, cVar);
            this.d.put(str, bVar);
            this.f1868b.schedule(cVar, j, TimeUnit.MILLISECONDS);
        }
    }

    public void c(String str) {
        synchronized (this.f1869e) {
            if (this.c.remove(str) != null) {
                androidx.work.m.c().a(f, String.format("Stopping timer for %s", str), new Throwable[0]);
                this.d.remove(str);
            }
        }
    }
}
