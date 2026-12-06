package okhttp3.k0.j.i;

import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: compiled from: BouncyCastleSocketAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f6731b = new b(null);
    private static final j.a a = new a();

    /* JADX INFO: compiled from: BouncyCastleSocketAdapter.kt */
    public static final class a implements j.a {
        a() {
        }

        @Override // okhttp3.k0.j.i.j.a
        public boolean a(SSLSocket sSLSocket) {
            kotlin.u.d.l.e(sSLSocket, "sslSocket");
            return okhttp3.k0.j.c.f.b() && (sSLSocket instanceof BCSSLSocket);
        }

        @Override // okhttp3.k0.j.i.j.a
        public k b(SSLSocket sSLSocket) {
            kotlin.u.d.l.e(sSLSocket, "sslSocket");
            return new g();
        }
    }

    /* JADX INFO: compiled from: BouncyCastleSocketAdapter.kt */
    public static final class b {
        private b() {
        }

        public final j.a a() {
            return g.a;
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }
    }

    @Override // okhttp3.k0.j.i.k
    public boolean a(SSLSocket sSLSocket) {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        return sSLSocket instanceof BCSSLSocket;
    }

    @Override // okhttp3.k0.j.i.k
    public String b(SSLSocket sSLSocket) {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null || (applicationProtocol.hashCode() == 0 && applicationProtocol.equals(""))) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // okhttp3.k0.j.i.k
    public void c(SSLSocket sSLSocket, String str, List<? extends Protocol> list) {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        kotlin.u.d.l.e(list, "protocols");
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            kotlin.u.d.l.d(parameters, "sslParameters");
            Object[] array = okhttp3.k0.j.h.c.b(list).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            parameters.setApplicationProtocols((String[]) array);
            bCSSLSocket.setParameters(parameters);
        }
    }

    @Override // okhttp3.k0.j.i.k
    public boolean isSupported() {
        return okhttp3.k0.j.c.f.b();
    }
}
