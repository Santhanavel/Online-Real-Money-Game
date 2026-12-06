package live.hms.video.c;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.u.d.l;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.i0;
import okhttp3.j0;

/* JADX INFO: compiled from: OkHttpFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static final h a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final TrustManager[] f6149b = {new a()};
    private static final c0 c = a.c();

    /* JADX INFO: compiled from: OkHttpFactory.kt */
    public static final class a implements X509TrustManager {
        a() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    private h() {
    }

    private final c0 c() throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContext = SSLContext.getInstance("SSL");
        sSLContext.init(null, f6149b, new SecureRandom());
        c0.a aVar = new c0.a();
        aVar.U(true);
        aVar.Q(12L, TimeUnit.SECONDS);
        aVar.j(true);
        aVar.k(true);
        aVar.e(11L, TimeUnit.SECONDS);
        aVar.T(11L, TimeUnit.SECONDS);
        aVar.X(11L, TimeUnit.SECONDS);
        SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
        l.d(socketFactory, "sslContext.socketFactory");
        aVar.W(socketFactory, (X509TrustManager) f6149b[0]);
        aVar.P(new HostnameVerifier() { // from class: live.hms.video.c.c
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return h.d(str, sSLSession);
            }
        });
        return aVar.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(String str, SSLSession sSLSession) {
        l.e(str, "$noName_0");
        l.e(sSLSession, "$noName_1");
        return true;
    }

    public final c0 a() {
        return c;
    }

    public final i0 e(String str, j0 j0Var) {
        l.e(str, "uri");
        l.e(j0Var, "listener");
        d0.a aVar = new d0.a();
        aVar.l(str);
        return c.z(aVar.b(), j0Var);
    }
}
