package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t0 extends k1 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final t0 g;
    private static final long h;

    static {
        Long l;
        t0 t0Var = new t0();
        g = t0Var;
        j1.y0(t0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        h = timeUnit.toNanos(l.longValue());
    }

    private t0() {
    }

    private final synchronized void b1() {
        if (e1()) {
            debugStatus = 3;
            V0();
            notifyAll();
        }
    }

    private final synchronized Thread c1() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean d1() {
        return debugStatus == 4;
    }

    private final boolean e1() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    private final synchronized boolean f1() {
        if (e1()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    private final void g1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.l1
    protected Thread L0() {
        Thread thread = _thread;
        return thread == null ? c1() : thread;
    }

    @Override // kotlinx.coroutines.l1
    protected void M0(long j, k1.c cVar) {
        g1();
        throw null;
    }

    @Override // kotlinx.coroutines.k1
    public void R0(Runnable runnable) {
        if (d1()) {
            g1();
            throw null;
        }
        super.R0(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zT0;
        kotlin.q qVar;
        x2.a.d(this);
        b bVarA = c.a();
        if (bVarA != null) {
            bVarA.c();
        }
        try {
            if (!f1()) {
                if (zT0) {
                    return;
                } else {
                    return;
                }
            }
            long j = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jF0 = F0();
                if (jF0 == Long.MAX_VALUE) {
                    b bVarA2 = c.a();
                    Long lValueOf = bVarA2 == null ? null : Long.valueOf(bVarA2.a());
                    long jNanoTime = lValueOf == null ? System.nanoTime() : lValueOf.longValue();
                    if (j == Long.MAX_VALUE) {
                        j = h + jNanoTime;
                    }
                    long j2 = j - jNanoTime;
                    if (j2 <= 0) {
                        if (zT0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jF0 = kotlin.x.i.e(jF0, j2);
                } else {
                    j = Long.MAX_VALUE;
                }
                if (jF0 > 0) {
                    if (e1()) {
                        if (zT0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    b bVarA3 = c.a();
                    if (bVarA3 == null) {
                        qVar = null;
                    } else {
                        bVarA3.b(this, jF0);
                        qVar = kotlin.q.a;
                    }
                    if (qVar == null) {
                        LockSupport.parkNanos(this, jF0);
                    }
                }
            }
        } finally {
            _thread = null;
            b1();
            b bVarA4 = c.a();
            if (bVarA4 != null) {
                bVarA4.g();
            }
            if (!T0()) {
                L0();
            }
        }
    }

    @Override // kotlinx.coroutines.k1, kotlinx.coroutines.j1
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // kotlinx.coroutines.k1, kotlinx.coroutines.x0
    public f1 y(long j, Runnable runnable, kotlin.t.g gVar) {
        return Y0(j, runnable);
    }
}
