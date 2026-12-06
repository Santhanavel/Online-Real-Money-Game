package okhttp3.internal.http2;

import f2.a0;
import f2.c0;
import f2.d0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.q;
import okhttp3.w;

/* JADX INFO: compiled from: Http2Stream.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    private long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f6661b;
    private long c;
    private long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayDeque<w> f6662e;
    private boolean f;
    private final b g;
    private final a h;
    private final c i;
    private final c j;
    private ErrorCode k;
    private IOException l;
    private final int m;
    private final d n;

    /* JADX INFO: compiled from: Http2Stream.kt */
    public final class a implements a0 {
        private final f2.f a = new f2.f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private w f6663b;
        private boolean c;
        private boolean d;

        public a(boolean z) {
            this.d = z;
        }

        private final void a(boolean z) throws IOException {
            long jMin;
            boolean z2;
            synchronized (g.this) {
                g.this.s().r();
                while (g.this.r() >= g.this.q() && !this.d && !this.c && g.this.h() == null) {
                    try {
                        g.this.D();
                    } catch (Throwable th) {
                        g.this.s().y();
                        throw th;
                    }
                }
                g.this.s().y();
                g.this.c();
                jMin = Math.min(g.this.q() - g.this.r(), this.a.J0());
                g gVar = g.this;
                gVar.B(gVar.r() + jMin);
                z2 = z && jMin == this.a.J0() && g.this.h() == null;
                q qVar = q.a;
            }
            g.this.s().r();
            try {
                g.this.g().W0(g.this.j(), z2, this.a, jMin);
            } finally {
                g.this.s().y();
            }
        }

        public final boolean b() {
            return this.c;
        }

        public final boolean c() {
            return this.d;
        }

        @Override // f2.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            g gVar = g.this;
            if (okhttp3.k0.c.g && Thread.holdsLock(gVar)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(gVar);
                throw new AssertionError(sb.toString());
            }
            synchronized (g.this) {
                if (this.c) {
                    return;
                }
                boolean z = g.this.h() == null;
                q qVar = q.a;
                if (!g.this.o().d) {
                    boolean z2 = this.a.J0() > 0;
                    if (this.f6663b != null) {
                        while (this.a.J0() > 0) {
                            a(false);
                        }
                        d dVarG = g.this.g();
                        int iJ = g.this.j();
                        w wVar = this.f6663b;
                        kotlin.u.d.l.c(wVar);
                        dVarG.X0(iJ, z, okhttp3.k0.c.K(wVar));
                    } else if (z2) {
                        while (this.a.J0() > 0) {
                            a(true);
                        }
                    } else if (z) {
                        g.this.g().W0(g.this.j(), true, null, 0L);
                    }
                }
                synchronized (g.this) {
                    this.c = true;
                    q qVar2 = q.a;
                }
                g.this.g().flush();
                g.this.b();
            }
        }

        @Override // f2.a0
        public void e0(f2.f fVar, long j) throws IOException {
            kotlin.u.d.l.e(fVar, "source");
            g gVar = g.this;
            if (!okhttp3.k0.c.g || !Thread.holdsLock(gVar)) {
                this.a.e0(fVar, j);
                while (this.a.J0() >= 16384) {
                    a(false);
                }
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(gVar);
            throw new AssertionError(sb.toString());
        }

        @Override // f2.a0, java.io.Flushable
        public void flush() throws IOException {
            g gVar = g.this;
            if (okhttp3.k0.c.g && Thread.holdsLock(gVar)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(gVar);
                throw new AssertionError(sb.toString());
            }
            synchronized (g.this) {
                g.this.c();
                q qVar = q.a;
            }
            while (this.a.J0() > 0) {
                a(false);
                g.this.g().flush();
            }
        }

        @Override // f2.a0
        public d0 j() {
            return g.this.s();
        }
    }

    /* JADX INFO: compiled from: Http2Stream.kt */
    public final class b implements c0 {
        private final f2.f a = new f2.f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f2.f f6665b = new f2.f();
        private w c;
        private boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f6666e;
        private boolean f;

        public b(long j, boolean z) {
            this.f6666e = j;
            this.f = z;
        }

        private final void l(long j) {
            g gVar = g.this;
            if (!okhttp3.k0.c.g || !Thread.holdsLock(gVar)) {
                g.this.g().V0(j);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(gVar);
            throw new AssertionError(sb.toString());
        }

        public final boolean a() {
            return this.d;
        }

        public final boolean b() {
            return this.f;
        }

        public final void c(f2.h hVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            long jJ0;
            kotlin.u.d.l.e(hVar, "source");
            g gVar = g.this;
            if (okhttp3.k0.c.g && Thread.holdsLock(gVar)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(gVar);
                throw new AssertionError(sb.toString());
            }
            while (j > 0) {
                synchronized (g.this) {
                    z = this.f;
                    z2 = true;
                    z3 = this.f6665b.J0() + j > this.f6666e;
                    q qVar = q.a;
                }
                if (z3) {
                    hVar.e(j);
                    g.this.f(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    hVar.e(j);
                    return;
                }
                long jU0 = hVar.u0(this.a, j);
                if (jU0 == -1) {
                    throw new EOFException();
                }
                j -= jU0;
                synchronized (g.this) {
                    if (this.d) {
                        jJ0 = this.a.J0();
                        this.a.a();
                    } else {
                        if (this.f6665b.J0() != 0) {
                            z2 = false;
                        }
                        this.f6665b.g0(this.a);
                        if (z2) {
                            g gVar2 = g.this;
                            if (gVar2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                            }
                            gVar2.notifyAll();
                        }
                        jJ0 = 0;
                    }
                    q qVar2 = q.a;
                }
                if (jJ0 > 0) {
                    l(jJ0);
                }
            }
        }

        @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long jJ0;
            synchronized (g.this) {
                this.d = true;
                jJ0 = this.f6665b.J0();
                this.f6665b.a();
                g gVar = g.this;
                if (gVar == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
                gVar.notifyAll();
                q qVar = q.a;
            }
            if (jJ0 > 0) {
                l(jJ0);
            }
            g.this.b();
        }

        public final void f(boolean z) {
            this.f = z;
        }

        public final void g(w wVar) {
            this.c = wVar;
        }

        @Override // f2.c0
        public d0 j() {
            return g.this.m();
        }

        @Override // f2.c0
        public long u0(f2.f fVar, long j) throws IOException {
            IOException iOExceptionI;
            long jU0;
            boolean z;
            kotlin.u.d.l.e(fVar, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            }
            do {
                iOExceptionI = null;
                synchronized (g.this) {
                    g.this.m().r();
                    try {
                        if (g.this.h() != null && (iOExceptionI = g.this.i()) == null) {
                            ErrorCode errorCodeH = g.this.h();
                            kotlin.u.d.l.c(errorCodeH);
                            iOExceptionI = new StreamResetException(errorCodeH);
                        }
                        if (this.d) {
                            throw new IOException("stream closed");
                        }
                        if (this.f6665b.J0() > 0) {
                            jU0 = this.f6665b.u0(fVar, Math.min(j, this.f6665b.J0()));
                            g gVar = g.this;
                            gVar.A(gVar.l() + jU0);
                            long jL = g.this.l() - g.this.k();
                            if (iOExceptionI == null && jL >= g.this.g().i0().c() / 2) {
                                g.this.g().b1(g.this.j(), jL);
                                g.this.z(g.this.l());
                            }
                        } else {
                            if (this.f || iOExceptionI != null) {
                                jU0 = -1;
                            } else {
                                g.this.D();
                                jU0 = -1;
                                z = true;
                            }
                            g.this.m().y();
                            q qVar = q.a;
                        }
                        z = false;
                        g.this.m().y();
                        q qVar2 = q.a;
                    } catch (Throwable th) {
                        g.this.m().y();
                        throw th;
                    }
                    throw th;
                }
            } while (z);
            if (jU0 != -1) {
                l(jU0);
                return jU0;
            }
            if (iOExceptionI == null) {
                return -1L;
            }
            kotlin.u.d.l.c(iOExceptionI);
            throw iOExceptionI;
        }
    }

    /* JADX INFO: compiled from: Http2Stream.kt */
    public final class c extends f2.d {
        public c() {
        }

        @Override // f2.d
        protected IOException t(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // f2.d
        protected void x() {
            g.this.f(ErrorCode.CANCEL);
            g.this.g().P0();
        }

        public final void y() throws IOException {
            if (s()) {
                throw t(null);
            }
        }
    }

    public g(int i, d dVar, boolean z, boolean z2, w wVar) {
        kotlin.u.d.l.e(dVar, "connection");
        this.m = i;
        this.n = dVar;
        this.d = dVar.j0().c();
        this.f6662e = new ArrayDeque<>();
        this.g = new b(this.n.i0().c(), z2);
        this.h = new a(z);
        this.i = new c();
        this.j = new c();
        if (wVar == null) {
            if (!t()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else {
            if (!(!t())) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
            }
            this.f6662e.add(wVar);
        }
    }

    private final boolean e(ErrorCode errorCode, IOException iOException) {
        if (okhttp3.k0.c.g && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            if (this.k != null) {
                return false;
            }
            if (this.g.b() && this.h.c()) {
                return false;
            }
            this.k = errorCode;
            this.l = iOException;
            notifyAll();
            q qVar = q.a;
            this.n.O0(this.m);
            return true;
        }
    }

    public final void A(long j) {
        this.a = j;
    }

    public final void B(long j) {
        this.c = j;
    }

    public final synchronized w C() throws IOException {
        w wVarRemoveFirst;
        this.i.r();
        while (this.f6662e.isEmpty() && this.k == null) {
            try {
                D();
            } catch (Throwable th) {
                this.i.y();
                throw th;
            }
        }
        this.i.y();
        if (!(!this.f6662e.isEmpty())) {
            IOException iOException = this.l;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.k;
            kotlin.u.d.l.c(errorCode);
            throw new StreamResetException(errorCode);
        }
        wVarRemoveFirst = this.f6662e.removeFirst();
        kotlin.u.d.l.d(wVarRemoveFirst, "headersQueue.removeFirst()");
        return wVarRemoveFirst;
    }

    public final void D() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final d0 E() {
        return this.j;
    }

    public final void a(long j) {
        this.d += j;
        if (j > 0) {
            notifyAll();
        }
    }

    public final void b() throws IOException {
        boolean z;
        boolean zU;
        if (okhttp3.k0.c.g && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            z = !this.g.b() && this.g.a() && (this.h.c() || this.h.b());
            zU = u();
            q qVar = q.a;
        }
        if (z) {
            d(ErrorCode.CANCEL, null);
        } else {
            if (zU) {
                return;
            }
            this.n.O0(this.m);
        }
    }

    public final void c() throws IOException {
        if (this.h.b()) {
            throw new IOException("stream closed");
        }
        if (this.h.c()) {
            throw new IOException("stream finished");
        }
        if (this.k != null) {
            IOException iOException = this.l;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.k;
            kotlin.u.d.l.c(errorCode);
            throw new StreamResetException(errorCode);
        }
    }

    public final void d(ErrorCode errorCode, IOException iOException) throws IOException {
        kotlin.u.d.l.e(errorCode, "rstStatusCode");
        if (e(errorCode, iOException)) {
            this.n.Z0(this.m, errorCode);
        }
    }

    public final void f(ErrorCode errorCode) {
        kotlin.u.d.l.e(errorCode, "errorCode");
        if (e(errorCode, null)) {
            this.n.a1(this.m, errorCode);
        }
    }

    public final d g() {
        return this.n;
    }

    public final synchronized ErrorCode h() {
        return this.k;
    }

    public final IOException i() {
        return this.l;
    }

    public final int j() {
        return this.m;
    }

    public final long k() {
        return this.f6661b;
    }

    public final long l() {
        return this.a;
    }

    public final c m() {
        return this.i;
    }

    public final a0 n() {
        synchronized (this) {
            if (!(this.f || t())) {
                throw new IllegalStateException("reply before requesting the sink".toString());
            }
            q qVar = q.a;
        }
        return this.h;
    }

    public final a o() {
        return this.h;
    }

    public final b p() {
        return this.g;
    }

    public final long q() {
        return this.d;
    }

    public final long r() {
        return this.c;
    }

    public final c s() {
        return this.j;
    }

    public final boolean t() {
        return this.n.N() == ((this.m & 1) == 1);
    }

    public final synchronized boolean u() {
        if (this.k != null) {
            return false;
        }
        return ((this.g.b() || this.g.a()) && (this.h.c() || this.h.b()) && this.f) ? false : true;
    }

    public final d0 v() {
        return this.i;
    }

    public final void w(f2.h hVar, int i) throws IOException {
        kotlin.u.d.l.e(hVar, "source");
        if (!okhttp3.k0.c.g || !Thread.holdsLock(this)) {
            this.g.c(hVar, i);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final void x(w wVar, boolean z) {
        boolean zU;
        kotlin.u.d.l.e(wVar, "headers");
        if (okhttp3.k0.c.g && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            if (this.f && z) {
                this.g.g(wVar);
            } else {
                this.f = true;
                this.f6662e.add(wVar);
            }
            if (z) {
                this.g.f(true);
            }
            zU = u();
            notifyAll();
            q qVar = q.a;
        }
        if (zU) {
            return;
        }
        this.n.O0(this.m);
    }

    public final synchronized void y(ErrorCode errorCode) {
        kotlin.u.d.l.e(errorCode, "errorCode");
        if (this.k == null) {
            this.k = errorCode;
            notifyAll();
        }
    }

    public final void z(long j) {
        this.f6661b = j;
    }
}
