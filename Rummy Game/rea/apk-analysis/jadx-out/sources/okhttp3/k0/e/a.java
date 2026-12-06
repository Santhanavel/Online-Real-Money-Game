package okhttp3.k0.e;

import com.gameskraft.rummyculture.BuildConfig;
import f2.a0;
import f2.c0;
import f2.d0;
import f2.f;
import f2.h;
import f2.q;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.text.p;
import kotlin.u.d.g;
import kotlin.u.d.l;
import okhttp3.Protocol;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.u;
import okhttp3.w;
import okhttp3.y;

/* JADX INFO: compiled from: CacheInterceptor.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0405a f6681b = new C0405a(null);
    private final okhttp3.d a;

    /* JADX INFO: renamed from: okhttp3.k0.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheInterceptor.kt */
    public static final class C0405a {
        private C0405a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final w c(w wVar, w wVar2) {
            w.a aVar = new w.a();
            int size = wVar.size();
            for (int i = 0; i < size; i++) {
                String strB = wVar.b(i);
                String strH = wVar.h(i);
                if ((!p.o("Warning", strB, true) || !p.B(strH, BuildConfig.DISABLE_CONSOLE, false, 2, null)) && (d(strB) || !e(strB) || wVar2.a(strB) == null)) {
                    aVar.c(strB, strH);
                }
            }
            int size2 = wVar2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String strB2 = wVar2.b(i2);
                if (!d(strB2) && e(strB2)) {
                    aVar.c(strB2, wVar2.h(i2));
                }
            }
            return aVar.d();
        }

        private final boolean d(String str) {
            return p.o("Content-Length", str, true) || p.o("Content-Encoding", str, true) || p.o("Content-Type", str, true);
        }

        private final boolean e(String str) {
            return (p.o("Connection", str, true) || p.o("Keep-Alive", str, true) || p.o("Proxy-Authenticate", str, true) || p.o("Proxy-Authorization", str, true) || p.o("TE", str, true) || p.o("Trailers", str, true) || p.o("Transfer-Encoding", str, true) || p.o("Upgrade", str, true)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final f0 f(f0 f0Var) {
            if ((f0Var != null ? f0Var.a() : null) == null) {
                return f0Var;
            }
            f0.a aVarE = f0Var.E();
            aVarE.b(null);
            return aVarE.c();
        }

        public /* synthetic */ C0405a(g gVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: CacheInterceptor.kt */
    public static final class b implements c0 {
        private boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f6682b;
        final /* synthetic */ okhttp3.k0.e.b c;
        final /* synthetic */ f2.g d;

        b(h hVar, okhttp3.k0.e.b bVar, f2.g gVar) {
            this.f6682b = hVar;
            this.c = bVar;
            this.d = gVar;
        }

        @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.a && !okhttp3.k0.c.p(this, 100, TimeUnit.MILLISECONDS)) {
                this.a = true;
                this.c.a();
            }
            this.f6682b.close();
        }

        @Override // f2.c0
        public d0 j() {
            return this.f6682b.j();
        }

        @Override // f2.c0
        public long u0(f fVar, long j) throws IOException {
            l.e(fVar, "sink");
            try {
                long jU0 = this.f6682b.u0(fVar, j);
                if (jU0 != -1) {
                    fVar.g(this.d.i(), fVar.J0() - jU0, jU0);
                    this.d.R();
                    return jU0;
                }
                if (!this.a) {
                    this.a = true;
                    this.d.close();
                }
                return -1L;
            } catch (IOException e2) {
                if (!this.a) {
                    this.a = true;
                    this.c.a();
                }
                throw e2;
            }
        }
    }

    public a(okhttp3.d dVar) {
        this.a = dVar;
    }

    private final f0 b(okhttp3.k0.e.b bVar, f0 f0Var) throws IOException {
        if (bVar == null) {
            return f0Var;
        }
        a0 a0VarB = bVar.b();
        g0 g0VarA = f0Var.a();
        l.c(g0VarA);
        b bVar2 = new b(g0VarA.m(), bVar, q.c(a0VarB));
        String strW = f0.w(f0Var, "Content-Type", null, 2, null);
        long jF = f0Var.a().f();
        f0.a aVarE = f0Var.E();
        aVarE.b(new okhttp3.k0.g.h(strW, jF, q.d(bVar2)));
        return aVarE.c();
    }

    @Override // okhttp3.y
    public f0 a(y.a aVar) throws IOException {
        u uVarL;
        g0 g0VarA;
        g0 g0VarA2;
        g0 g0VarA3;
        l.e(aVar, "chain");
        okhttp3.f fVarCall = aVar.call();
        okhttp3.d dVar = this.a;
        f0 f0VarB = dVar != null ? dVar.b(aVar.H()) : null;
        c cVarB = new c.b(System.currentTimeMillis(), aVar.H(), f0VarB).b();
        okhttp3.d0 d0VarB = cVarB.b();
        f0 f0VarA = cVarB.a();
        okhttp3.d dVar2 = this.a;
        if (dVar2 != null) {
            dVar2.w(cVarB);
        }
        okhttp3.internal.connection.e eVar = (okhttp3.internal.connection.e) (fVarCall instanceof okhttp3.internal.connection.e ? fVarCall : null);
        if (eVar == null || (uVarL = eVar.l()) == null) {
            uVarL = u.a;
        }
        if (f0VarB != null && f0VarA == null && (g0VarA3 = f0VarB.a()) != null) {
            okhttp3.k0.c.j(g0VarA3);
        }
        if (d0VarB == null && f0VarA == null) {
            f0.a aVar2 = new f0.a();
            aVar2.r(aVar.H());
            aVar2.p(Protocol.HTTP_1_1);
            aVar2.g(504);
            aVar2.m("Unsatisfiable Request (only-if-cached)");
            aVar2.b(okhttp3.k0.c.c);
            aVar2.s(-1L);
            aVar2.q(System.currentTimeMillis());
            f0 f0VarC = aVar2.c();
            uVarL.A(fVarCall, f0VarC);
            return f0VarC;
        }
        if (d0VarB == null) {
            l.c(f0VarA);
            f0.a aVarE = f0VarA.E();
            aVarE.d(f6681b.f(f0VarA));
            f0 f0VarC2 = aVarE.c();
            uVarL.b(fVarCall, f0VarC2);
            return f0VarC2;
        }
        if (f0VarA != null) {
            uVarL.a(fVarCall, f0VarA);
        } else if (this.a != null) {
            uVarL.c(fVarCall);
        }
        try {
            f0 f0VarA2 = aVar.a(d0VarB);
            if (f0VarA2 == null && f0VarB != null && (g0VarA2 = f0VarB.a()) != null) {
                okhttp3.k0.c.j(g0VarA2);
            }
            if (f0VarA != null) {
                if (f0VarA2 != null && f0VarA2.g() == 304) {
                    f0.a aVarE2 = f0VarA.E();
                    aVarE2.k(f6681b.c(f0VarA.x(), f0VarA2.x()));
                    aVarE2.s(f0VarA2.L());
                    aVarE2.q(f0VarA2.H());
                    aVarE2.d(f6681b.f(f0VarA));
                    aVarE2.n(f6681b.f(f0VarA2));
                    f0 f0VarC3 = aVarE2.c();
                    g0 g0VarA4 = f0VarA2.a();
                    l.c(g0VarA4);
                    g0VarA4.close();
                    okhttp3.d dVar3 = this.a;
                    l.c(dVar3);
                    dVar3.s();
                    this.a.x(f0VarA, f0VarC3);
                    uVarL.b(fVarCall, f0VarC3);
                    return f0VarC3;
                }
                g0 g0VarA5 = f0VarA.a();
                if (g0VarA5 != null) {
                    okhttp3.k0.c.j(g0VarA5);
                }
            }
            l.c(f0VarA2);
            f0.a aVarE3 = f0VarA2.E();
            aVarE3.d(f6681b.f(f0VarA));
            aVarE3.n(f6681b.f(f0VarA2));
            f0 f0VarC4 = aVarE3.c();
            if (this.a != null) {
                if (okhttp3.k0.g.e.b(f0VarC4) && c.c.a(f0VarC4, d0VarB)) {
                    f0 f0VarB2 = b(this.a.g(f0VarC4), f0VarC4);
                    if (f0VarA != null) {
                        uVarL.c(fVarCall);
                    }
                    return f0VarB2;
                }
                if (okhttp3.k0.g.f.a.a(d0VarB.h())) {
                    try {
                        this.a.l(d0VarB);
                    } catch (IOException unused) {
                    }
                }
            }
            return f0VarC4;
        } catch (Throwable th) {
            if (f0VarB != null && (g0VarA = f0VarB.a()) != null) {
                okhttp3.k0.c.j(g0VarA);
            }
            throw th;
        }
    }
}
