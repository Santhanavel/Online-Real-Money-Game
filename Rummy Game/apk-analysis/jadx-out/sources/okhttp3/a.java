package okhttp3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: Address.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private final x a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Protocol> f6557b;
    private final List<m> c;
    private final t d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SocketFactory f6558e;
    private final SSLSocketFactory f;
    private final HostnameVerifier g;
    private final h h;
    private final c i;
    private final Proxy j;
    private final ProxySelector k;

    public a(String str, int i, t tVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, h hVar, c cVar, Proxy proxy, List<? extends Protocol> list, List<m> list2, ProxySelector proxySelector) {
        kotlin.u.d.l.e(str, "uriHost");
        kotlin.u.d.l.e(tVar, "dns");
        kotlin.u.d.l.e(socketFactory, "socketFactory");
        kotlin.u.d.l.e(cVar, "proxyAuthenticator");
        kotlin.u.d.l.e(list, "protocols");
        kotlin.u.d.l.e(list2, "connectionSpecs");
        kotlin.u.d.l.e(proxySelector, "proxySelector");
        this.d = tVar;
        this.f6558e = socketFactory;
        this.f = sSLSocketFactory;
        this.g = hostnameVerifier;
        this.h = hVar;
        this.i = cVar;
        this.j = proxy;
        this.k = proxySelector;
        x.a aVar = new x.a();
        aVar.q(this.f != null ? "https" : "http");
        aVar.f(str);
        aVar.l(i);
        this.a = aVar.a();
        this.f6557b = okhttp3.k0.c.Q(list);
        this.c = okhttp3.k0.c.Q(list2);
    }

    public final h a() {
        return this.h;
    }

    public final List<m> b() {
        return this.c;
    }

    public final t c() {
        return this.d;
    }

    public final boolean d(a aVar) {
        kotlin.u.d.l.e(aVar, "that");
        return kotlin.u.d.l.a(this.d, aVar.d) && kotlin.u.d.l.a(this.i, aVar.i) && kotlin.u.d.l.a(this.f6557b, aVar.f6557b) && kotlin.u.d.l.a(this.c, aVar.c) && kotlin.u.d.l.a(this.k, aVar.k) && kotlin.u.d.l.a(this.j, aVar.j) && kotlin.u.d.l.a(this.f, aVar.f) && kotlin.u.d.l.a(this.g, aVar.g) && kotlin.u.d.l.a(this.h, aVar.h) && this.a.m() == aVar.a.m();
    }

    public final HostnameVerifier e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (kotlin.u.d.l.a(this.a, aVar.a) && d(aVar)) {
                return true;
            }
        }
        return false;
    }

    public final List<Protocol> f() {
        return this.f6557b;
    }

    public final Proxy g() {
        return this.j;
    }

    public final c h() {
        return this.i;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.a.hashCode()) * 31) + this.d.hashCode()) * 31) + this.i.hashCode()) * 31) + this.f6557b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.k.hashCode()) * 31) + Objects.hashCode(this.j)) * 31) + Objects.hashCode(this.f)) * 31) + Objects.hashCode(this.g)) * 31) + Objects.hashCode(this.h);
    }

    public final ProxySelector i() {
        return this.k;
    }

    public final SocketFactory j() {
        return this.f6558e;
    }

    public final SSLSocketFactory k() {
        return this.f;
    }

    public final x l() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb;
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Address{");
        sb2.append(this.a.h());
        sb2.append(':');
        sb2.append(this.a.m());
        sb2.append(", ");
        if (this.j != null) {
            sb = new StringBuilder();
            sb.append("proxy=");
            obj = this.j;
        } else {
            sb = new StringBuilder();
            sb.append("proxySelector=");
            obj = this.k;
        }
        sb.append(obj);
        sb2.append(sb.toString());
        sb2.append("}");
        return sb2.toString();
    }
}
