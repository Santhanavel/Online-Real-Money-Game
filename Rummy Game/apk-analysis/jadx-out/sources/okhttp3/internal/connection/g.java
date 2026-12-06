package okhttp3.internal.connection;

import f2.q;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.collections.p;
import kotlin.u.d.l;
import kotlin.u.d.m;
import okhttp3.Protocol;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.h0;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.k;
import okhttp3.u;
import okhttp3.v;
import okhttp3.x;

/* JADX INFO: compiled from: RealConnection.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends okhttp3.internal.http2.d.AbstractC0403d implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Socket f6617b;
    private Socket c;
    private v d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Protocol f6618e;
    private okhttp3.internal.http2.d f;
    private f2.h g;
    private f2.g h;
    private boolean i;
    private boolean j;
    private int k;
    private int l;
    private int m;
    private int n;
    private final List<Reference<e>> o;
    private long p;
    private final h0 q;

    /* JADX INFO: compiled from: RealConnection.kt */
    static final class a extends m implements kotlin.u.c.a<List<? extends Certificate>> {
        final /* synthetic */ okhttp3.h a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v f6619b;
        final /* synthetic */ okhttp3.a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(okhttp3.h hVar, v vVar, okhttp3.a aVar) {
            super(0);
            this.a = hVar;
            this.f6619b = vVar;
            this.c = aVar;
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Certificate> c() {
            okhttp3.k0.l.c cVarD = this.a.d();
            l.c(cVarD);
            return cVarD.a(this.f6619b.d(), this.c.l().h());
        }
    }

    /* JADX INFO: compiled from: RealConnection.kt */
    static final class b extends m implements kotlin.u.c.a<List<? extends X509Certificate>> {
        b() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<X509Certificate> c() {
            v vVar = g.this.d;
            l.c(vVar);
            List<Certificate> listD = vVar.d();
            ArrayList arrayList = new ArrayList(p.r(listD, 10));
            for (Certificate certificate : listD) {
                if (certificate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: RealConnection.kt */
    public static final class c extends okhttp3.k0.m.d.c {
        final /* synthetic */ okhttp3.internal.connection.c d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(okhttp3.internal.connection.c cVar, f2.h hVar, f2.g gVar, boolean z, f2.h hVar2, f2.g gVar2) {
            super(z, hVar2, gVar2);
            this.d = cVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.d.a(-1L, true, true, null);
        }
    }

    public g(h hVar, h0 h0Var) {
        l.e(hVar, "connectionPool");
        l.e(h0Var, "route");
        this.q = h0Var;
        this.n = 1;
        this.o = new ArrayList();
        this.p = Long.MAX_VALUE;
    }

    private final boolean B(List<h0> list) {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (h0 h0Var : list) {
                if (h0Var.b().type() == Proxy.Type.DIRECT && this.q.b().type() == Proxy.Type.DIRECT && l.a(this.q.d(), h0Var.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void F(int i) throws IOException {
        Socket socket = this.c;
        l.c(socket);
        f2.h hVar = this.g;
        l.c(hVar);
        f2.g gVar = this.h;
        l.c(gVar);
        socket.setSoTimeout(0);
        okhttp3.internal.http2.d.b bVar = new okhttp3.internal.http2.d.b(true, okhttp3.k0.f.e.h);
        bVar.m(socket, this.q.a().l().h(), hVar, gVar);
        bVar.k(this);
        bVar.l(i);
        okhttp3.internal.http2.d dVarA = bVar.a();
        this.f = dVarA;
        this.n = okhttp3.internal.http2.d.S.a().d();
        okhttp3.internal.http2.d.U0(dVarA, false, null, 3, null);
    }

    private final boolean G(x xVar) {
        v vVar;
        if (okhttp3.k0.c.g && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        x xVarL = this.q.a().l();
        if (xVar.m() != xVarL.m()) {
            return false;
        }
        if (l.a(xVar.h(), xVarL.h())) {
            return true;
        }
        if (this.j || (vVar = this.d) == null) {
            return false;
        }
        l.c(vVar);
        return e(xVar, vVar);
    }

    private final boolean e(x xVar, v vVar) {
        List<Certificate> listD = vVar.d();
        if (!listD.isEmpty()) {
            okhttp3.k0.l.d dVar = okhttp3.k0.l.d.a;
            String strH = xVar.h();
            Certificate certificate = listD.get(0);
            if (certificate == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
            }
            if (dVar.c(strH, (X509Certificate) certificate)) {
                return true;
            }
        }
        return false;
    }

    private final void h(int i, int i2, okhttp3.f fVar, u uVar) throws IOException {
        Socket socket;
        int i3;
        Proxy proxyB = this.q.b();
        okhttp3.a aVarA = this.q.a();
        Proxy.Type type = proxyB.type();
        if (type != null && ((i3 = f.a[type.ordinal()]) == 1 || i3 == 2)) {
            socket = aVarA.j().createSocket();
            l.c(socket);
        } else {
            socket = new Socket(proxyB);
        }
        this.f6617b = socket;
        uVar.j(fVar, this.q.d(), proxyB);
        socket.setSoTimeout(i2);
        try {
            okhttp3.k0.j.h.c.g().f(socket, this.q.d(), i);
            try {
                this.g = q.d(q.l(socket));
                this.h = q.c(q.h(socket));
            } catch (NullPointerException e2) {
                if (l.a(e2.getMessage(), "throw with null exception")) {
                    throw new IOException(e2);
                }
            }
        } catch (ConnectException e3) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.q.d());
            connectException.initCause(e3);
            throw connectException;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void i(okhttp3.internal.connection.b bVar) throws Throwable {
        okhttp3.a aVarA = this.q.a();
        SSLSocketFactory sSLSocketFactoryK = aVarA.k();
        SSLSocket sSLSocket = null;
        try {
            l.c(sSLSocketFactoryK);
            Socket socketCreateSocket = sSLSocketFactoryK.createSocket(this.f6617b, aVarA.l().h(), aVarA.l().m(), true);
            if (socketCreateSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                okhttp3.m mVarA = bVar.a(sSLSocket2);
                if (mVarA.h()) {
                    okhttp3.k0.j.h.c.g().e(sSLSocket2, aVarA.l().h(), aVarA.f());
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                v.a aVar = v.f6764e;
                l.d(session, "sslSocketSession");
                v vVarA = aVar.a(session);
                HostnameVerifier hostnameVerifierE = aVarA.e();
                l.c(hostnameVerifierE);
                if (hostnameVerifierE.verify(aVarA.l().h(), session)) {
                    okhttp3.h hVarA = aVarA.a();
                    l.c(hVarA);
                    this.d = new v(vVarA.e(), vVarA.a(), vVarA.c(), new a(hVarA, vVarA, aVarA));
                    hVarA.b(aVarA.l().h(), new b());
                    String strH = mVarA.h() ? okhttp3.k0.j.h.c.g().h(sSLSocket2) : null;
                    this.c = sSLSocket2;
                    this.g = q.d(q.l(sSLSocket2));
                    this.h = q.c(q.h(sSLSocket2));
                    this.f6618e = strH != null ? Protocol.Companion.a(strH) : Protocol.HTTP_1_1;
                    if (sSLSocket2 != null) {
                        okhttp3.k0.j.h.c.g().b(sSLSocket2);
                        return;
                    }
                    return;
                }
                List<Certificate> listD = vVarA.d();
                if (!(!listD.isEmpty())) {
                    throw new SSLPeerUnverifiedException("Hostname " + aVarA.l().h() + " not verified (no certificates)");
                }
                Certificate certificate = listD.get(0);
                if (certificate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                X509Certificate x509Certificate = (X509Certificate) certificate;
                StringBuilder sb = new StringBuilder();
                sb.append("\n              |Hostname ");
                sb.append(aVarA.l().h());
                sb.append(" not verified:\n              |    certificate: ");
                sb.append(okhttp3.h.d.a(x509Certificate));
                sb.append("\n              |    DN: ");
                Principal subjectDN = x509Certificate.getSubjectDN();
                l.d(subjectDN, "cert.subjectDN");
                sb.append(subjectDN.getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(okhttp3.k0.l.d.a.a(x509Certificate));
                sb.append("\n              ");
                throw new SSLPeerUnverifiedException(kotlin.text.i.h(sb.toString(), null, 1, null));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    okhttp3.k0.j.h.c.g().b(sSLSocket);
                }
                if (sSLSocket != null) {
                    okhttp3.k0.c.k(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void j(int i, int i2, int i3, okhttp3.f fVar, u uVar) throws IOException {
        d0 d0VarL = l();
        x xVarL = d0VarL.l();
        for (int i4 = 0; i4 < 21; i4++) {
            h(i, i2, fVar, uVar);
            d0VarL = k(i2, i3, d0VarL, xVarL);
            if (d0VarL == null) {
                return;
            }
            Socket socket = this.f6617b;
            if (socket != null) {
                okhttp3.k0.c.k(socket);
            }
            this.f6617b = null;
            this.h = null;
            this.g = null;
            uVar.h(fVar, this.q.d(), this.q.b(), null);
        }
    }

    private final d0 k(int i, int i2, d0 d0Var, x xVar) throws IOException {
        String str = "CONNECT " + okhttp3.k0.c.O(xVar, true) + " HTTP/1.1";
        while (true) {
            f2.h hVar = this.g;
            l.c(hVar);
            f2.g gVar = this.h;
            l.c(gVar);
            okhttp3.k0.h.b bVar = new okhttp3.k0.h.b(null, this, hVar, gVar);
            hVar.j().g(i, TimeUnit.MILLISECONDS);
            gVar.j().g(i2, TimeUnit.MILLISECONDS);
            bVar.A(d0Var.f(), str);
            bVar.a();
            f0.a aVarD = bVar.d(false);
            l.c(aVarD);
            aVarD.r(d0Var);
            f0 f0VarC = aVarD.c();
            bVar.z(f0VarC);
            int iG = f0VarC.g();
            if (iG == 200) {
                if (hVar.i().I() && gVar.i().I()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iG != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + f0VarC.g());
            }
            d0 d0VarA = this.q.a().h().a(this.q, f0VarC);
            if (d0VarA == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if (kotlin.text.p.o("close", f0.w(f0VarC, "Connection", null, 2, null), true)) {
                return d0VarA;
            }
            d0Var = d0VarA;
        }
    }

    private final d0 l() throws IOException {
        d0.a aVar = new d0.a();
        aVar.n(this.q.a().l());
        aVar.g("CONNECT", null);
        aVar.e("Host", okhttp3.k0.c.O(this.q.a().l(), true));
        aVar.e("Proxy-Connection", "Keep-Alive");
        aVar.e("User-Agent", "okhttp/4.9.1");
        d0 d0VarB = aVar.b();
        f0.a aVar2 = new f0.a();
        aVar2.r(d0VarB);
        aVar2.p(Protocol.HTTP_1_1);
        aVar2.g(407);
        aVar2.m("Preemptive Authenticate");
        aVar2.b(okhttp3.k0.c.c);
        aVar2.s(-1L);
        aVar2.q(-1L);
        aVar2.j("Proxy-Authenticate", "OkHttp-Preemptive");
        d0 d0VarA = this.q.a().h().a(this.q, aVar2.c());
        return d0VarA != null ? d0VarA : d0VarB;
    }

    private final void m(okhttp3.internal.connection.b bVar, int i, okhttp3.f fVar, u uVar) throws Throwable {
        if (this.q.a().k() != null) {
            uVar.C(fVar);
            i(bVar);
            uVar.B(fVar, this.d);
            if (this.f6618e == Protocol.HTTP_2) {
                F(i);
                return;
            }
            return;
        }
        if (!this.q.a().f().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            this.c = this.f6617b;
            this.f6618e = Protocol.HTTP_1_1;
        } else {
            this.c = this.f6617b;
            this.f6618e = Protocol.H2_PRIOR_KNOWLEDGE;
            F(i);
        }
    }

    public h0 A() {
        return this.q;
    }

    public final void C(long j) {
        this.p = j;
    }

    public final void D(boolean z) {
        this.i = z;
    }

    public Socket E() {
        Socket socket = this.c;
        l.c(socket);
        return socket;
    }

    public final synchronized void H(e eVar, IOException iOException) {
        l.e(eVar, "call");
        if (iOException instanceof StreamResetException) {
            if (((StreamResetException) iOException).a == ErrorCode.REFUSED_STREAM) {
                int i = this.m + 1;
                this.m = i;
                if (i > 1) {
                    this.i = true;
                    this.k++;
                }
            } else if (((StreamResetException) iOException).a != ErrorCode.CANCEL || !eVar.a0()) {
                this.i = true;
                this.k++;
            }
        } else if (!v() || (iOException instanceof ConnectionShutdownException)) {
            this.i = true;
            if (this.l == 0) {
                if (iOException != null) {
                    g(eVar.j(), this.q, iOException);
                }
                this.k++;
            }
        }
    }

    @Override // okhttp3.internal.http2.d.AbstractC0403d
    public synchronized void a(okhttp3.internal.http2.d dVar, okhttp3.internal.http2.l lVar) {
        l.e(dVar, "connection");
        l.e(lVar, "settings");
        this.n = lVar.d();
    }

    @Override // okhttp3.internal.http2.d.AbstractC0403d
    public void b(okhttp3.internal.http2.g gVar) throws IOException {
        l.e(gVar, "stream");
        gVar.d(ErrorCode.REFUSED_STREAM, null);
    }

    public final void d() {
        Socket socket = this.f6617b;
        if (socket != null) {
            okhttp3.k0.c.k(socket);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0139  */
    /* JADX WARN: Code duplicated, block: B:56:0x013f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0144  */
    /* JADX WARN: Code duplicated, block: B:74:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[LOOP:0: B:68:0x009a->B:76:?, LOOP_END, SYNTHETIC] */
    public final void f(int i, int i2, int i3, int i4, boolean z, okhttp3.f fVar, u uVar) throws Throwable {
        Socket socket;
        Socket socket2;
        l.e(fVar, "call");
        l.e(uVar, "eventListener");
        if (!(this.f6618e == null)) {
            throw new IllegalStateException("already connected".toString());
        }
        List<okhttp3.m> listB = this.q.a().b();
        okhttp3.internal.connection.b bVar = new okhttp3.internal.connection.b(listB);
        if (this.q.a().k() == null) {
            if (!listB.contains(okhttp3.m.i)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strH = this.q.a().l().h();
            if (!okhttp3.k0.j.h.c.g().j(strH)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication to " + strH + " not permitted by network security policy"));
            }
        } else if (this.q.a().f().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        while (true) {
            try {
                if (this.q.c()) {
                    j(i, i2, i3, fVar, uVar);
                    if (this.f6617b == null) {
                        break;
                    }
                } else {
                    try {
                        h(i, i2, fVar, uVar);
                    } catch (IOException e2) {
                        e = e2;
                        socket = this.c;
                        if (socket != null) {
                            okhttp3.k0.c.k(socket);
                        }
                        socket2 = this.f6617b;
                        if (socket2 != null) {
                            okhttp3.k0.c.k(socket2);
                        }
                        this.c = null;
                        this.f6617b = null;
                        this.g = null;
                        this.h = null;
                        this.d = null;
                        this.f6618e = null;
                        this.f = null;
                        this.n = 1;
                        uVar.i(fVar, this.q.d(), this.q.b(), null, e);
                        if (routeException == null) {
                            routeException = new RouteException(e);
                        } else {
                            routeException.a(e);
                        }
                        if (z) {
                            throw routeException;
                        }
                        if (bVar.b(e)) {
                            throw routeException;
                        }
                    }
                }
                try {
                    m(bVar, i4, fVar, uVar);
                    uVar.h(fVar, this.q.d(), this.q.b(), this.f6618e);
                    break;
                } catch (IOException e3) {
                    e = e3;
                    socket = this.c;
                    if (socket != null) {
                        okhttp3.k0.c.k(socket);
                    }
                    socket2 = this.f6617b;
                    if (socket2 != null) {
                        okhttp3.k0.c.k(socket2);
                    }
                    this.c = null;
                    this.f6617b = null;
                    this.g = null;
                    this.h = null;
                    this.d = null;
                    this.f6618e = null;
                    this.f = null;
                    this.n = 1;
                    uVar.i(fVar, this.q.d(), this.q.b(), null, e);
                    if (routeException == null) {
                        routeException = new RouteException(e);
                    } else {
                        routeException.a(e);
                    }
                    if (z) {
                        throw routeException;
                    }
                    if (bVar.b(e)) {
                        throw routeException;
                    }
                }
            } catch (IOException e4) {
                e = e4;
            }
        }
        if (this.q.c() && this.f6617b == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.p = System.nanoTime();
    }

    public final void g(c0 c0Var, h0 h0Var, IOException iOException) {
        l.e(c0Var, "client");
        l.e(h0Var, "failedRoute");
        l.e(iOException, "failure");
        if (h0Var.b().type() != Proxy.Type.DIRECT) {
            okhttp3.a aVarA = h0Var.a();
            aVarA.i().connectFailed(aVarA.l().r(), h0Var.b().address(), iOException);
        }
        c0Var.s().b(h0Var);
    }

    public final List<Reference<e>> n() {
        return this.o;
    }

    public final long o() {
        return this.p;
    }

    public final boolean p() {
        return this.i;
    }

    public final int q() {
        return this.k;
    }

    public v r() {
        return this.d;
    }

    public final synchronized void s() {
        this.l++;
    }

    public final boolean t(okhttp3.a aVar, List<h0> list) {
        l.e(aVar, "address");
        if (okhttp3.k0.c.g && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        if (this.o.size() >= this.n || this.i || !this.q.a().d(aVar)) {
            return false;
        }
        if (l.a(aVar.l().h(), A().a().l().h())) {
            return true;
        }
        if (this.f == null || list == null || !B(list) || aVar.e() != okhttp3.k0.l.d.a || !G(aVar.l())) {
            return false;
        }
        try {
            okhttp3.h hVarA = aVar.a();
            l.c(hVarA);
            String strH = aVar.l().h();
            v vVarR = r();
            l.c(vVarR);
            hVarA.a(strH, vVarR.d());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public String toString() {
        Object objA;
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.q.a().l().h());
        sb.append(':');
        sb.append(this.q.a().l().m());
        sb.append(',');
        sb.append(" proxy=");
        sb.append(this.q.b());
        sb.append(" hostAddress=");
        sb.append(this.q.d());
        sb.append(" cipherSuite=");
        v vVar = this.d;
        if (vVar == null || (objA = vVar.a()) == null) {
            objA = "none";
        }
        sb.append(objA);
        sb.append(" protocol=");
        sb.append(this.f6618e);
        sb.append('}');
        return sb.toString();
    }

    public final boolean u(boolean z) {
        long j;
        if (okhttp3.k0.c.g && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        long jNanoTime = System.nanoTime();
        Socket socket = this.f6617b;
        l.c(socket);
        Socket socket2 = this.c;
        l.c(socket2);
        f2.h hVar = this.g;
        l.c(hVar);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        okhttp3.internal.http2.d dVar = this.f;
        if (dVar != null) {
            return dVar.z0(jNanoTime);
        }
        synchronized (this) {
            j = jNanoTime - this.p;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        return okhttp3.k0.c.D(socket2, hVar);
    }

    public final boolean v() {
        return this.f != null;
    }

    public final okhttp3.k0.g.d w(c0 c0Var, okhttp3.k0.g.g gVar) throws SocketException {
        l.e(c0Var, "client");
        l.e(gVar, "chain");
        Socket socket = this.c;
        l.c(socket);
        f2.h hVar = this.g;
        l.c(hVar);
        f2.g gVar2 = this.h;
        l.c(gVar2);
        okhttp3.internal.http2.d dVar = this.f;
        if (dVar != null) {
            return new okhttp3.internal.http2.e(c0Var, this, gVar, dVar);
        }
        socket.setSoTimeout(gVar.j());
        hVar.j().g(gVar.g(), TimeUnit.MILLISECONDS);
        gVar2.j().g(gVar.i(), TimeUnit.MILLISECONDS);
        return new okhttp3.k0.h.b(c0Var, this, hVar, gVar2);
    }

    public final okhttp3.k0.m.d.c x(okhttp3.internal.connection.c cVar) throws SocketException {
        l.e(cVar, "exchange");
        Socket socket = this.c;
        l.c(socket);
        f2.h hVar = this.g;
        l.c(hVar);
        f2.g gVar = this.h;
        l.c(gVar);
        socket.setSoTimeout(0);
        z();
        return new c(cVar, hVar, gVar, true, hVar, gVar);
    }

    public final synchronized void y() {
        this.j = true;
    }

    public final synchronized void z() {
        this.i = true;
    }
}
