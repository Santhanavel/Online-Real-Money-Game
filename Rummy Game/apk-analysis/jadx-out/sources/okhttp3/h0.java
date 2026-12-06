package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: compiled from: Route.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 {
    private final a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Proxy f6602b;
    private final InetSocketAddress c;

    public h0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        kotlin.u.d.l.e(aVar, "address");
        kotlin.u.d.l.e(proxy, "proxy");
        kotlin.u.d.l.e(inetSocketAddress, "socketAddress");
        this.a = aVar;
        this.f6602b = proxy;
        this.c = inetSocketAddress;
    }

    public final a a() {
        return this.a;
    }

    public final Proxy b() {
        return this.f6602b;
    }

    public final boolean c() {
        return this.a.k() != null && this.f6602b.type() == Proxy.Type.HTTP;
    }

    public final InetSocketAddress d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h0) {
            h0 h0Var = (h0) obj;
            if (kotlin.u.d.l.a(h0Var.a, this.a) && kotlin.u.d.l.a(h0Var.f6602b, this.f6602b) && kotlin.u.d.l.a(h0Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.a.hashCode()) * 31) + this.f6602b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "Route{" + this.c + '}';
    }
}
