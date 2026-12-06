package com.google.firebase.crashlytics.internal.common;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: ExecutorUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: compiled from: ExecutorUtils.java */
    class a implements ThreadFactory {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicLong f4545b;

        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExecutorUtils.java */
        class C0247a extends j {
            final /* synthetic */ Runnable a;

            C0247a(a aVar, Runnable runnable) {
                this.a = runnable;
            }

            @Override // com.google.firebase.crashlytics.internal.common.j
            public void a() {
                this.a.run();
            }
        }

        a(String str, AtomicLong atomicLong) {
            this.a = str;
            this.f4545b = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(new C0247a(this, runnable));
            threadNewThread.setName(this.a + this.f4545b.getAndIncrement());
            return threadNewThread;
        }
    }

    /* JADX INFO: compiled from: ExecutorUtils.java */
    class b extends j {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ExecutorService f4546b;
        final /* synthetic */ long c;
        final /* synthetic */ TimeUnit d;

        b(String str, ExecutorService executorService, long j, TimeUnit timeUnit) {
            this.a = str;
            this.f4546b = executorService;
            this.c = j;
            this.d = timeUnit;
        }

        @Override // com.google.firebase.crashlytics.internal.common.j
        public void a() {
            try {
                com.google.firebase.crashlytics.h.f.f().b("Executing shutdown hook for " + this.a);
                this.f4546b.shutdown();
                if (this.f4546b.awaitTermination(this.c, this.d)) {
                    return;
                }
                com.google.firebase.crashlytics.h.f.f().b(this.a + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.f4546b.shutdownNow();
            } catch (InterruptedException unused) {
                com.google.firebase.crashlytics.h.f.f().b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.a));
                this.f4546b.shutdownNow();
            }
        }
    }

    private static void a(String str, ExecutorService executorService) {
        b(str, executorService, 2L, TimeUnit.SECONDS);
    }

    private static void b(String str, ExecutorService executorService, long j, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new b(str, executorService, j, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }

    public static ExecutorService c(String str) {
        ExecutorService executorServiceE = e(d(str), new ThreadPoolExecutor.DiscardPolicy());
        a(str, executorServiceE);
        return executorServiceE;
    }

    public static ThreadFactory d(String str) {
        return new a(str, new AtomicLong(1L));
    }

    private static ExecutorService e(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }
}
