package okhttp3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: OkHttpClient.kt */
/* JADX INFO: loaded from: classes4.dex */
public class c0 implements Cloneable, f.a {
    private final int A;
    private final int B;
    private final long C;
    private final okhttp3.internal.connection.i S;
    private final r a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f6565b;
    private final List<y> c;
    private final List<y> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u.b f6566e;
    private final boolean f;
    private final c g;
    private final boolean h;
    private final boolean i;
    private final p j;
    private final d k;
    private final t l;
    private final Proxy m;
    private final ProxySelector n;
    private final c o;
    private final SocketFactory p;
    private final SSLSocketFactory q;
    private final X509TrustManager r;
    private final List<m> s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List<Protocol> f6567t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final HostnameVerifier f6568u;
    private final h v;
    private final okhttp3.k0.l.c w;
    private final int x;
    private final int y;
    private final int z;
    public static final b V = new b(null);
    private static final List<Protocol> T = okhttp3.k0.c.t(Protocol.HTTP_2, Protocol.HTTP_1_1);
    private static final List<m> U = okhttp3.k0.c.t(m.g, m.i);

    /* JADX INFO: compiled from: OkHttpClient.kt */
    public static final class b {
        private b() {
        }

        public final List<m> a() {
            return c0.U;
        }

        public final List<Protocol> b() {
            return c0.T;
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }
    }

