package okhttp3.internal.connection;

import f2.a0;
import f2.c0;
import f2.k;
import f2.q;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketException;
import kotlin.u.d.l;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.u;

/* JADX INFO: compiled from: Exchange.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f6606b;
    private final e c;
    private final u d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f6607e;
    private final okhttp3.k0.g.d f;

    /* JADX INFO: compiled from: Exchange.kt */
    private final class a extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6608b;
        private long c;
        private boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f6609e;
        final /* synthetic */ c f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, a0 a0Var, long j) {
            super(a0Var);
            l.e(a0Var, "delegate");
            this.f = cVar;
            this.f6609e = j;
        }

        private final <E extends IOException> E a(E e2) {
            if (this.f6608b) {
                return e2;
            }
            this.f6608b = true;
            return (E) this.f.a(this.c, false, true, e2);
        }

        @Override // f2.k, f2.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.d) {
                return;
            }
            this.d = true;
            long j = this.f6609e;
            if (j != -1 && this.c != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e2) {
                throw a(e2);
            }
        }

        @Override // f2.k, f2.a0
        public void e0(f2.f fVar, long j) throws IOException {
            l.e(fVar, "source");
            if (!(!this.d)) {
                throw new IllegalStateException("closed".toString());
            }
            long j2 = this.f6609e;
            if (j2 == -1 || this.c + j <= j2) {
                try {
                    super.e0(fVar, j);
                    this.c += j;
                    return;
                } catch (IOException e2) {
                    throw a(e2);
                }
            }
            throw new ProtocolException("expected " + this.f6609e + " bytes but received " + (this.c + j));
        }

        @Override // f2.k, f2.a0, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e2) {
                throw a(e2);
            }
        }
    }

    /* JADX INFO: compiled from: Exchange.kt */
    public final class b extends f2.l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f6610b;
        private boolean c;
        private boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f6611e;
        private final long f;
        final /* synthetic */ c g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar, c0 c0Var, long j) {
            super(c0Var);
            l.e(c0Var, "delegate");
            this.g = cVar;
            this.f = j;
            this.c = true;
            if (j == 0) {
                b(null);
            }
        }

        public final <E extends IOException> E b(E e2) {
            if (this.d) {
                return e2;
            }
            this.d = true;
            if (e2 == null && this.c) {
                this.c = false;
                this.g.i().w(this.g.g());
            }
            return (E) this.g.a(this.f6610b, true, false, e2);
        }

        @Override // f2.l, f2.c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f6611e) {
                return;
            }
            this.f6611e = true;
            try {
                super.close();
                b(null);
            } catch (IOException e2) {
                throw b(e2);
            }
        }

        @Override // f2.l, f2.c0
        public long u0(f2.f fVar, long j) throws IOException {
            l.e(fVar, "sink");
            if (!(!this.f6611e)) {
                throw new IllegalStateException("closed".toString());
            }
            try {
                long jU0 = a().u0(fVar, j);
                if (this.c) {
                    this.c = false;
                    this.g.i().w(this.g.g());
                }
                if (jU0 == -1) {
                    b(null);
                    return -1L;
                }
                long j2 = this.f6610b + jU0;
                if (this.f != -1 && j2 > this.f) {
                    throw new ProtocolException("expected " + this.f + " bytes but received " + j2);
                }
                this.f6610b = j2;
                if (j2 == this.f) {
                    b(null);
                }
                return jU0;
            } catch (IOException e2) {
                throw b(e2);
            }
        }
    }

    public c(e eVar, u uVar, d dVar, okhttp3.k0.g.d dVar2) {
        l.e(eVar, "call");
        l.e(uVar, "eventListener");
        l.e(dVar, "finder");
        l.e(dVar2, "codec");
        this.c = eVar;
        this.d = uVar;
        this.f6607e = dVar;
        this.f = dVar2;
        this.f6606b = dVar2.e();
    }

    private final void t(IOException iOException) {
        this.f6607e.h(iOException);
        this.f.e().H(this.c, iOException);
    }

    public final <E extends IOException> E a(long j, boolean z, boolean z2, E e2) {
        if (e2 != null) {
            t(e2);
        }
        if (z2) {
            if (e2 != null) {
                this.d.s(this.c, e2);
            } else {
                this.d.q(this.c, j);
            }
        }
        if (z) {
            if (e2 != null) {
                this.d.x(this.c, e2);
            } else {
                this.d.v(this.c, j);
            }
        }
        return (E) this.c.r(this, z2, z, e2);
    }

    public final void b() {
        this.f.cancel();
    }

    public final a0 c(d0 d0Var, boolean z) throws IOException {
        l.e(d0Var, "request");
        this.a = z;
        e0 e0VarA = d0Var.a();
        l.c(e0VarA);
        long jA = e0VarA.a();
        this.d.r(this.c);
        return new a(this, this.f.h(d0Var, jA), jA);
    }

    public final void d() {
        this.f.cancel();
        this.c.r(this, true, true, null);
    }

    public final void e() throws IOException {
        try {
            this.f.a();
        } catch (IOException e2) {
            this.d.s(this.c, e2);
            t(e2);
            throw e2;
        }
    }

    public final void f() throws IOException {
        try {
            this.f.f();
        } catch (IOException e2) {
            this.d.s(this.c, e2);
            t(e2);
            throw e2;
        }
    }

    public final e g() {
        return this.c;
    }

    public final g h() {
        return this.f6606b;
    }

    public final u i() {
        return this.d;
    }

    public final d j() {
        return this.f6607e;
    }

    public final boolean k() {
        return !l.a(this.f6607e.d().l().h(), this.f6606b.A().a().l().h());
    }

    public final boolean l() {
        return this.a;
    }

    public final okhttp3.k0.m.d.c m() throws SocketException {
        this.c.y();
        return this.f.e().x(this);
    }

    public final void n() {
        this.f.e().z();
    }

    public final void o() {
        this.c.r(this, true, false, null);
    }

    public final g0 p(f0 f0Var) throws IOException {
        l.e(f0Var, "response");
        try {
            String strW = f0.w(f0Var, "Content-Type", null, 2, null);
            long jG = this.f.g(f0Var);
            return new okhttp3.k0.g.h(strW, jG, q.d(new b(this, this.f.c(f0Var), jG)));
        } catch (IOException e2) {
            this.d.x(this.c, e2);
            t(e2);
            throw e2;
        }
    }

    public final f0.a q(boolean z) throws IOException {
        try {
            f0.a aVarD = this.f.d(z);
            if (aVarD != null) {
                aVarD.l(this);
            }
            return aVarD;
        } catch (IOException e2) {
            this.d.x(this.c, e2);
            t(e2);
            throw e2;
        }
    }

    public final void r(f0 f0Var) {
        l.e(f0Var, "response");
        this.d.y(this.c, f0Var);
    }

    public final void s() {
        this.d.z(this.c);
    }

    public final void u() {
        a(-1L, true, true, null);
    }

    public final void v(d0 d0Var) throws IOException {
        l.e(d0Var, "request");
        try {
            this.d.u(this.c);
            this.f.b(d0Var);
            this.d.t(this.c, d0Var);
        } catch (IOException e2) {
            this.d.s(this.c, e2);
            t(e2);
            throw e2;
        }
    }
}
