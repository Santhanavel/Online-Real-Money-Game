package okhttp3.k0.d;

import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.collections.m;
import kotlin.text.p;
import kotlin.u.d.g;
import kotlin.u.d.l;
import okhttp3.c;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.h0;
import okhttp3.i;
import okhttp3.q;
import okhttp3.t;
import okhttp3.x;

/* JADX INFO: compiled from: JavaNetAuthenticator.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f6680b;

    public b(t tVar) {
        l.e(tVar, "defaultDns");
        this.f6680b = tVar;
    }

    private final InetAddress b(Proxy proxy, x xVar, t tVar) throws IOException {
        Proxy.Type type = proxy.type();
        if (type != null && a.a[type.ordinal()] == 1) {
            return (InetAddress) m.G(tVar.a(xVar.h()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        if (socketAddressAddress == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
        }
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        l.d(address, "(address() as InetSocketAddress).address");
        return address;
    }

    @Override // okhttp3.c
    public d0 a(h0 h0Var, f0 f0Var) throws IOException {
        Proxy proxyB;
        t tVarC;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        okhttp3.a aVarA;
        l.e(f0Var, "response");
        List<i> listF = f0Var.f();
        d0 d0VarJ = f0Var.J();
        x xVarL = d0VarJ.l();
        boolean z = f0Var.g() == 407;
        if (h0Var == null || (proxyB = h0Var.b()) == null) {
            proxyB = Proxy.NO_PROXY;
        }
        for (i iVar : listF) {
            if (p.o("Basic", iVar.c(), true)) {
                if (h0Var == null || (aVarA = h0Var.a()) == null || (tVarC = aVarA.c()) == null) {
                    tVarC = this.f6680b;
                }
                if (z) {
                    SocketAddress socketAddressAddress = proxyB.address();
                    if (socketAddressAddress == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
                    }
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    l.d(proxyB, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, b(proxyB, xVarL, tVarC), inetSocketAddress.getPort(), xVarL.q(), iVar.b(), iVar.c(), xVarL.s(), Authenticator.RequestorType.PROXY);
                } else {
                    String strH = xVarL.h();
                    l.d(proxyB, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strH, b(proxyB, xVarL, tVarC), xVarL.m(), xVarL.q(), iVar.b(), iVar.c(), xVarL.s(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    l.d(userName, "auth.userName");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    l.d(password, "auth.password");
                    String strA = q.a(userName, new String(password), iVar.a());
                    d0.a aVarI = d0VarJ.i();
                    aVarI.e(str, strA);
                    return aVarI.b();
                }
            }
        }
        return null;
    }

    public /* synthetic */ b(t tVar, int i, g gVar) {
        this((i & 1) != 0 ? t.a : tVar);
    }
}
