package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class JobScheduler {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f2887b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2888e;
    private final Runnable c = new a();
    private final Runnable d = new b();
    com.facebook.imagepipeline.image.d f = null;
    int g = 0;
    JobState h = JobState.IDLE;
    long i = 0;
    long j = 0;

    enum JobState {
        IDLE,
        QUEUED,
        RUNNING,
        RUNNING_AND_PENDING
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JobScheduler.this.d();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JobScheduler.this.j();
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JobState.values().length];
            a = iArr;
            try {
                iArr[JobState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JobState.QUEUED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JobState.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[JobState.RUNNING_AND_PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface d {
        void a(com.facebook.imagepipeline.image.d dVar, int i);
    }

    static class e {
        private static ScheduledExecutorService a;

        static ScheduledExecutorService a() {
            if (a == null) {
                a = Executors.newSingleThreadScheduledExecutor();
            }
            return a;
        }
    }

    public JobScheduler(Executor executor, d dVar, int i) {
        this.a = executor;
        this.f2887b = dVar;
        this.f2888e = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        com.facebook.imagepipeline.image.d dVar;
        int i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            dVar = this.f;
            i = this.g;
            this.f = null;
            this.g = 0;
            this.h = JobState.RUNNING;
            this.j = jUptimeMillis;
        }
        try {
            if (i(dVar, i)) {
                this.f2887b.a(dVar, i);
            }
        } finally {
            com.facebook.imagepipeline.image.d.c(dVar);
            g();
        }
    }

    private void e(long j) {
        Runnable runnableA = com.facebook.imagepipeline.g.a.a(this.d, "JobScheduler_enqueueJob");
        if (j > 0) {
            e.a().schedule(runnableA, j, TimeUnit.MILLISECONDS);
        } else {
            runnableA.run();
        }
    }

    private void g() {
        long jMax;
        boolean z;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            if (this.h == JobState.RUNNING_AND_PENDING) {
                jMax = Math.max(this.j + ((long) this.f2888e), jUptimeMillis);
                z = true;
                this.i = jUptimeMillis;
                this.h = JobState.QUEUED;
            } else {
                this.h = JobState.IDLE;
                jMax = 0;
                z = false;
            }
        }
        if (z) {
            e(jMax - jUptimeMillis);
        }
    }

    private static boolean i(com.facebook.imagepipeline.image.d dVar, int i) {
        return com.facebook.imagepipeline.producers.b.d(i) || com.facebook.imagepipeline.producers.b.m(i, 4) || com.facebook.imagepipeline.image.d.W(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.a.execute(com.facebook.imagepipeline.g.a.a(this.c, "JobScheduler_submitJob"));
    }

    public void c() {
        com.facebook.imagepipeline.image.d dVar;
        synchronized (this) {
            dVar = this.f;
            this.f = null;
            this.g = 0;
        }
        com.facebook.imagepipeline.image.d.c(dVar);
    }

    public synchronized long f() {
        return this.j - this.i;
    }

    public boolean h() {
        long jMax;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            boolean z = false;
            if (!i(this.f, this.g)) {
                return false;
            }
            int i = c.a[this.h.ordinal()];
            if (i != 1) {
                if (i == 3) {
                    this.h = JobState.RUNNING_AND_PENDING;
                }
                jMax = 0;
            } else {
                jMax = Math.max(this.j + ((long) this.f2888e), jUptimeMillis);
                this.i = jUptimeMillis;
                this.h = JobState.QUEUED;
                z = true;
            }
            if (z) {
                e(jMax - jUptimeMillis);
            }
            return true;
        }
    }

    public boolean k(com.facebook.imagepipeline.image.d dVar, int i) {
        com.facebook.imagepipeline.image.d dVar2;
        if (!i(dVar, i)) {
            return false;
        }
        synchronized (this) {
            dVar2 = this.f;
            this.f = com.facebook.imagepipeline.image.d.b(dVar);
            this.g = i;
        }
        com.facebook.imagepipeline.image.d.c(dVar2);
        return true;
    }
}
