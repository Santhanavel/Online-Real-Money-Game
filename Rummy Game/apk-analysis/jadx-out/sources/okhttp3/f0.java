package okhttp3;

import java.io.Closeable;
import java.util.List;

/* JADX INFO: compiled from: Response.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements Closeable {
    private e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f6594b;
    private final Protocol c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6595e;
    private final v f;
    private final w g;
    private final g0 h;
    private final f0 i;
    private final f0 j;
    private final f0 k;
    private final long l;
    private final long m;
    private final okhttp3.internal.connection.c n;

    public f0(d0 d0Var, Protocol protocol, String str, int i, v vVar, w wVar, g0 g0Var, f0 f0Var, f0 f0Var2, f0 f0Var3, long j, long j2, okhttp3.internal.connection.c cVar) {
        kotlin.u.d.l.e(d0Var, "request");
        kotlin.u.d.l.e(protocol, "protocol");
        kotlin.u.d.l.e(str, "message");
        kotlin.u.d.l.e(wVar, "headers");
        this.f6594b = d0Var;
        this.c = protocol;
        this.d = str;
        this.f6595e = i;
        this.f = vVar;
        this.g = wVar;
        this.h = g0Var;
        this.i = f0Var;
        this.j = f0Var2;
        this.k = f0Var3;
        this.l = j;
        this.m = j2;
        this.n = cVar;
    }

    public static /* synthetic */ String w(f0 f0Var, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return f0Var.s(str, str2);
    }

    public final f0 D() {
        return this.i;
    }

    public final a E() {
        return new a(this);
    }

    public final f0 F() {
        return this.k;
    }

    public final Protocol G() {
        return this.c;
    }

    public final long H() {
        return this.m;
    }

    public final d0 J() {
        return this.f6594b;
    }

    public final long L() {
        return this.l;
    }

    public final g0 a() {
        return this.h;
    }

    public final e b() {
        e eVar = this.a;
        if (eVar != null) {
            return eVar;
        }
        e eVarB = e.n.b(this.g);
        this.a = eVarB;
        return eVarB;
    }

    public final f0 c() {
        return this.j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        g0 g0Var = this.h;
        if (g0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
        }
        g0Var.close();
    }

    public final List<i> f() {
        String str;
        w wVar = this.g;
        int i = this.f6595e;
        if (i == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i != 407) {
                return kotlin.collections.o.i();
            }
            str = "Proxy-Authenticate";
        }
        return okhttp3.k0.g.e.a(wVar, str);
    }

    public final int g() {
        return this.f6595e;
    }

    public final okhttp3.internal.connection.c l() {
        return this.n;
    }

    public final v m() {
        return this.f;
    }

    public final String p(String str) {
        return w(this, str, null, 2, null);
    }

    public final String s(String str, String str2) {
        kotlin.u.d.l.e(str, "name");
        String strA = this.g.a(str);
        return strA != null ? strA : str2;
    }

    public String toString() {
        return "Response{protocol=" + this.c + ", code=" + this.f6595e + ", message=" + this.d + ", url=" + this.f6594b.l() + '}';
    }

    public final w x() {
        return this.g;
    }

    public final boolean y() {
        int i = this.f6595e;
        return 200 <= i && 299 >= i;
    }

    public final String z() {
        return this.d;
    }

    /* JADX INFO: compiled from: Response.kt */
    public static class a {
        private d0 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Protocol f6596b;
        private int c;
        private String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private v f6597e;
        private w.a f;
        private g0 g;
        private f0 h;
        private f0 i;
        private f0 j;
        private long k;
        private long l;
        private okhttp3.internal.connection.c m;

        public a() {
            this.c = -1;
            this.f = new w.a();
        }

        private final void e(f0 f0Var) {
            if (f0Var != null) {
                if (!(f0Var.a() == null)) {
                    throw new IllegalArgumentException("priorResponse.body != null".toString());
                }
            }
        }

        private final void f(String str, f0 f0Var) {
            if (f0Var != null) {
                if (!(f0Var.a() == null)) {
                    throw new IllegalArgumentException((str + ".body != null").toString());
                }
                if (!(f0Var.D() == null)) {
                    throw new IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                if (!(f0Var.c() == null)) {
                    throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                if (f0Var.F() == null) {
                    return;
                }
                throw new IllegalArgumentException((str + ".priorResponse != null").toString());
            }
        }

        public a a(String str, String str2) {
            kotlin.u.d.l.e(str, "name");
            kotlin.u.d.l.e(str2, "value");
            this.f.a(str, str2);
            return this;
        }

        public a b(g0 g0Var) {
            this.g = g0Var;
            return this;
        }

        public f0 c() {
            if (!(this.c >= 0)) {
                throw new IllegalStateException(("code < 0: " + this.c).toString());
            }
            d0 d0Var = this.a;
            if (d0Var == null) {
                throw new IllegalStateException("request == null".toString());
            }
            Protocol protocol = this.f6596b;
            if (protocol == null) {
                throw new IllegalStateException("protocol == null".toString());
            }
            String str = this.d;
            if (str != null) {
                return new f0(d0Var, protocol, str, this.c, this.f6597e, this.f.d(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
            }
            throw new IllegalStateException("message == null".toString());
        }

        public a d(f0 f0Var) {
            f("cacheResponse", f0Var);
            this.i = f0Var;
            return this;
        }

        public a g(int i) {
            this.c = i;
            return this;
        }

        public final int h() {
            return this.c;
        }

        public a i(v vVar) {
            this.f6597e = vVar;
            return this;
        }

        public a j(String str, String str2) {
            kotlin.u.d.l.e(str, "name");
            kotlin.u.d.l.e(str2, "value");
            this.f.h(str, str2);
            return this;
        }

        public a k(w wVar) {
            kotlin.u.d.l.e(wVar, "headers");
            this.f = wVar.d();
            return this;
        }

        public final void l(okhttp3.internal.connection.c cVar) {
            kotlin.u.d.l.e(cVar, "deferredTrailers");
            this.m = cVar;
        }

        public a m(String str) {
            kotlin.u.d.l.e(str, "message");
            this.d = str;
            return this;
        }

        public a n(f0 f0Var) {
            f("networkResponse", f0Var);
            this.h = f0Var;
            return this;
        }

        public a o(f0 f0Var) {
            e(f0Var);
            this.j = f0Var;
            return this;
        }

        public a p(Protocol protocol) {
            kotlin.u.d.l.e(protocol, "protocol");
            this.f6596b = protocol;
            return this;
        }

        public a q(long j) {
            this.l = j;
            return this;
        }

        public a r(d0 d0Var) {
            kotlin.u.d.l.e(d0Var, "request");
            this.a = d0Var;
            return this;
        }

        public a s(long j) {
            this.k = j;
            return this;
        }

        public a(f0 f0Var) {
            kotlin.u.d.l.e(f0Var, "response");
            this.c = -1;
            this.a = f0Var.J();
            this.f6596b = f0Var.G();
            this.c = f0Var.g();
            this.d = f0Var.z();
            this.f6597e = f0Var.m();
            this.f = f0Var.x().d();
            this.g = f0Var.a();
            this.h = f0Var.D();
            this.i = f0Var.c();
            this.j = f0Var.F();
            this.k = f0Var.L();
            this.l = f0Var.H();
            this.m = f0Var.l();
        }
    }
}
