package okhttp3.k0.h;

import f2.a0;
import f2.d0;
import f2.h;
import f2.m;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.text.p;
import kotlin.text.q;
import kotlin.u.d.l;
import okhttp3.c0;
import okhttp3.f0;
import okhttp3.internal.connection.g;
import okhttp3.k0.g.i;
import okhttp3.k0.g.k;
import okhttp3.w;
import okhttp3.x;

/* JADX INFO: compiled from: Http1ExchangeCodec.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements okhttp3.k0.g.d {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final okhttp3.k0.h.a f6710b;
    private w c;
    private final c0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f6711e;
    private final h f;
    private final f2.g g;

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    private abstract class a implements f2.c0 {
        private final m a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6712b;

        public a() {
            this.a = new m(b.this.f.j());
        }

        protected final boolean a() {
            return this.f6712b;
        }

        public final void b() {
            if (b.this.a == 6) {
                return;
            }
            if (b.this.a == 5) {
                b.this.r(this.a);
                b.this.a = 6;
            } else {
                throw new IllegalStateException("state: " + b.this.a);
            }
        }

        protected final void c(boolean z) {
            this.f6712b = z;
        }

        @Override // f2.c0
        public d0 j() {
            return this.a;
        }

        @Override // f2.c0
        public long u0(f2.f fVar, long j) throws IOException {
            l.e(fVar, "sink");
            try {
                return b.this.f.u0(fVar, j);
            } catch (IOException e2) {
                b.this.e().z();
                b();
                throw e2;
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.k0.h.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    private final class C0408b implements a0 {
        private final m a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6713b;

        public C0408b() {
            this.a = new m(b.this.g.j());
        }

        @Override // f2.a0, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f6713b) {
                return;
            }
            this.f6713b = true;
            b.this.g.X("0\r\n\r\n");
            b.this.r(this.a);
            b.this.a = 3;
        }

        @Override // f2.a0
        public void e0(f2.f fVar, long j) throws IOException {
            l.e(fVar, "source");
            if (!(!this.f6713b)) {
                throw new IllegalStateException("closed".toString());
            }
            if (j == 0) {
                return;
            }
            b.this.g.h0(j);
            b.this.g.X("\r\n");
            b.this.g.e0(fVar, j);
            b.this.g.X("\r\n");
        }

        @Override // f2.a0, java.io.Flushable
        public synchronized void flush() {
            if (this.f6713b) {
                return;
            }
            b.this.g.flush();
        }

        @Override // f2.a0
        public d0 j() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    private final class c extends a {
        private long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f6714e;
        private final x f;
        final /* synthetic */ b g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, x xVar) {
            super();
            l.e(xVar, PaymentConstants.URL);
            this.g = bVar;
            this.f = xVar;
            this.d = -1L;
            this.f6714e = true;
        }

        private final void f() throws IOException {
            if (this.d != -1) {
                this.g.f.n0();
            }
            try {
                this.d = this.g.f.G0();
                String strN0 = this.g.f.n0();
                if (strN0 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String string = q.E0(strN0).toString();
                if (this.d >= 0) {
                    if (!(string.length() > 0) || p.B(string, ";", false, 2, null)) {
                        if (this.d == 0) {
                            this.f6714e = false;
                            b bVar = this.g;
                            bVar.c = bVar.f6710b.a();
                            c0 c0Var = this.g.d;
                            l.c(c0Var);
                            okhttp3.p pVarM = c0Var.m();
                            x xVar = this.f;
                            w wVar = this.g.c;
                            l.c(wVar);
                            okhttp3.k0.g.e.f(pVarM, xVar, wVar);
                            b();
                            return;
                        }
                        return;
                    }
                }
                throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.d + string + '\"');
            } catch (NumberFormatException e2) {
                throw new ProtocolException(e2.getMessage());
            }
        }

        @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.f6714e && !okhttp3.k0.c.p(this, 100, TimeUnit.MILLISECONDS)) {
                this.g.e().z();
                b();
            }
            c(true);
        }

        @Override // okhttp3.k0.h.b.a, f2.c0
        public long u0(f2.f fVar, long j) throws IOException {
            l.e(fVar, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            }
            if (!(true ^ a())) {
                throw new IllegalStateException("closed".toString());
            }
            if (!this.f6714e) {
                return -1L;
            }
            long j2 = this.d;
            if (j2 == 0 || j2 == -1) {
                f();
                if (!this.f6714e) {
                    return -1L;
                }
            }
            long jU0 = super.u0(fVar, Math.min(j, this.d));
            if (jU0 != -1) {
                this.d -= jU0;
                return jU0;
            }
            this.g.e().z();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            b();
            throw protocolException;
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    private final class d extends a {
        private long d;

        public d(long j) {
            super();
            this.d = j;
            if (j == 0) {
                b();
            }
        }

        @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.d != 0 && !okhttp3.k0.c.p(this, 100, TimeUnit.MILLISECONDS)) {
                b.this.e().z();
                b();
            }
            c(true);
        }

        @Override // okhttp3.k0.h.b.a, f2.c0
        public long u0(f2.f fVar, long j) throws IOException {
            l.e(fVar, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            }
            if (!(true ^ a())) {
                throw new IllegalStateException("closed".toString());
            }
            long j2 = this.d;
            if (j2 == 0) {
                return -1L;
            }
            long jU0 = super.u0(fVar, Math.min(j2, j));
            if (jU0 == -1) {
                b.this.e().z();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                b();
                throw protocolException;
            }
            long j3 = this.d - jU0;
            this.d = j3;
            if (j3 == 0) {
                b();
            }
            return jU0;
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    private final class e implements a0 {
        private final m a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6716b;

        public e() {
            this.a = new m(b.this.g.j());
        }

        @Override // f2.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f6716b) {
                return;
            }
            this.f6716b = true;
            b.this.r(this.a);
            b.this.a = 3;
        }

        @Override // f2.a0
        public void e0(f2.f fVar, long j) throws IOException {
            l.e(fVar, "source");
            if (!(!this.f6716b)) {
                throw new IllegalStateException("closed".toString());
            }
            okhttp3.k0.c.i(fVar.J0(), 0L, j);
            b.this.g.e0(fVar, j);
        }

        @Override // f2.a0, java.io.Flushable
        public void flush() throws IOException {
            if (this.f6716b) {
                return;
            }
            b.this.g.flush();
        }

        @Override // f2.a0
        public d0 j() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    private final class f extends a {
        private boolean d;

        public f(b bVar) {
            super();
        }

        @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (!this.d) {
                b();
            }
            c(true);
        }

        @Override // okhttp3.k0.h.b.a, f2.c0
        public long u0(f2.f fVar, long j) throws IOException {
            l.e(fVar, "sink");
            if (!(j >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
            }
            if (!(!a())) {
                throw new IllegalStateException("closed".toString());
            }
            if (this.d) {
                return -1L;
            }
            long jU0 = super.u0(fVar, j);
            if (jU0 != -1) {
                return jU0;
            }
            this.d = true;
            b();
            return -1L;
        }
    }

    public b(c0 c0Var, g gVar, h hVar, f2.g gVar2) {
        l.e(gVar, "connection");
        l.e(hVar, "source");
        l.e(gVar2, "sink");
        this.d = c0Var;
        this.f6711e = gVar;
        this.f = hVar;
        this.g = gVar2;
        this.f6710b = new okhttp3.k0.h.a(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(m mVar) {
        d0 d0VarI = mVar.i();
        mVar.j(d0.d);
        d0VarI.a();
        d0VarI.b();
    }

    private final boolean s(okhttp3.d0 d0Var) {
        return p.o("chunked", d0Var.d("Transfer-Encoding"), true);
    }

    private final boolean t(f0 f0Var) {
        return p.o("chunked", f0.w(f0Var, "Transfer-Encoding", null, 2, null), true);
    }

    private final a0 u() {
        if (this.a == 1) {
            this.a = 2;
            return new C0408b();
        }
        throw new IllegalStateException(("state: " + this.a).toString());
    }

    private final f2.c0 v(x xVar) {
        if (this.a == 4) {
            this.a = 5;
            return new c(this, xVar);
        }
        throw new IllegalStateException(("state: " + this.a).toString());
    }

    private final f2.c0 w(long j) {
        if (this.a == 4) {
            this.a = 5;
            return new d(j);
        }
        throw new IllegalStateException(("state: " + this.a).toString());
    }

    private final a0 x() {
        if (this.a == 1) {
            this.a = 2;
            return new e();
        }
        throw new IllegalStateException(("state: " + this.a).toString());
    }

    private final f2.c0 y() {
        if (this.a == 4) {
            this.a = 5;
            e().z();
            return new f(this);
        }
        throw new IllegalStateException(("state: " + this.a).toString());
    }

    public final void A(w wVar, String str) {
        l.e(wVar, "headers");
        l.e(str, "requestLine");
        if (!(this.a == 0)) {
            throw new IllegalStateException(("state: " + this.a).toString());
        }
        this.g.X(str).X("\r\n");
        int size = wVar.size();
        for (int i = 0; i < size; i++) {
            this.g.X(wVar.b(i)).X(": ").X(wVar.h(i)).X("\r\n");
        }
        this.g.X("\r\n");
        this.a = 1;
    }

    @Override // okhttp3.k0.g.d
    public void a() {
        this.g.flush();
    }

    @Override // okhttp3.k0.g.d
    public void b(okhttp3.d0 d0Var) {
        l.e(d0Var, "request");
        i iVar = i.a;
        Proxy.Type type = e().A().b().type();
        l.d(type, "connection.route().proxy.type()");
        A(d0Var.f(), iVar.a(d0Var, type));
    }

    @Override // okhttp3.k0.g.d
    public f2.c0 c(f0 f0Var) {
        l.e(f0Var, "response");
        if (!okhttp3.k0.g.e.b(f0Var)) {
            return w(0L);
        }
        if (t(f0Var)) {
            return v(f0Var.J().l());
        }
        long jS = okhttp3.k0.c.s(f0Var);
        return jS != -1 ? w(jS) : y();
    }

    @Override // okhttp3.k0.g.d
    public void cancel() {
        e().d();
    }

    @Override // okhttp3.k0.g.d
    public f0.a d(boolean z) {
        int i = this.a;
        boolean z2 = true;
        if (i != 1 && i != 3) {
            z2 = false;
        }
        if (!z2) {
            throw new IllegalStateException(("state: " + this.a).toString());
        }
        try {
            k kVarA = k.d.a(this.f6710b.b());
            f0.a aVar = new f0.a();
            aVar.p(kVarA.a);
            aVar.g(kVarA.f6708b);
            aVar.m(kVarA.c);
            aVar.k(this.f6710b.a());
            if (z && kVarA.f6708b == 100) {
                return null;
            }
            if (kVarA.f6708b == 100) {
                this.a = 3;
                return aVar;
            }
            this.a = 4;
            return aVar;
        } catch (EOFException e2) {
            throw new IOException("unexpected end of stream on " + e().A().a().l().o(), e2);
        }
    }

    @Override // okhttp3.k0.g.d
    public g e() {
        return this.f6711e;
    }

    @Override // okhttp3.k0.g.d
    public void f() throws IOException {
        this.g.flush();
    }

    @Override // okhttp3.k0.g.d
    public long g(f0 f0Var) {
        l.e(f0Var, "response");
        if (!okhttp3.k0.g.e.b(f0Var)) {
            return 0L;
        }
        if (t(f0Var)) {
            return -1L;
        }
        return okhttp3.k0.c.s(f0Var);
    }

    @Override // okhttp3.k0.g.d
    public a0 h(okhttp3.d0 d0Var, long j) throws ProtocolException {
        l.e(d0Var, "request");
        if (d0Var.a() != null && d0Var.a().f()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (s(d0Var)) {
            return u();
        }
        if (j != -1) {
            return x();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    public final void z(f0 f0Var) {
        l.e(f0Var, "response");
        long jS = okhttp3.k0.c.s(f0Var);
        if (jS == -1) {
            return;
        }
        f2.c0 c0VarW = w(jS);
        okhttp3.k0.c.I(c0VarW, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        c0VarW.close();
    }
}
