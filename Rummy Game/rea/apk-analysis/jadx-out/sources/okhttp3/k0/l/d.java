package okhttp3.k0.l;

import io.sentry.cache.EnvelopeCache;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.collections.o;
import kotlin.collections.w;
import kotlin.text.p;
import kotlin.text.q;
import kotlin.u.d.l;

/* JADX INFO: compiled from: OkHostnameVerifier.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements HostnameVerifier {
    public static final d a = new d();

    private d() {
    }

    private final List<String> b(X509Certificate x509Certificate, int i) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return o.i();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && !(!l.a(list.get(0), Integer.valueOf(i))) && (obj = list.get(1)) != null) {
                    if (obj == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return o.i();
        }
    }

    private final boolean d(String str, String str2) {
        if (!(str == null || str.length() == 0) && !p.B(str, ".", false, 2, null) && !p.n(str, "..", false, 2, null)) {
            if (!(str2 == null || str2.length() == 0) && !p.B(str2, ".", false, 2, null) && !p.n(str2, "..", false, 2, null)) {
                if (!p.n(str, ".", false, 2, null)) {
                    str = str + ".";
                }
                String str3 = str;
                if (!p.n(str2, ".", false, 2, null)) {
                    str2 = str2 + ".";
                }
                Locale locale = Locale.US;
                l.d(locale, "Locale.US");
                if (str2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase = str2.toLowerCase(locale);
                l.d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (!q.G(lowerCase, "*", false, 2, null)) {
                    return l.a(str3, lowerCase);
                }
                if (!p.B(lowerCase, "*.", false, 2, null) || q.Q(lowerCase, '*', 1, false, 4, null) != -1 || str3.length() < lowerCase.length() || l.a("*.", lowerCase)) {
                    return false;
                }
                if (lowerCase == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String strSubstring = lowerCase.substring(1);
                l.d(strSubstring, "(this as java.lang.String).substring(startIndex)");
                if (!p.n(str3, strSubstring, false, 2, null)) {
                    return false;
                }
                int length = str3.length() - strSubstring.length();
                return length <= 0 || q.V(str3, '.', length + (-1), false, 4, null) == -1;
            }
        }
        return false;
    }

    private final boolean e(String str, X509Certificate x509Certificate) {
        Locale locale = Locale.US;
        l.d(locale, "Locale.US");
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = str.toLowerCase(locale);
        l.d(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        List<String> listB = b(x509Certificate, 2);
        if ((listB instanceof Collection) && listB.isEmpty()) {
            return false;
        }
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            if (a.d(lowerCase, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    private final boolean f(String str, X509Certificate x509Certificate) {
        String strE = okhttp3.k0.a.e(str);
        List<String> listB = b(x509Certificate, 7);
        if ((listB instanceof Collection) && listB.isEmpty()) {
            return false;
        }
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            if (l.a(strE, okhttp3.k0.a.e((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    public final List<String> a(X509Certificate x509Certificate) {
        l.e(x509Certificate, "certificate");
        return w.R(b(x509Certificate, 7), b(x509Certificate, 2));
    }

    public final boolean c(String str, X509Certificate x509Certificate) {
        l.e(str, "host");
        l.e(x509Certificate, "certificate");
        return okhttp3.k0.c.f(str) ? f(str, x509Certificate) : e(str, x509Certificate);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        l.e(str, "host");
        l.e(sSLSession, EnvelopeCache.PREFIX_CURRENT_SESSION_FILE);
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            if (certificate != null) {
                return c(str, (X509Certificate) certificate);
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
        } catch (SSLException unused) {
            return false;
        }
    }
}
