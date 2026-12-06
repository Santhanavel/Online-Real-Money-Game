package in.juspay.vies;

import android.annotation.SuppressLint;
import androidx.annotation.Keep;
import in.juspay.hypersdk.core.PaymentUtils;
import in.juspay.hypersdk.utils.network.JuspaySSLSocketFactory;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Set;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes3.dex */
public class VIESSocketFactory extends JuspaySSLSocketFactory {
    private final SSLSocketFactory a;

    class CustomX509TrustManager implements X509TrustManager {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private X509TrustManager f5750b;
        private Set<String> c;

        CustomX509TrustManager(X509TrustManager x509TrustManager, Set<String> set) {
            this.f5750b = x509TrustManager;
            this.c = set;
        }

        @Override // javax.net.ssl.X509TrustManager
        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            this.f5750b.checkClientTrusted(x509CertificateArr, str);
        }

        @Override // javax.net.ssl.X509TrustManager
        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            this.f5750b.checkServerTrusted(x509CertificateArr, str);
            if (!PaymentUtils.validatePinning(x509CertificateArr, this.c)) {
                throw new CertificateException("SSL Pinning failed");
            }
        }

        @Keep
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, String str2) throws CertificateException {
            checkServerTrusted(x509CertificateArr, str);
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return this.f5750b.getAcceptedIssuers();
        }
    }

    public VIESSocketFactory(Set<String> set) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
        SSLContext sSLContext = SSLContext.getInstance("SSL");
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        sSLContext.init(null, new TrustManager[]{new CustomX509TrustManager((X509TrustManager) trustManagerFactory.getTrustManagers()[0], set)}, new SecureRandom());
        this.a = sSLContext.getSocketFactory();
    }

    public SSLSocketFactory a() {
        return this.a;
    }
}