    public c0(a aVar) {
        ProxySelector proxySelectorH;
        kotlin.u.d.l.e(aVar, "builder");
        this.a = aVar.u();
        this.f6565b = aVar.r();
        this.c = okhttp3.k0.c.Q(aVar.A());
        this.d = okhttp3.k0.c.Q(aVar.C());
        this.f6566e = aVar.w();
        this.f = aVar.J();
        this.g = aVar.l();
        this.h = aVar.x();
        this.i = aVar.y();
        this.j = aVar.t();
        this.k = aVar.m();
        this.l = aVar.v();
        this.m = aVar.F();
        if (aVar.F() != null) {
            proxySelectorH = okhttp3.k0.k.a.a;
        } else {
            proxySelectorH = aVar.H();
            proxySelectorH = proxySelectorH == null ? ProxySelector.getDefault() : proxySelectorH;
            if (proxySelectorH == null) {
                proxySelectorH = okhttp3.k0.k.a.a;
            }
        }
        this.n = proxySelectorH;
        this.o = aVar.G();
        this.p = aVar.L();
        this.s = aVar.s();
        this.f6567t = aVar.E();
        this.f6568u = aVar.z();
        this.x = aVar.n();
        this.y = aVar.q();
        this.z = aVar.I();
        this.A = aVar.N();
        this.B = aVar.D();
        this.C = aVar.B();
        okhttp3.internal.connection.i iVarK = aVar.K();
        this.S = iVarK == null ? new okhttp3.internal.connection.i() : iVarK;
        List<m> list = this.s;
        boolean z = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((m) it.next()).f()) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            this.q = null;
            this.w = null;
            this.r = null;
            this.v = h.c;
        } else if (aVar.M() != null) {
            this.q = aVar.M();
            okhttp3.k0.l.c cVarO = aVar.o();
            kotlin.u.d.l.c(cVarO);
            this.w = cVarO;
            X509TrustManager x509TrustManagerO = aVar.O();
            kotlin.u.d.l.c(x509TrustManagerO);
            this.r = x509TrustManagerO;
            h hVarP = aVar.p();
            okhttp3.k0.l.c cVar = this.w;
            kotlin.u.d.l.c(cVar);
            this.v = hVarP.e(cVar);
        } else {
            this.r = okhttp3.k0.j.h.c.g().p();
            okhttp3.k0.j.h hVarG = okhttp3.k0.j.h.c.g();
            X509TrustManager x509TrustManager = this.r;
            kotlin.u.d.l.c(x509TrustManager);
            this.q = hVarG.o(x509TrustManager);
            okhttp3.k0.l.c.a aVar2 = okhttp3.k0.l.c.a;
            X509TrustManager x509TrustManager2 = this.r;
            kotlin.u.d.l.c(x509TrustManager2);
            this.w = aVar2.a(x509TrustManager2);
            h hVarP2 = aVar.p();
            okhttp3.k0.l.c cVar2 = this.w;
            kotlin.u.d.l.c(cVar2);
            this.v = hVarP2.e(cVar2);
        }
        N();
    }

    private final void N() {
        boolean z;
        List<y> list = this.c;
        if (list == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        }
        if (!(!list.contains(null))) {
            throw new IllegalStateException(("Null interceptor: " + this.c).toString());
        }
        List<y> list2 = this.d;
        if (list2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        }
        if (!(!list2.contains(null))) {
            throw new IllegalStateException(("Null network interceptor: " + this.d).toString());
        }
        List<m> list3 = this.s;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator<T> it = list3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                } else if (((m) it.next()).f()) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        if (!z) {
            if (this.q == null) {
                throw new IllegalStateException("sslSocketFactory == null".toString());
            }
            if (this.w == null) {
                throw new IllegalStateException("certificateChainCleaner == null".toString());
            }
            if (this.r == null) {
                throw new IllegalStateException("x509TrustManager == null".toString());
            }
            return;
        }
        if (!(this.q == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.w == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(this.r == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!kotlin.u.d.l.a(this.v, h.c)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final int A() {
        return this.B;
    }

    public final List<Protocol> B() {
        return this.f6567t;
    }

    public final Proxy C() {
        return this.m;
    }

    public final c D() {
        return this.o;
    }

    public final ProxySelector E() {
        return this.n;
    }

    public final int I() {
        return this.z;
    }

    public final boolean J() {
        return this.f;
    }

    public final SocketFactory K() {
        return this.p;
    }

    public final SSLSocketFactory M() {
        SSLSocketFactory sSLSocketFactory = this.q;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    public final int O() {
        return this.A;
    }

    public final X509TrustManager P() {
        return this.r;
    }

    @Override // okhttp3.f.a
    public f a(d0 d0Var) {
        kotlin.u.d.l.e(d0Var, "request");
        return new okhttp3.internal.connection.e(this, d0Var, false);
    }

    public Object clone() {
        return super.clone();
    }

    public final c e() {
        return this.g;
    }

    public final d f() {
        return this.k;
    }

    public final int g() {
        return this.x;
    }

    public final okhttp3.k0.l.c h() {
        return this.w;
    }

    public final h i() {
        return this.v;
    }

    public final int j() {
        return this.y;
    }

    public final l k() {
        return this.f6565b;
    }

    public final List<m> l() {
        return this.s;
    }

    public final p m() {
        return this.j;
    }

    public final r n() {
        return this.a;
    }

    public final t o() {
        return this.l;
    }

    public final u.b p() {
        return this.f6566e;
    }

    public final boolean q() {
        return this.h;
    }

    public final boolean r() {
        return this.i;
    }

    public final okhttp3.internal.connection.i s() {
        return this.S;
    }

    public final HostnameVerifier t() {
        return this.f6568u;
    }

    public final List<y> u() {
        return this.c;
    }

    public final long v() {
        return this.C;
    }

    public final List<y> x() {
        return this.d;
    }

    public a y() {
        return new a(this);
    }

    public i0 z(d0 d0Var, j0 j0Var) {
        kotlin.u.d.l.e(d0Var, "request");
        kotlin.u.d.l.e(j0Var, "listener");
        okhttp3.k0.m.d dVar = new okhttp3.k0.m.d(okhttp3.k0.f.e.h, d0Var, j0Var, new Random(), this.B, null, this.C);
        dVar.p(this);
        return dVar;
    }

    /* JADX INFO: compiled from: OkHttpClient.kt */
    public static final class a {
        private int A;
        private int B;
        private long C;
        private okhttp3.internal.connection.i D;
        private r a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l f6569b;
        private final List<y> c;
        private final List<y> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private u.b f6570e;
        private boolean f;
        private c g;
        private boolean h;
        private boolean i;
        private p j;
        private d k;
        private t l;
        private Proxy m;
        private ProxySelector n;
        private c o;
        private SocketFactory p;
        private SSLSocketFactory q;
        private X509TrustManager r;
        private List<m> s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private List<? extends Protocol> f6571t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private HostnameVerifier f6572u;
        private h v;
        private okhttp3.k0.l.c w;
        private int x;
        private int y;
        private int z;

        public a() {
            this.a = new r();
            this.f6569b = new l();
            this.c = new ArrayList();
            this.d = new ArrayList();
            this.f6570e = okhttp3.k0.c.e(u.a);
            this.f = true;
            this.g = c.a;
            this.h = true;
            this.i = true;
            this.j = p.a;
            this.l = t.a;
            this.o = c.a;
            SocketFactory socketFactory = SocketFactory.getDefault();
            kotlin.u.d.l.d(socketFactory, "SocketFactory.getDefault()");
            this.p = socketFactory;
            this.s = c0.V.a();
            this.f6571t = c0.V.b();
            this.f6572u = okhttp3.k0.l.d.a;
            this.v = h.c;
            this.y = 10000;
            this.z = 10000;
            this.A = 10000;
            this.C = 1024L;
        }

        public final List<y> A() {
            return this.c;
        }

        public final long B() {
            return this.C;
        }

        public final List<y> C() {
            return this.d;
        }

        public final int D() {
            return this.B;
        }

        public final List<Protocol> E() {
            return this.f6571t;
        }

        public final Proxy F() {
            return this.m;
        }

        public final c G() {
            return this.o;
        }

        public final ProxySelector H() {
            return this.n;
        }

        public final int I() {
            return this.z;
        }

        public final boolean J() {
            return this.f;
        }

        public final okhttp3.internal.connection.i K() {
            return this.D;
        }

        public final SocketFactory L() {
            return this.p;
        }

        public final SSLSocketFactory M() {
            return this.q;
        }

        public final int N() {
            return this.A;
        }

        public final X509TrustManager O() {
            return this.r;
        }

        public final a P(HostnameVerifier hostnameVerifier) {
            kotlin.u.d.l.e(hostnameVerifier, "hostnameVerifier");
            if (!kotlin.u.d.l.a(hostnameVerifier, this.f6572u)) {
                this.D = null;
            }
            this.f6572u = hostnameVerifier;
            return this;
        }

        public final a Q(long j, TimeUnit timeUnit) {
            kotlin.u.d.l.e(timeUnit, "unit");
            this.B = okhttp3.k0.c.h("interval", j, timeUnit);
            return this;
        }

        public final a R(List<? extends Protocol> list) {
            kotlin.u.d.l.e(list, "protocols");
            List listC0 = kotlin.collections.w.c0(list);
            if (!(listC0.contains(Protocol.H2_PRIOR_KNOWLEDGE) || listC0.contains(Protocol.HTTP_1_1))) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + listC0).toString());
            }
            if (!(!listC0.contains(Protocol.H2_PRIOR_KNOWLEDGE) || listC0.size() <= 1)) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + listC0).toString());
            }
            if (!(!listC0.contains(Protocol.HTTP_1_0))) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + listC0).toString());
            }
            if (listC0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Protocol?>");
            }
            if (!(!listC0.contains(null))) {
                throw new IllegalArgumentException("protocols must not contain null".toString());
            }
            listC0.remove(Protocol.SPDY_3);
            if (!kotlin.u.d.l.a(listC0, this.f6571t)) {
                this.D = null;
            }
            List<? extends Protocol> listUnmodifiableList = Collections.unmodifiableList(listC0);
            kotlin.u.d.l.d(listUnmodifiableList, "Collections.unmodifiableList(protocolsCopy)");
            this.f6571t = listUnmodifiableList;
            return this;
        }

        public final a S(Proxy proxy) {
            if (!kotlin.u.d.l.a(proxy, this.m)) {
                this.D = null;
            }
            this.m = proxy;
            return this;
        }

        public final a T(long j, TimeUnit timeUnit) {
            kotlin.u.d.l.e(timeUnit, "unit");
            this.z = okhttp3.k0.c.h("timeout", j, timeUnit);
            return this;
        }

        public final a U(boolean z) {
            this.f = z;
            return this;
        }

        public final a V(SocketFactory socketFactory) {
            kotlin.u.d.l.e(socketFactory, "socketFactory");
            if (!(!(socketFactory instanceof SSLSocketFactory))) {
                throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory".toString());
            }
            if (!kotlin.u.d.l.a(socketFactory, this.p)) {
                this.D = null;
            }
            this.p = socketFactory;
            return this;
        }

        public final a W(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            kotlin.u.d.l.e(sSLSocketFactory, "sslSocketFactory");
            kotlin.u.d.l.e(x509TrustManager, "trustManager");
            if ((!kotlin.u.d.l.a(sSLSocketFactory, this.q)) || (!kotlin.u.d.l.a(x509TrustManager, this.r))) {
                this.D = null;
            }
            this.q = sSLSocketFactory;
            this.w = okhttp3.k0.l.c.a.a(x509TrustManager);
            this.r = x509TrustManager;
            return this;
        }

        public final a X(long j, TimeUnit timeUnit) {
            kotlin.u.d.l.e(timeUnit, "unit");
            this.A = okhttp3.k0.c.h("timeout", j, timeUnit);
            return this;
        }

        public final a a(y yVar) {
            kotlin.u.d.l.e(yVar, "interceptor");
            this.c.add(yVar);
            return this;
        }

        public final a b(y yVar) {
            kotlin.u.d.l.e(yVar, "interceptor");
            this.d.add(yVar);
            return this;
        }

        public final c0 c() {
            return new c0(this);
        }

        public final a d(d dVar) {
            this.k = dVar;
            return this;
        }

        public final a e(long j, TimeUnit timeUnit) {
            kotlin.u.d.l.e(timeUnit, "unit");
            this.y = okhttp3.k0.c.h("timeout", j, timeUnit);
            return this;
        }

        public final a f(l lVar) {
            kotlin.u.d.l.e(lVar, "connectionPool");
            this.f6569b = lVar;
            return this;
        }

        public final a g(List<m> list) {
            kotlin.u.d.l.e(list, "connectionSpecs");
            if (!kotlin.u.d.l.a(list, this.s)) {
                this.D = null;
            }
            this.s = okhttp3.k0.c.Q(list);
            return this;
        }

        public final a h(p pVar) {
            kotlin.u.d.l.e(pVar, "cookieJar");
            this.j = pVar;
            return this;
        }

        public final a i(u uVar) {
            kotlin.u.d.l.e(uVar, "eventListener");
            this.f6570e = okhttp3.k0.c.e(uVar);
            return this;
        }

        public final a j(boolean z) {
            this.h = z;
            return this;
        }

        public final a k(boolean z) {
            this.i = z;
            return this;
        }

        public final c l() {
            return this.g;
        }

        public final d m() {
            return this.k;
        }

        public final int n() {
            return this.x;
        }

        public final okhttp3.k0.l.c o() {
            return this.w;
        }

        public final h p() {
            return this.v;
        }

        public final int q() {
            return this.y;
        }

        public final l r() {
            return this.f6569b;
        }

        public final List<m> s() {
            return this.s;
        }

        public final p t() {
            return this.j;
        }

        public final r u() {
            return this.a;
        }

        public final t v() {
            return this.l;
        }

        public final u.b w() {
            return this.f6570e;
        }

        public final boolean x() {
            return this.h;
        }

        public final boolean y() {
            return this.i;
        }

        public final HostnameVerifier z() {
            return this.f6572u;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(c0 c0Var) {
            this();
            kotlin.u.d.l.e(c0Var, "okHttpClient");
            this.a = c0Var.n();
            this.f6569b = c0Var.k();
            kotlin.collections.t.u(this.c, c0Var.u());
            kotlin.collections.t.u(this.d, c0Var.x());
            this.f6570e = c0Var.p();
            this.f = c0Var.J();
            this.g = c0Var.e();
            this.h = c0Var.q();
            this.i = c0Var.r();
            this.j = c0Var.m();
            this.k = c0Var.f();
            this.l = c0Var.o();
            this.m = c0Var.C();
            this.n = c0Var.E();
            this.o = c0Var.D();
            this.p = c0Var.K();
            this.q = c0Var.q;
            this.r = c0Var.P();
            this.s = c0Var.l();
            this.f6571t = c0Var.B();
            this.f6572u = c0Var.t();
            this.v = c0Var.i();
            this.w = c0Var.h();
            this.x = c0Var.g();
            this.y = c0Var.j();
            this.z = c0Var.I();
            this.A = c0Var.O();
            this.B = c0Var.A();
            this.C = c0Var.v();
            this.D = c0Var.s();
        }
    }

    public c0() {
        this(new a());
    }
}
