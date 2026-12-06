package com.google.android.gms.measurement.internal;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class m5 extends Thread {
    private final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BlockingQueue f3944b;
    private boolean c = false;
    final /* synthetic */ n5 d;

    public m5(n5 n5Var, String str, BlockingQueue blockingQueue) {
        this.d = n5Var;
        com.google.android.gms.common.internal.r.k(str);
        com.google.android.gms.common.internal.r.k(blockingQueue);
        this.a = new Object();
        this.f3944b = blockingQueue;
        setName(str);
    }

    private final void b() {
        synchronized (this.d.i) {
            if (!this.c) {
                this.d.j.release();
                this.d.i.notifyAll();
                n5 n5Var = this.d;
                if (this == n5Var.c) {
                    n5Var.c = null;
                } else if (this == n5Var.d) {
                    n5Var.d = null;
                } else {
                    n5Var.a.b().r().a("Current scheduler thread is neither worker nor network");
                }
                this.c = true;
            }
        }
    }

    private final void c(InterruptedException interruptedException) {
        this.d.a.b().w().b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    public final void a() {
        synchronized (this.a) {
            this.a.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.d.j.acquire();
                z = true;
            } catch (InterruptedException e2) {
                c(e2);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                l5 l5Var = (l5) this.f3944b.poll();
                if (l5Var == null) {
                    synchronized (this.a) {
                        if (this.f3944b.peek() == null) {
                            n5.B(this.d);
                            try {
                                this.a.wait(30000L);
                            } catch (InterruptedException e3) {
                                c(e3);
                            }
                        }
                    }
                    synchronized (this.d.i) {
                        if (this.f3944b.peek() == null) {
                            break;
                        }
                    }
                } else {
                    Process.setThreadPriority(true != l5Var.f3935b ? 10 : threadPriority);
                    l5Var.run();
                }
            }
            if (this.d.a.z().B(null, r3.g0)) {
                b();
            }
            b();
        } catch (Throwable th) {
            b();
            throw th;
        }
    }
}
