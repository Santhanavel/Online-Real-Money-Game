package com.google.android.gms.measurement.internal;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class n5 extends l6 {
    private static final AtomicLong l = new AtomicLong(Long.MIN_VALUE);
    private m5 c;
    private m5 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PriorityBlockingQueue f3949e;
    private final BlockingQueue f;
    private final Thread.UncaughtExceptionHandler g;
    private final Thread.UncaughtExceptionHandler h;
    private final Object i;
    private final Semaphore j;
    private volatile boolean k;

    n5(q5 q5Var) {
        super(q5Var);
        this.i = new Object();
        this.j = new Semaphore(2);
        this.f3949e = new PriorityBlockingQueue();
        this.f = new LinkedBlockingQueue();
        this.g = new k5(this, "Thread death: Uncaught exception on worker thread");
        this.h = new k5(this, "Thread death: Uncaught exception on network thread");
    }

    static /* bridge */ /* synthetic */ boolean B(n5 n5Var) {
        boolean z = n5Var.k;
        return false;
    }

    private final void D(l5 l5Var) {
        synchronized (this.i) {
            this.f3949e.add(l5Var);
            m5 m5Var = this.c;
            if (m5Var == null) {
                m5 m5Var2 = new m5(this, "Measurement Worker", this.f3949e);
                this.c = m5Var2;
                m5Var2.setUncaughtExceptionHandler(this.g);
                this.c.start();
            } else {
                m5Var.a();
            }
        }
    }

    public final void A(Runnable runnable) throws IllegalStateException {
        k();
        com.google.android.gms.common.internal.r.k(runnable);
        D(new l5(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean C() {
        return Thread.currentThread() == this.c;
    }

    @Override // com.google.android.gms.measurement.internal.k6
    public final void g() {
        if (Thread.currentThread() != this.d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.k6
    public final void h() {
        if (Thread.currentThread() != this.c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.l6
    protected final boolean j() {
        return false;
    }

    final Object r(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.a.a().z(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                this.a.b().w().a("Interrupted waiting for " + str);
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.a.b().w().a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final Future s(Callable callable) throws IllegalStateException {
        k();
        com.google.android.gms.common.internal.r.k(callable);
        l5 l5Var = new l5(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.c) {
            if (!this.f3949e.isEmpty()) {
                this.a.b().w().a("Callable skipped the worker queue.");
            }
            l5Var.run();
        } else {
            D(l5Var);
        }
        return l5Var;
    }

    public final Future t(Callable callable) throws IllegalStateException {
        k();
        com.google.android.gms.common.internal.r.k(callable);
        l5 l5Var = new l5(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.c) {
            l5Var.run();
        } else {
            D(l5Var);
        }
        return l5Var;
    }

    public final void y(Runnable runnable) throws IllegalStateException {
        k();
        com.google.android.gms.common.internal.r.k(runnable);
        l5 l5Var = new l5(this, runnable, false, "Task exception on network thread");
        synchronized (this.i) {
            this.f.add(l5Var);
            m5 m5Var = this.d;
            if (m5Var == null) {
                m5 m5Var2 = new m5(this, "Measurement Network", this.f);
                this.d = m5Var2;
                m5Var2.setUncaughtExceptionHandler(this.h);
                this.d.start();
            } else {
                m5Var.a();
            }
        }
    }

    public final void z(Runnable runnable) throws IllegalStateException {
        k();
        com.google.android.gms.common.internal.r.k(runnable);
        D(new l5(this, runnable, false, "Task exception on worker thread"));
    }
}
