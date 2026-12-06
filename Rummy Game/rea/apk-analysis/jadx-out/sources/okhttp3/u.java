package okhttp3;

import in.juspay.hypersdk.core.PaymentConstants;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;

/* JADX INFO: compiled from: EventListener.kt */
/* JADX INFO: loaded from: classes4.dex */
public abstract class u {
    public static final u a = new a();

    /* JADX INFO: compiled from: EventListener.kt */
    public static final class a extends u {
        a() {
        }
    }

    /* JADX INFO: compiled from: EventListener.kt */
    public interface b {
        u a(f fVar);
    }

    public void A(f fVar, f0 f0Var) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(f0Var, "response");
    }

    public void B(f fVar, v vVar) {
        kotlin.u.d.l.e(fVar, "call");
    }

    public void C(f fVar) {
        kotlin.u.d.l.e(fVar, "call");
    }

    public void a(f fVar, f0 f0Var) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(f0Var, "cachedResponse");
    }

    public void b(f fVar, f0 f0Var) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(f0Var, "response");
    }

    public void c(f fVar) {
        kotlin.u.d.l.e(fVar, "call");
    }

    public void d(f fVar) {
        kotlin.u.d.l.e(fVar, "call");
    }

    public void e(f fVar, IOException iOException) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(iOException, "ioe");
    }

    public void f(f fVar) {
        kotlin.u.d.l.e(fVar, "call");
    }

    public void g(f fVar) {
        kotlin.u.d.l.e(fVar, "call");
    }

    public void h(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(inetSocketAddress, "inetSocketAddress");
        kotlin.u.d.l.e(proxy, "proxy");
    }

    public void i(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(inetSocketAddress, "inetSocketAddress");
        kotlin.u.d.l.e(proxy, "proxy");
        kotlin.u.d.l.e(iOException, "ioe");
    }

    public void j(f fVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(inetSocketAddress, "inetSocketAddress");
        kotlin.u.d.l.e(proxy, "proxy");
    }

    public void k(f fVar, k kVar) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(kVar, "connection");
    }

    public void l(f fVar, k kVar) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(kVar, "connection");
    }

    public void m(f fVar, String str, List<InetAddress> list) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(str, "domainName");
        kotlin.u.d.l.e(list, "inetAddressList");
    }

    public void n(f fVar, String str) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(str, "domainName");
    }

    public void o(f fVar, x xVar, List<Proxy> list) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(xVar, PaymentConstants.URL);
        kotlin.u.d.l.e(list, "proxies");
    }

    public void p(f fVar, x xVar) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(xVar, PaymentConstants.URL);
    }

    public void q(f fVar, long j) {
        kotlin.u.d.l.e(fVar, "call");
    }

    public void r(f fVar) {
        kotlin.u.d.l.e(fVar, "call");
    }

    public void s(f fVar, IOException iOException) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(iOException, "ioe");
    }

    public void t(f fVar, d0 d0Var) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(d0Var, "request");
    }

    public void u(f fVar) {
        kotlin.u.d.l.e(fVar, "call");
    }

    public void v(f fVar, long j) {
        kotlin.u.d.l.e(fVar, "call");
    }

    public void w(f fVar) {
        kotlin.u.d.l.e(fVar, "call");
    }

    public void x(f fVar, IOException iOException) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(iOException, "ioe");
    }

    public void y(f fVar, f0 f0Var) {
        kotlin.u.d.l.e(fVar, "call");
        kotlin.u.d.l.e(f0Var, "response");
    }

    public void z(f fVar) {
        kotlin.u.d.l.e(fVar, "call");
    }
}
