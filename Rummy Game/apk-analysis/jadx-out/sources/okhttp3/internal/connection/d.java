package okhttp3.internal.connection;

import in.juspay.hypersdk.core.PaymentConstants;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import kotlin.q;
import kotlin.u.d.l;
import okhttp3.c0;
import okhttp3.h0;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.u;
import okhttp3.x;

/* JADX INFO: compiled from: ExchangeFinder.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private j.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f6612b;
    private int c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6613e;
    private h0 f;
    private final h g;
    private final okhttp3.a h;
    private final e i;
    private final u j;

    public d(h hVar, okhttp3.a aVar, e eVar, u uVar) {
        l.e(hVar, "connectionPool");
        l.e(aVar, "address");
        l.e(eVar, "call");
        l.e(uVar, "eventListener");
        this.g = hVar;
        this.h = aVar;
        this.i = eVar;
        this.j = uVar;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0136  */
    /* JADX WARN: Code duplicated, block: B:60:0x0150  */
    /* JADX WARN: Code duplicated, block: B:77:0x0151 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final g b(int i, int i2, int i3, int i4, boolean z) throws IOException {
        List<h0> listA;
        g gVar;
        Socket socketU;
        if (this.i.a0()) {
            throw new IOException("Canceled");
        }
        g gVarK = this.i.k();
        if (gVarK != null) {
            synchronized (gVarK) {
                socketU = (gVarK.p() || !g(gVarK.A().a().l())) ? this.i.u() : null;
                q qVar = q.a;
            }
            if (this.i.k() != null) {
                if (socketU == null) {
                    return gVarK;
                }
                throw new IllegalStateException("Check failed.".toString());
            }
            if (socketU != null) {
                okhttp3.k0.c.k(socketU);
            }
            this.j.l(this.i, gVarK);
        }
        this.c = 0;
        this.d = 0;
        this.f6613e = 0;
        if (this.g.a(this.h, this.i, null, false)) {
            g gVarK2 = this.i.k();
            l.c(gVarK2);
            this.j.k(this.i, gVarK2);
            return gVarK2;
        }
        h0 h0VarC = this.f;
        try {
            if (h0VarC == null) {
                j.b bVar = this.a;
                if (bVar != null) {
                    l.c(bVar);
                    if (bVar.b()) {
                        j.b bVar2 = this.a;
                        l.c(bVar2);
                        h0VarC = bVar2.c();
                    }
                    gVar = new g(this.g, h0VarC);
                    this.i.x(gVar);
                    gVar.f(i, i2, i3, i4, z, this.i, this.j);
                    this.i.x(null);
                    this.i.j().s().a(gVar.A());
                    if (this.g.a(this.h, this.i, listA, true)) {
                        g gVarK3 = this.i.k();
                        l.c(gVarK3);
                        this.f = h0VarC;
                        okhttp3.k0.c.k(gVar.E());
                        this.j.k(this.i, gVarK3);
                        return gVarK3;
                    }
                    synchronized (gVar) {
                        this.g.e(gVar);
                        this.i.c(gVar);
                        q qVar2 = q.a;
                    }
                    this.j.k(this.i, gVar);
                    return gVar;
                }
                j jVar = this.f6612b;
                if (jVar == null) {
                    jVar = new j(this.h, this.i.j().s(), this.i, this.j);
                    this.f6612b = jVar;
                }
                j.b bVarD = jVar.d();
                this.a = bVarD;
                listA = bVarD.a();
                if (this.i.a0()) {
                    throw new IOException("Canceled");
                }
                if (this.g.a(this.h, this.i, listA, false)) {
                    g gVarK4 = this.i.k();
                    l.c(gVarK4);
                    this.j.k(this.i, gVarK4);
                    return gVarK4;
                }
                h0VarC = bVarD.c();
                gVar = new g(this.g, h0VarC);
                this.i.x(gVar);
                gVar.f(i, i2, i3, i4, z, this.i, this.j);
                this.i.x(null);
                this.i.j().s().a(gVar.A());
                if (this.g.a(this.h, this.i, listA, true)) {
                    g gVarK5 = this.i.k();
                    l.c(gVarK5);
                    this.f = h0VarC;
                    okhttp3.k0.c.k(gVar.E());
                    this.j.k(this.i, gVarK5);
                    return gVarK5;
                }
                synchronized (gVar) {
                    this.g.e(gVar);
                    this.i.c(gVar);
                    q qVar3 = q.a;
                    this.j.k(this.i, gVar);
                    return gVar;
                }
            }
            l.c(h0VarC);
            this.f = null;
            gVar.f(i, i2, i3, i4, z, this.i, this.j);
            this.i.x(null);
            this.i.j().s().a(gVar.A());
            if (this.g.a(this.h, this.i, listA, true)) {
                g gVarK6 = this.i.k();
                l.c(gVarK6);
                this.f = h0VarC;
                okhttp3.k0.c.k(gVar.E());
                this.j.k(this.i, gVarK6);
                return gVarK6;
            }
            synchronized (gVar) {
                this.g.e(gVar);
                this.i.c(gVar);
                q qVar4 = q.a;
                this.j.k(this.i, gVar);
                return gVar;
            }
        } catch (Throwable th) {
            this.i.x(null);
            throw th;
        }
        listA = null;
        gVar = new g(this.g, h0VarC);
        this.i.x(gVar);
    }

    private final g c(int i, int i2, int i3, int i4, boolean z, boolean z2) throws IOException {
        while (true) {
            g gVarB = b(i, i2, i3, i4, z);
            if (gVarB.u(z2)) {
                return gVarB;
            }
            gVarB.z();
            if (this.f == null) {
                j.b bVar = this.a;
                if (bVar != null ? bVar.b() : true) {
                    continue;
                } else {
                    j jVar = this.f6612b;
                    if (!(jVar != null ? jVar.b() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
    }

    private final h0 f() {
        g gVarK;
        if (this.c > 1 || this.d > 1 || this.f6613e > 0 || (gVarK = this.i.k()) == null) {
            return null;
        }
        synchronized (gVarK) {
            if (gVarK.q() != 0) {
                return null;
            }
            if (okhttp3.k0.c.g(gVarK.A().a().l(), this.h.l())) {
                return gVarK.A();
            }
            return null;
        }
    }

    public final okhttp3.k0.g.d a(c0 c0Var, okhttp3.k0.g.g gVar) {
        l.e(c0Var, "client");
        l.e(gVar, "chain");
        try {
            return c(gVar.e(), gVar.g(), gVar.i(), c0Var.A(), c0Var.J(), !l.a(gVar.h().h(), "GET")).w(c0Var, gVar);
        } catch (IOException e2) {
            h(e2);
            throw new RouteException(e2);
        } catch (RouteException e3) {
            h(e3.c());
            throw e3;
        }
    }

    public final okhttp3.a d() {
        return this.h;
    }

    public final boolean e() {
        j jVar;
        if (this.c == 0 && this.d == 0 && this.f6613e == 0) {
            return false;
        }
        if (this.f != null) {
            return true;
        }
        h0 h0VarF = f();
        if (h0VarF != null) {
            this.f = h0VarF;
            return true;
        }
        j.b bVar = this.a;
        if ((bVar == null || !bVar.b()) && (jVar = this.f6612b) != null) {
            return jVar.b();
        }
        return true;
    }

    public final boolean g(x xVar) {
        l.e(xVar, PaymentConstants.URL);
        x xVarL = this.h.l();
        return xVar.m() == xVarL.m() && l.a(xVar.h(), xVarL.h());
    }

    public final void h(IOException iOException) {
        l.e(iOException, "e");
        this.f = null;
        if ((iOException instanceof StreamResetException) && ((StreamResetException) iOException).a == ErrorCode.REFUSED_STREAM) {
            this.c++;
        } else if (iOException instanceof ConnectionShutdownException) {
            this.d++;
        } else {
            this.f6613e++;
        }
    }
}
