package com.google.firebase.crashlytics.h.m;

import com.google.android.datatransport.e;
import com.google.android.datatransport.g;
import com.google.android.gms.tasks.f;
import com.google.firebase.crashlytics.internal.common.d0;
import com.google.firebase.crashlytics.internal.common.s;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ReportQueue.java */
/* JADX INFO: loaded from: classes2.dex */
final class d {
    private final double a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f4505b;
    private final long c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BlockingQueue<Runnable> f4506e;
    private final ThreadPoolExecutor f;
    private final e<CrashlyticsReport> g;
    private final d0 h;
    private int i;
    private long j;

    /* JADX INFO: compiled from: ReportQueue.java */
    private final class b implements Runnable {
        private final s a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f<s> f4507b;

        @Override // java.lang.Runnable
        public void run() {
            d.this.l(this.a, this.f4507b);
            d.this.h.c();
            double dE = d.this.e();
            com.google.firebase.crashlytics.h.f.f().b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dE / 1000.0d)) + " s for report: " + this.a.d());
            d.m(dE);
        }

        private b(s sVar, f<s> fVar) {
            this.a = sVar;
            this.f4507b = fVar;
        }
    }

    d(e<CrashlyticsReport> eVar, com.google.firebase.crashlytics.internal.settings.d dVar, d0 d0Var) {
        this(dVar.d, dVar.f4650e, ((long) dVar.f) * 1000, eVar, d0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double e() {
        return Math.min(3600000.0d, (60000.0d / this.a) * Math.pow(this.f4505b, f()));
    }

    private int f() {
        if (this.j == 0) {
            this.j = k();
        }
        int iK = (int) ((k() - this.j) / this.c);
        int iMin = i() ? Math.min(100, this.i + iK) : Math.max(0, this.i - iK);
        if (this.i != iMin) {
            this.i = iMin;
            this.j = k();
        }
        return iMin;
    }

    private boolean h() {
        return this.f4506e.size() < this.d;
    }

    private boolean i() {
        return this.f4506e.size() == this.d;
    }

    static /* synthetic */ void j(f fVar, s sVar, Exception exc) {
        if (exc != null) {
            fVar.d(exc);
        } else {
            fVar.e(sVar);
        }
    }

    private long k() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(final s sVar, final f<s> fVar) {
        com.google.firebase.crashlytics.h.f.f().b("Sending report through Google DataTransport: " + sVar.d());
        this.g.b(com.google.android.datatransport.c.e(sVar.b()), new g() { // from class: com.google.firebase.crashlytics.h.m.b
            @Override // com.google.android.datatransport.g
            public final void a(Exception exc) {
                d.j(fVar, sVar, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(double d) {
        try {
            Thread.sleep((long) d);
        } catch (InterruptedException unused) {
        }
    }

    f<s> g(s sVar, boolean z) {
        synchronized (this.f4506e) {
            f<s> fVar = new f<>();
            if (!z) {
                l(sVar, fVar);
                return fVar;
            }
            this.h.b();
            if (!h()) {
                f();
                com.google.firebase.crashlytics.h.f.f().b("Dropping report due to queue being full: " + sVar.d());
                this.h.a();
                fVar.e(sVar);
                return fVar;
            }
            com.google.firebase.crashlytics.h.f.f().b("Enqueueing report: " + sVar.d());
            com.google.firebase.crashlytics.h.f.f().b("Queue size: " + this.f4506e.size());
            this.f.execute(new b(sVar, fVar));
            com.google.firebase.crashlytics.h.f.f().b("Closing task for report: " + sVar.d());
            fVar.e(sVar);
            return fVar;
        }
    }

    d(double d, double d3, long j, e<CrashlyticsReport> eVar, d0 d0Var) {
        this.a = d;
        this.f4505b = d3;
        this.c = j;
        this.g = eVar;
        this.h = d0Var;
        this.d = (int) d;
        this.f4506e = new ArrayBlockingQueue(this.d);
        this.f = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, this.f4506e);
        this.i = 0;
        this.j = 0L;
    }
}
