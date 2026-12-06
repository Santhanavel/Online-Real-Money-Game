package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.util.StorageUnit;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MemoryGaugeCollector.java */
/* JADX INFO: loaded from: classes2.dex */
public class l {
    private static final com.google.firebase.perf.g.a f = com.google.firebase.perf.g.a.e();
    private final ScheduledExecutorService a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue<com.google.firebase.perf.v1.b> f4871b;
    private final Runtime c;
    private ScheduledFuture d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f4872e;

    l() {
        this(Executors.newSingleThreadScheduledExecutor(), Runtime.getRuntime());
    }

    private int b() {
        return com.google.firebase.perf.util.i.c(StorageUnit.BYTES.toKilobytes(this.c.totalMemory() - this.c.freeMemory()));
    }

    public static boolean c(long j) {
        return j <= 0;
    }

    private synchronized void f(final com.google.firebase.perf.util.f fVar) {
        try {
            this.a.schedule(new Runnable() { // from class: com.google.firebase.perf.session.gauges.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d(fVar);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e2) {
            f.j("Unable to collect Memory Metric: " + e2.getMessage());
        }
    }

    private synchronized void g(long j, final com.google.firebase.perf.util.f fVar) {
        this.f4872e = j;
        try {
            this.d = this.a.scheduleAtFixedRate(new Runnable() { // from class: com.google.firebase.perf.session.gauges.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.e(fVar);
                }
            }, 0L, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e2) {
            f.j("Unable to start collecting Memory Metrics: " + e2.getMessage());
        }
    }

    private com.google.firebase.perf.v1.b j(com.google.firebase.perf.util.f fVar) {
        if (fVar == null) {
            return null;
        }
        long jA = fVar.a();
        com.google.firebase.perf.v1.b.C0284b c0284bS = com.google.firebase.perf.v1.b.S();
        c0284bS.D(jA);
        c0284bS.E(b());
        return c0284bS.F();
    }

    public void a(com.google.firebase.perf.util.f fVar) {
        f(fVar);
    }

    public /* synthetic */ void d(com.google.firebase.perf.util.f fVar) {
        com.google.firebase.perf.v1.b bVarJ = j(fVar);
        if (bVarJ != null) {
            this.f4871b.add(bVarJ);
        }
    }

    public /* synthetic */ void e(com.google.firebase.perf.util.f fVar) {
        com.google.firebase.perf.v1.b bVarJ = j(fVar);
        if (bVarJ != null) {
            this.f4871b.add(bVarJ);
        }
    }

    public void h(long j, com.google.firebase.perf.util.f fVar) {
        if (c(j)) {
            return;
        }
        if (this.d == null) {
            g(j, fVar);
        } else if (this.f4872e != j) {
            i();
            g(j, fVar);
        }
    }

    public void i() {
        ScheduledFuture scheduledFuture = this.d;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.d = null;
        this.f4872e = -1L;
    }

    l(ScheduledExecutorService scheduledExecutorService, Runtime runtime) {
        this.d = null;
        this.f4872e = -1L;
        this.a = scheduledExecutorService;
        this.f4871b = new ConcurrentLinkedQueue<>();
        this.c = runtime;
    }
}
