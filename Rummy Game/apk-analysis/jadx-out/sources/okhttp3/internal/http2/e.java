package okhttp3.internal.http2;

import f2.a0;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.Protocol;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.w;

/* JADX INFO: compiled from: Http2ExchangeCodec.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements okhttp3.k0.g.d {
    private volatile g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Protocol f6655b;
    private volatile boolean c;
    private final okhttp3.internal.connection.g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final okhttp3.k0.g.g f6656e;
    private final d f;
    public static final a i = new a(null);
    private static final List<String> g = okhttp3.k0.c.t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    private static final List<String> h = okhttp3.k0.c.t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: compiled from: Http2ExchangeCodec.kt */
    public static final class a {
        private a() {
        }

        public final List<okhttp3.internal.http2.a> a(d0 d0Var) {
            kotlin.u.d.l.e(d0Var, "request");
            w wVarF = d0Var.f();
            ArrayList arrayList = new ArrayList(wVarF.size() + 4);
            arrayList.add(new okhttp3.internal.http2.a(okhttp3.internal.http2.a.f, d0Var.h()));
            arrayList.add(new okhttp3.internal.http2.a(okhttp3.internal.http2.a.g, okhttp3.k0.g.i.a.c(d0Var.l())));
            String strD = d0Var.d("Host");
            if (strD != null) {
                arrayList.add(new okhttp3.internal.http2.a(okhttp3.internal.http2.a.i, strD));
            }
            arrayList.add(new okhttp3.internal.http2.a(okhttp3.internal.http2.a.h, d0Var.l().q()));
            int size = wVarF.size();
            for (int i = 0; i < size; i++) {
                String strB = wVarF.b(i);
                Locale locale = Locale.US;
                kotlin.u.d.l.d(locale, "Locale.US");
                if (strB == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase = strB.toLowerCase(locale);
                kotlin.u.d.l.d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (!e.g.contains(lowerCase) || (kotlin.u.d.l.a(lowerCase, "te") && kotlin.u.d.l.a(wVarF.h(i), "trailers"))) {
                    arrayList.add(new okhttp3.internal.http2.a(lowerCase, wVarF.h(i)));
                }
            }
            return arrayList;
        }

        public final f0.a b(w wVar, Protocol protocol) throws IOException {
            kotlin.u.d.l.e(wVar, "headerBlock");
            kotlin.u.d.l.e(protocol, "protocol");
            w.a aVar = new w.a();
            int size = wVar.size();
            okhttp3.k0.g.k kVarA = null;
            for (int i = 0; i < size; i++) {
                String strB = wVar.b(i);
                String strH = wVar.h(i);
                if (kotlin.u.d.l.a(strB, ":status")) {
                    kVarA = okhttp3.k0.g.k.d.a("HTTP/1.1 " + strH);
                } else if (!e.h.contains(strB)) {
                    aVar.c(strB, strH);
                }
            }
            if (kVarA == null) {
                throw new ProtocolException("Expected ':status' header not present");
            }
            f0.a aVar2 = new f0.a();
            aVar2.p(protocol);
            aVar2.g(kVarA.f6708b);
            aVar2.m(kVarA.c);
            aVar2.k(aVar.d());
            return aVar2;
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    public e(c0 c0Var, okhttp3.internal.connection.g gVar, okhttp3.k0.g.g gVar2, d dVar) {
        kotlin.u.d.l.e(c0Var, "client");
        kotlin.u.d.l.e(gVar, "connection");
        kotlin.u.d.l.e(gVar2, "chain");
        kotlin.u.d.l.e(dVar, "http2Connection");
        this.d = gVar;
        this.f6656e = gVar2;
        this.f = dVar;
        this.f6655b = c0Var.B().contains(Protocol.H2_PRIOR_KNOWLEDGE) ? Protocol.H2_PRIOR_KNOWLEDGE : Protocol.HTTP_2;
    }

    @Override // okhttp3.k0.g.d
    public void a() throws IOException {
        g gVar = this.a;
        kotlin.u.d.l.c(gVar);
        gVar.n().close();
    }

    @Override // okhttp3.k0.g.d
    public void b(d0 d0Var) throws IOException {
        kotlin.u.d.l.e(d0Var, "request");
        if (this.a != null) {
            return;
        }
        this.a = this.f.F0(i.a(d0Var), d0Var.a() != null);
        if (this.c) {
            g gVar = this.a;
            kotlin.u.d.l.c(gVar);
            gVar.f(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
        g gVar2 = this.a;
        kotlin.u.d.l.c(gVar2);
        gVar2.v().g(this.f6656e.g(), TimeUnit.MILLISECONDS);
        g gVar3 = this.a;
        kotlin.u.d.l.c(gVar3);
        gVar3.E().g(this.f6656e.i(), TimeUnit.MILLISECONDS);
    }

    @Override // okhttp3.k0.g.d
    public f2.c0 c(f0 f0Var) {
        kotlin.u.d.l.e(f0Var, "response");
        g gVar = this.a;
        kotlin.u.d.l.c(gVar);
        return gVar.p();
    }

    @Override // okhttp3.k0.g.d
    public void cancel() {
        this.c = true;
        g gVar = this.a;
        if (gVar != null) {
            gVar.f(ErrorCode.CANCEL);
        }
    }

    @Override // okhttp3.k0.g.d
    public f0.a d(boolean z) throws IOException {
        g gVar = this.a;
        kotlin.u.d.l.c(gVar);
        f0.a aVarB = i.b(gVar.C(), this.f6655b);
        if (z && aVarB.h() == 100) {
            return null;
        }
        return aVarB;
    }

    @Override // okhttp3.k0.g.d
    public okhttp3.internal.connection.g e() {
        return this.d;
    }

    @Override // okhttp3.k0.g.d
    public void f() throws IOException {
        this.f.flush();
    }

    @Override // okhttp3.k0.g.d
    public long g(f0 f0Var) {
        kotlin.u.d.l.e(f0Var, "response");
        if (okhttp3.k0.g.e.b(f0Var)) {
            return okhttp3.k0.c.s(f0Var);
        }
        return 0L;
    }

    @Override // okhttp3.k0.g.d
    public a0 h(d0 d0Var, long j) {
        kotlin.u.d.l.e(d0Var, "request");
        g gVar = this.a;
        kotlin.u.d.l.c(gVar);
        return gVar.n();
    }
}
