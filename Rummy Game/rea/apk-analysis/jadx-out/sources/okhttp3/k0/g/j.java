package okhttp3.k0.g;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.o;
import kotlin.collections.w;
import kotlin.u.d.l;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.h0;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.x;
import okhttp3.y;

/* JADX INFO: compiled from: RetryAndFollowUpInterceptor.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements y {
    private final c0 a;

    public j(c0 c0Var) {
        l.e(c0Var, "client");
        this.a = c0Var;
    }

    private final d0 b(f0 f0Var, String str) {
        String strW;
        x xVarP;
        if (!this.a.q() || (strW = f0.w(f0Var, "Location", null, 2, null)) == null || (xVarP = f0Var.J().l().p(strW)) == null) {
            return null;
        }
        if (!l.a(xVarP.q(), f0Var.J().l().q()) && !this.a.r()) {
            return null;
        }
        d0.a aVarI = f0Var.J().i();
        if (f.b(str)) {
            int iG = f0Var.g();
            boolean z = f.a.d(str) || iG == 308 || iG == 307;
            if (!f.a.c(str) || iG == 308 || iG == 307) {
                aVarI.g(str, z ? f0Var.J().a() : null);
            } else {
                aVarI.g("GET", null);
            }
            if (!z) {
                aVarI.i("Transfer-Encoding");
                aVarI.i("Content-Length");
                aVarI.i("Content-Type");
            }
        }
        if (!okhttp3.k0.c.g(f0Var.J().l(), xVarP)) {
            aVarI.i("Authorization");
        }
        aVarI.n(xVarP);
        return aVarI.b();
    }

    private final d0 c(f0 f0Var, okhttp3.internal.connection.c cVar) throws IOException {
        okhttp3.internal.connection.g gVarH;
        h0 h0VarA = (cVar == null || (gVarH = cVar.h()) == null) ? null : gVarH.A();
        int iG = f0Var.g();
        String strH = f0Var.J().h();
        if (iG != 307 && iG != 308) {
            if (iG == 401) {
                return this.a.e().a(h0VarA, f0Var);
            }
            if (iG == 421) {
                e0 e0VarA = f0Var.J().a();
                if ((e0VarA != null && e0VarA.g()) || cVar == null || !cVar.k()) {
                    return null;
                }
                cVar.h().y();
                return f0Var.J();
            }
            if (iG == 503) {
                f0 f0VarF = f0Var.F();
                if ((f0VarF == null || f0VarF.g() != 503) && g(f0Var, Integer.MAX_VALUE) == 0) {
                    return f0Var.J();
                }
                return null;
            }
            if (iG == 407) {
                l.c(h0VarA);
                if (h0VarA.b().type() == Proxy.Type.HTTP) {
                    return this.a.D().a(h0VarA, f0Var);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iG == 408) {
                if (!this.a.J()) {
                    return null;
                }
                e0 e0VarA2 = f0Var.J().a();
                if (e0VarA2 != null && e0VarA2.g()) {
                    return null;
                }
                f0 f0VarF2 = f0Var.F();
                if ((f0VarF2 == null || f0VarF2.g() != 408) && g(f0Var, 0) <= 0) {
                    return f0Var.J();
                }
                return null;
            }
            switch (iG) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        return b(f0Var, strH);
    }

    private final boolean d(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return (iOException instanceof SocketTimeoutException) && !z;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private final boolean e(IOException iOException, okhttp3.internal.connection.e eVar, d0 d0Var, boolean z) {
        if (this.a.J()) {
            return !(z && f(iOException, d0Var)) && d(iOException, z) && eVar.v();
        }
        return false;
    }

    private final boolean f(IOException iOException, d0 d0Var) {
        e0 e0VarA = d0Var.a();
        return (e0VarA != null && e0VarA.g()) || (iOException instanceof FileNotFoundException);
    }

    private final int g(f0 f0Var, int i) {
        String strW = f0.w(f0Var, "Retry-After", null, 2, null);
        if (strW == null) {
            return i;
        }
        if (!new kotlin.text.f("\\d+").a(strW)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strW);
        l.d(numValueOf, "Integer.valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // okhttp3.y
    public f0 a(y.a aVar) throws IOException {
        l.e(aVar, "chain");
        g gVar = (g) aVar;
        d0 d0VarH = gVar.h();
        okhttp3.internal.connection.e eVarD = gVar.d();
        List listI = o.i();
        f0 f0Var = null;
        boolean z = true;
        int i = 0;
        while (true) {
            eVarD.h(d0VarH, z);
            try {
                if (eVarD.a0()) {
                    throw new IOException("Canceled");
                }
                try {
                    f0 f0VarA = gVar.a(d0VarH);
                    if (f0Var != null) {
                        f0.a aVarE = f0VarA.E();
                        f0.a aVarE2 = f0Var.E();
                        aVarE2.b(null);
                        aVarE.o(aVarE2.c());
                        f0VarA = aVarE.c();
                    }
                    f0Var = f0VarA;
                    okhttp3.internal.connection.c cVarN = eVarD.n();
                    d0 d0VarC = c(f0Var, cVarN);
                    if (d0VarC == null) {
                        if (cVarN != null && cVarN.l()) {
                            eVarD.y();
                        }
                        eVarD.i(false);
                        return f0Var;
                    }
                    e0 e0VarA = d0VarC.a();
                    if (e0VarA != null && e0VarA.g()) {
                        eVarD.i(false);
                        return f0Var;
                    }
                    g0 g0VarA = f0Var.a();
                    if (g0VarA != null) {
                        okhttp3.k0.c.j(g0VarA);
                    }
                    i++;
                    if (i > 20) {
                        throw new ProtocolException("Too many follow-up requests: " + i);
                    }
                    eVarD.i(true);
                    d0VarH = d0VarC;
                    z = true;
                } catch (IOException e2) {
                    if (!e(e2, eVarD, d0VarH, !(e2 instanceof ConnectionShutdownException))) {
                        okhttp3.k0.c.W(e2, listI);
                        throw e2;
                    }
                    listI = w.S(listI, e2);
                    eVarD.i(true);
                    z = false;
                } catch (RouteException e3) {
                    if (!e(e3.c(), eVarD, d0VarH, false)) {
                        IOException iOExceptionB = e3.b();
                        okhttp3.k0.c.W(iOExceptionB, listI);
                        throw iOExceptionB;
                    }
                    listI = w.S(listI, e3.b());
                    eVarD.i(true);
                    z = false;
                }
            } catch (Throwable th) {
                eVarD.i(true);
                throw th;
            }
        }
    }
}
