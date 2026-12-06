package okhttp3.k0.l;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import kotlin.u.d.g;
import kotlin.u.d.l;
import okhttp3.k0.j.h;

/* JADX INFO: compiled from: CertificateChainCleaner.kt */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static final a a = new a(null);

    /* JADX INFO: compiled from: CertificateChainCleaner.kt */
    public static final class a {
        private a() {
        }

        public final c a(X509TrustManager x509TrustManager) {
            l.e(x509TrustManager, "trustManager");
            return h.c.g().c(x509TrustManager);
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public abstract List<Certificate> a(List<? extends Certificate> list, String str) throws SSLPeerUnverifiedException;
}
