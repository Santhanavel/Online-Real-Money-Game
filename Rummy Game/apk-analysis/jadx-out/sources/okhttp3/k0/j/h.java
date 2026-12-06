package okhttp3.k0.j;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.p;
import kotlin.u.d.l;
import okhttp3.Protocol;
import okhttp3.c0;

/* JADX INFO: compiled from: Platform.kt */
/* JADX INFO: loaded from: classes4.dex */
public class h {
    private static volatile h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f6726b;
    public static final a c;

    /* JADX INFO: compiled from: Platform.kt */
    public static final class a {
        private a() {
        }

        private final h d() {
            okhttp3.k0.j.i.c.c.b();
            h hVarA = okhttp3.k0.j.a.f.a();
            if (hVarA != null) {
                return hVarA;
            }
            h hVarA2 = b.g.a();
            l.c(hVarA2);
            return hVarA2;
        }

        private final h e() {
            g gVarA;
            c cVarA;
            d dVarB;
            if (j() && (dVarB = d.f.b()) != null) {
                return dVarB;
            }
            if (i() && (cVarA = c.f.a()) != null) {
                return cVarA;
            }
            if (k() && (gVarA = g.f.a()) != null) {
                return gVarA;
            }
            f fVarA = f.f6724e.a();
            if (fVarA != null) {
                return fVarA;
            }
            h hVarA = e.i.a();
            return hVarA != null ? hVarA : new h();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final h f() {
            return h() ? d() : e();
        }

        private final boolean i() {
            Provider provider = Security.getProviders()[0];
            l.d(provider, "Security.getProviders()[0]");
            return l.a("BC", provider.getName());
        }

        private final boolean j() {
            Provider provider = Security.getProviders()[0];
            l.d(provider, "Security.getProviders()[0]");
            return l.a("Conscrypt", provider.getName());
        }

        private final boolean k() {
            Provider provider = Security.getProviders()[0];
            l.d(provider, "Security.getProviders()[0]");
            return l.a("OpenJSSE", provider.getName());
        }

        public final List<String> b(List<? extends Protocol> list) {
            l.e(list, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Protocol) obj) != Protocol.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(p.r(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Protocol) it.next()).toString());
            }
            return arrayList2;
        }

        public final byte[] c(List<? extends Protocol> list) {
            l.e(list, "protocols");
            f2.f fVar = new f2.f();
            for (String str : b(list)) {
                fVar.Q0(str.length());
                fVar.X0(str);
            }
            return fVar.A();
        }

        public final h g() {
            return h.a;
        }

        public final boolean h() {
            return l.a("Dalvik", System.getProperty("java.vm.name"));
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    static {
        a aVar = new a(null);
        c = aVar;
        a = aVar.f();
        f6726b = Logger.getLogger(c0.class.getName());
    }

    public static /* synthetic */ void l(h hVar, String str, int i, Throwable th, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
        if ((i2 & 2) != 0) {
            i = 4;
        }
        if ((i2 & 4) != 0) {
            th = null;
        }
        hVar.k(str, i, th);
    }

    public void b(SSLSocket sSLSocket) {
        l.e(sSLSocket, "sslSocket");
    }

    public okhttp3.k0.l.c c(X509TrustManager x509TrustManager) {
        l.e(x509TrustManager, "trustManager");
        return new okhttp3.k0.l.a(d(x509TrustManager));
    }

    public okhttp3.k0.l.e d(X509TrustManager x509TrustManager) {
        l.e(x509TrustManager, "trustManager");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        l.d(acceptedIssuers, "trustManager.acceptedIssuers");
        return new okhttp3.k0.l.b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void e(SSLSocket sSLSocket, String str, List<Protocol> list) {
        l.e(sSLSocket, "sslSocket");
        l.e(list, "protocols");
    }

    public void f(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        l.e(socket, "socket");
        l.e(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i);
    }

    public final String g() {
        return "OkHttp";
    }

    public String h(SSLSocket sSLSocket) {
        l.e(sSLSocket, "sslSocket");
        return null;
    }

    public Object i(String str) {
        l.e(str, "closer");
        if (f6726b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean j(String str) {
        l.e(str, "hostname");
        return true;
    }

    public void k(String str, int i, Throwable th) {
        l.e(str, "message");
        f6726b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void m(String str, Object obj) {
        l.e(str, "message");
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        k(str, 5, (Throwable) obj);
    }

    public SSLContext n() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        l.d(sSLContext, "SSLContext.getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory o(X509TrustManager x509TrustManager) {
        l.e(x509TrustManager, "trustManager");
        try {
            SSLContext sSLContextN = n();
            sSLContextN.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextN.getSocketFactory();
            l.d(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e2) {
            throw new AssertionError("No System TLS: " + e2, e2);
        }
    }

    public X509TrustManager p() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        l.d(trustManagerFactory, "factory");
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        l.c(trustManagers);
        if (trustManagers.length == 1 && (trustManagers[0] instanceof X509TrustManager)) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager != null) {
                return (X509TrustManager) trustManager;
            }
            throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected default trust managers: ");
        String string = Arrays.toString(trustManagers);
        l.d(string, "java.util.Arrays.toString(this)");
        sb.append(string);
        throw new IllegalStateException(sb.toString().toString());
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        l.d(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
