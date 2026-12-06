package f2;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AsyncTimeout.kt */
/* JADX INFO: loaded from: classes4.dex */
public class d extends d0 {
    private static d j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5605e;
    private d f;
    private long g;
    public static final a k = new a(null);
    private static final long h = TimeUnit.SECONDS.toMillis(60);
    private static final long i = TimeUnit.MILLISECONDS.toNanos(h);

    /* JADX INFO: compiled from: AsyncTimeout.kt */
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(d dVar) {
            synchronized (d.class) {
                for (d dVar2 = d.j; dVar2 != null; dVar2 = dVar2.f) {
                    if (dVar2.f == dVar) {
                        dVar2.f = dVar.f;
                        dVar.f = null;
                        return false;
                    }
                }
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(d dVar, long j, boolean z) {
            synchronized (d.class) {
                if (d.j == null) {
                    d.j = new d();
                    new b().start();
                }
                long jNanoTime = System.nanoTime();
                if (j != 0 && z) {
                    dVar.g = Math.min(j, dVar.c() - jNanoTime) + jNanoTime;
                } else if (j != 0) {
                    dVar.g = j + jNanoTime;
                } else {
                    if (!z) {
                        throw new AssertionError();
                    }
                    dVar.g = dVar.c();
                }
                long jU = dVar.u(jNanoTime);
                d dVar2 = d.j;
                kotlin.u.d.l.c(dVar2);
                while (dVar2.f != null) {
                    d dVar3 = dVar2.f;
                    kotlin.u.d.l.c(dVar3);
                    if (jU < dVar3.u(jNanoTime)) {
                        break;
                    }
                    dVar2 = dVar2.f;
                    kotlin.u.d.l.c(dVar2);
                }
                dVar.f = dVar2.f;
                dVar2.f = dVar;
                if (dVar2 == d.j) {
                    d.class.notify();
                }
                kotlin.q qVar = kotlin.q.a;
            }
        }

        public final d c() throws InterruptedException {
            d dVar = d.j;
            kotlin.u.d.l.c(dVar);
            d dVar2 = dVar.f;
            if (dVar2 == null) {
                long jNanoTime = System.nanoTime();
                d.class.wait(d.h);
                d dVar3 = d.j;
                kotlin.u.d.l.c(dVar3);
                if (dVar3.f != null || System.nanoTime() - jNanoTime < d.i) {
                    return null;
                }
                return d.j;
            }
            long jU = dVar2.u(System.nanoTime());
            if (jU > 0) {
                long j = jU / 1000000;
                d.class.wait(j, (int) (jU - (1000000 * j)));
                return null;
            }
            d dVar4 = d.j;
            kotlin.u.d.l.c(dVar4);
            dVar4.f = dVar2.f;
            dVar2.f = null;
            return dVar2;
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: AsyncTimeout.kt */
    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            d dVarC;
            while (true) {
                try {
                    synchronized (d.class) {
                        dVarC = d.k.c();
                        if (dVarC == d.j) {
                            d.j = null;
                            return;
                        }
                        kotlin.q qVar = kotlin.q.a;
                    }
                    if (dVarC != null) {
                        dVarC.x();
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: AsyncTimeout.kt */
    public static final class c implements a0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0 f5606b;

        c(a0 a0Var) {
            this.f5606b = a0Var;
        }

        @Override // f2.a0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d j() {
            return d.this;
        }

        @Override // f2.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            d dVar = d.this;
            dVar.r();
            try {
                try {
                    this.f5606b.close();
                    kotlin.q qVar = kotlin.q.a;
                    if (dVar.s()) {
                        throw dVar.m(null);
                    }
                } catch (IOException e2) {
                    if (!dVar.s()) {
                        throw e2;
                    }
                    throw dVar.m(e2);
                }
            } catch (Throwable th) {
                dVar.s();
                throw th;
            }
        }

        @Override // f2.a0
        public void e0(f fVar, long j) throws IOException {
            kotlin.u.d.l.e(fVar, "source");
            f2.c.b(fVar.J0(), 0L, j);
            while (true) {
                long j2 = 0;
                if (j <= 0) {
                    return;
                }
                x xVar = fVar.a;
                kotlin.u.d.l.c(xVar);
                while (j2 < 65536) {
                    j2 += (long) (xVar.c - xVar.f5624b);
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    } else {
                        xVar = xVar.f;
                        kotlin.u.d.l.c(xVar);
                    }
                }
                d dVar = d.this;
                dVar.r();
                try {
                    try {
                        this.f5606b.e0(fVar, j2);
                        kotlin.q qVar = kotlin.q.a;
                        if (dVar.s()) {
                            throw dVar.m(null);
                        }
                        j -= j2;
                    } catch (IOException e2) {
                        if (!dVar.s()) {
                            throw e2;
                        }
                        throw dVar.m(e2);
                    }
                } catch (Throwable th) {
                    dVar.s();
                    throw th;
                }
            }
        }

        @Override // f2.a0, java.io.Flushable
        public void flush() throws IOException {
            d dVar = d.this;
            dVar.r();
            try {
                try {
                    this.f5606b.flush();
                    kotlin.q qVar = kotlin.q.a;
                    if (dVar.s()) {
                        throw dVar.m(null);
                    }
                } catch (IOException e2) {
                    if (!dVar.s()) {
                        throw e2;
                    }
                    throw dVar.m(e2);
                }
            } catch (Throwable th) {
                dVar.s();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f5606b + ')';
        }
    }

    /* JADX INFO: renamed from: f2.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncTimeout.kt */
    public static final class C0320d implements c0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c0 f5607b;

        C0320d(c0 c0Var) {
            this.f5607b = c0Var;
        }

        @Override // f2.c0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d j() {
            return d.this;
        }

        @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            d dVar = d.this;
            dVar.r();
            try {
                try {
                    this.f5607b.close();
                    kotlin.q qVar = kotlin.q.a;
                    if (dVar.s()) {
                        throw dVar.m(null);
                    }
                } catch (IOException e2) {
                    if (!dVar.s()) {
                        throw e2;
                    }
                    throw dVar.m(e2);
                }
            } catch (Throwable th) {
                dVar.s();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f5607b + ')';
        }

        @Override // f2.c0
        public long u0(f fVar, long j) throws IOException {
            kotlin.u.d.l.e(fVar, "sink");
            d dVar = d.this;
            dVar.r();
            try {
                try {
                    long jU0 = this.f5607b.u0(fVar, j);
                    if (dVar.s()) {
                        throw dVar.m(null);
                    }
                    return jU0;
                } catch (IOException e2) {
                    if (dVar.s()) {
                        throw dVar.m(e2);
                    }
                    throw e2;
                }
            } catch (Throwable th) {
                dVar.s();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long u(long j2) {
        return this.g - j2;
    }

    public final IOException m(IOException iOException) {
        return t(iOException);
    }

    public final void r() {
        if (!(!this.f5605e)) {
            throw new IllegalStateException("Unbalanced enter/exit".toString());
        }
        long jH = h();
        boolean zE = e();
        if (jH != 0 || zE) {
            this.f5605e = true;
            k.e(this, jH, zE);
        }
    }

    public final boolean s() {
        if (!this.f5605e) {
            return false;
        }
        this.f5605e = false;
        return k.d(this);
    }

    protected IOException t(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final a0 v(a0 a0Var) {
        kotlin.u.d.l.e(a0Var, "sink");
        return new c(a0Var);
    }

    public final c0 w(c0 c0Var) {
        kotlin.u.d.l.e(c0Var, "source");
        return new C0320d(c0Var);
    }

    protected void x() {
    }
}
