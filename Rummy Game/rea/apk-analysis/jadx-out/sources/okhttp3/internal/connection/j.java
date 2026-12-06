package okhttp3.internal.connection;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.n;
import kotlin.collections.o;
import kotlin.collections.t;
import kotlin.u.d.l;
import kotlin.u.d.m;
import okhttp3.h0;
import okhttp3.u;
import okhttp3.x;

/* JADX INFO: compiled from: RouteSelector.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public static final a i = new a(null);
    private List<? extends Proxy> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6623b;
    private List<? extends InetSocketAddress> c;
    private final List<h0> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final okhttp3.a f6624e;
    private final i f;
    private final okhttp3.f g;
    private final u h;

    /* JADX INFO: compiled from: RouteSelector.kt */
    public static final class a {
        private a() {
        }

        public final String a(InetSocketAddress inetSocketAddress) {
            l.e(inetSocketAddress, "$this$socketHost");
            InetAddress address = inetSocketAddress.getAddress();
            if (address != null) {
                String hostAddress = address.getHostAddress();
                l.d(hostAddress, "address.hostAddress");
                return hostAddress;
            }
            String hostName = inetSocketAddress.getHostName();
            l.d(hostName, "hostName");
            return hostName;
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: RouteSelector.kt */
    public static final class b {
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<h0> f6625b;

        public b(List<h0> list) {
            l.e(list, "routes");
            this.f6625b = list;
        }

        public final List<h0> a() {
            return this.f6625b;
        }

        public final boolean b() {
            return this.a < this.f6625b.size();
        }

        public final h0 c() {
            if (!b()) {
                throw new NoSuchElementException();
            }
            List<h0> list = this.f6625b;
            int i = this.a;
            this.a = i + 1;
            return list.get(i);
        }
    }

    /* JADX INFO: compiled from: RouteSelector.kt */
    static final class c extends m implements kotlin.u.c.a<List<? extends Proxy>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Proxy f6626b;
        final /* synthetic */ x c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Proxy proxy, x xVar) {
            super(0);
            this.f6626b = proxy;
            this.c = xVar;
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Proxy> c() {
            Proxy proxy = this.f6626b;
            if (proxy != null) {
                return n.d(proxy);
            }
            URI uriR = this.c.r();
            if (uriR.getHost() == null) {
                return okhttp3.k0.c.t(Proxy.NO_PROXY);
            }
            List<Proxy> listSelect = j.this.f6624e.i().select(uriR);
            return listSelect == null || listSelect.isEmpty() ? okhttp3.k0.c.t(Proxy.NO_PROXY) : okhttp3.k0.c.Q(listSelect);
        }
    }

    public j(okhttp3.a aVar, i iVar, okhttp3.f fVar, u uVar) {
        l.e(aVar, "address");
        l.e(iVar, "routeDatabase");
        l.e(fVar, "call");
        l.e(uVar, "eventListener");
        this.f6624e = aVar;
        this.f = iVar;
        this.g = fVar;
        this.h = uVar;
        this.a = o.i();
        this.c = o.i();
        this.d = new ArrayList();
        g(this.f6624e.l(), this.f6624e.g());
    }

    private final boolean c() {
        return this.f6623b < this.a.size();
    }

    private final Proxy e() throws IOException {
        if (c()) {
            List<? extends Proxy> list = this.a;
            int i2 = this.f6623b;
            this.f6623b = i2 + 1;
            Proxy proxy = list.get(i2);
            f(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f6624e.l().h() + "; exhausted proxy configurations: " + this.a);
    }

    private final void f(Proxy proxy) throws IOException {
        String strH;
        int iM;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strH = this.f6624e.l().h();
            iM = this.f6624e.l().m();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strH = i.a(inetSocketAddress);
            iM = inetSocketAddress.getPort();
        }
        if (1 > iM || 65535 < iM) {
            throw new SocketException("No route to " + strH + ':' + iM + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(strH, iM));
            return;
        }
        this.h.n(this.g, strH);
        List<InetAddress> listA = this.f6624e.c().a(strH);
        if (listA.isEmpty()) {
            throw new UnknownHostException(this.f6624e.c() + " returned no addresses for " + strH);
        }
        this.h.m(this.g, strH, listA);
        Iterator<InetAddress> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress(it.next(), iM));
        }
    }

    private final void g(x xVar, Proxy proxy) {
        c cVar = new c(proxy, xVar);
        this.h.p(this.g, xVar);
        List<Proxy> listC = cVar.c();
        this.a = listC;
        this.f6623b = 0;
        this.h.o(this.g, xVar, listC);
    }

    public final boolean b() {
        return c() || (this.d.isEmpty() ^ true);
    }

    public final b d() throws IOException {
        if (!b()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (c()) {
            Proxy proxyE = e();
            Iterator<? extends InetSocketAddress> it = this.c.iterator();
            while (it.hasNext()) {
                h0 h0Var = new h0(this.f6624e, proxyE, it.next());
                if (this.f.c(h0Var)) {
                    this.d.add(h0Var);
                } else {
                    arrayList.add(h0Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            t.u(arrayList, this.d);
            this.d.clear();
        }
        return new b(arrayList);
    }
}
