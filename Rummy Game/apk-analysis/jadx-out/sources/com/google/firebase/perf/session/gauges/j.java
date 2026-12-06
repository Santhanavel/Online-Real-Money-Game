package com.google.firebase.perf.session.gauges;

import android.os.Build;
import android.os.Process;
import android.system.Os;
import android.system.OsConstants;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CpuGaugeCollector.java */
/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static final com.google.firebase.perf.g.a g = com.google.firebase.perf.g.a.e();
    private static final long h = TimeUnit.SECONDS.toMicros(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ScheduledFuture f4868e = null;
    private long f = -1;
    public final ConcurrentLinkedQueue<com.google.firebase.perf.v1.d> a = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f4867b = Executors.newSingleThreadScheduledExecutor();
    private final String c = "/proc/" + Integer.toString(Process.myPid()) + "/stat";
    private final long d = c();

    j() {
    }

    private long b(long j) {
        return Math.round((j / this.d) * h);
    }

    private long c() {
        if (Build.VERSION.SDK_INT >= 21) {
            return Os.sysconf(OsConstants._SC_CLK_TCK);
        }
        return -1L;
    }

    public static boolean d(long j) {
        return j <= 0;
    }

    private synchronized void g(final com.google.firebase.perf.util.f fVar) {
        try {
            this.f4867b.schedule(new Runnable() { // from class: com.google.firebase.perf.session.gauges.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.e(fVar);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e2) {
            g.j("Unable to collect Cpu Metric: " + e2.getMessage());
        }
    }

    private synchronized void h(long j, final com.google.firebase.perf.util.f fVar) {
        this.f = j;
        try {
            this.f4868e = this.f4867b.scheduleAtFixedRate(new Runnable() { // from class: com.google.firebase.perf.session.gauges.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.f(fVar);
                }
            }, 0L, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e2) {
            g.j("Unable to start collecting Cpu Metrics: " + e2.getMessage());
        }
    }

    private com.google.firebase.perf.v1.d k(com.google.firebase.perf.util.f fVar) {
        if (fVar == null) {
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(this.c));
            try {
                long jA = fVar.a();
                String[] strArrSplit = bufferedReader.readLine().split(" ");
                long j = Long.parseLong(strArrSplit[13]);
                long j2 = Long.parseLong(strArrSplit[15]);
                long j3 = Long.parseLong(strArrSplit[14]);
                long j4 = Long.parseLong(strArrSplit[16]);
                com.google.firebase.perf.v1.d.b bVarT = com.google.firebase.perf.v1.d.T();
                bVarT.D(jA);
                bVarT.E(b(j3 + j4));
                bVarT.I(b(j + j2));
                com.google.firebase.perf.v1.d dVarF = bVarT.F();
                bufferedReader.close();
                return dVarF;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e2) {
            g.j("Unable to read 'proc/[pid]/stat' file: " + e2.getMessage());
            return null;
        } catch (ArrayIndexOutOfBoundsException e3) {
            e = e3;
            g.j("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NullPointerException e4) {
            e = e4;
            g.j("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NumberFormatException e5) {
            e = e5;
            g.j("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        }
    }

    public void a(com.google.firebase.perf.util.f fVar) {
        g(fVar);
    }

    public /* synthetic */ void e(com.google.firebase.perf.util.f fVar) {
        com.google.firebase.perf.v1.d dVarK = k(fVar);
        if (dVarK != null) {
            this.a.add(dVarK);
        }
    }

    public /* synthetic */ void f(com.google.firebase.perf.util.f fVar) {
        com.google.firebase.perf.v1.d dVarK = k(fVar);
        if (dVarK != null) {
            this.a.add(dVarK);
        }
    }

    public void i(long j, com.google.firebase.perf.util.f fVar) {
        long j2 = this.d;
        if (j2 == -1 || j2 == 0 || d(j)) {
            return;
        }
        if (this.f4868e == null) {
            h(j, fVar);
        } else if (this.f != j) {
            j();
            h(j, fVar);
        }
    }

    public void j() {
        ScheduledFuture scheduledFuture = this.f4868e;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.f4868e = null;
        this.f = -1L;
    }
}
