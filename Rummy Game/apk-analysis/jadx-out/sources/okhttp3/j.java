package okhttp3;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: CipherSuite.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public static final j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f6675e;
    public static final j f;
    public static final j g;
    public static final j h;
    public static final j i;
    public static final j j;
    public static final j k;
    public static final j l;
    public static final j m;
    public static final j n;
    public static final j o;
    public static final j p;
    public static final j q;
    public static final j r;
    public static final j s;
    private final String a;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b f6676t = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Comparator<String> f6674b = new a();
    private static final Map<String, j> c = new LinkedHashMap();

    /* JADX INFO: compiled from: CipherSuite.kt */
    public static final class a implements Comparator<String> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            kotlin.u.d.l.e(str, "a");
            kotlin.u.d.l.e(str2, "b");
            int iMin = Math.min(str.length(), str2.length());
            for (int i = 4; i < iMin; i++) {
                char cCharAt = str.charAt(i);
                char cCharAt2 = str2.charAt(i);
                if (cCharAt != cCharAt2) {
                    return kotlin.u.d.l.g(cCharAt, cCharAt2) < 0 ? -1 : 1;
                }
            }
            int length = str.length();
            int length2 = str2.length();
            if (length != length2) {
                return length < length2 ? -1 : 1;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: CipherSuite.kt */
    public static final class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final j d(String str, int i) {
            j jVar = new j(str, null);
            j.c.put(str, jVar);
            return jVar;
        }

        private final String e(String str) {
            if (kotlin.text.p.B(str, "TLS_", false, 2, null)) {
                StringBuilder sb = new StringBuilder();
                sb.append("SSL_");
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String strSubstring = str.substring(4);
                kotlin.u.d.l.d(strSubstring, "(this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring);
                return sb.toString();
            }
            if (!kotlin.text.p.B(str, "SSL_", false, 2, null)) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("TLS_");
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring2 = str.substring(4);
            kotlin.u.d.l.d(strSubstring2, "(this as java.lang.String).substring(startIndex)");
            sb2.append(strSubstring2);
            return sb2.toString();
        }

        public final synchronized j b(String str) {
            j jVar;
            kotlin.u.d.l.e(str, "javaName");
            jVar = (j) j.c.get(str);
            if (jVar == null) {
                jVar = (j) j.c.get(e(str));
                if (jVar == null) {
                    jVar = new j(str, null);
                }
                j.c.put(str, jVar);
            }
            return jVar;
        }

        public final Comparator<String> c() {
            return j.f6674b;
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }
    }

    static {
        f6676t.d("SSL_RSA_WITH_NULL_MD5", 1);
        f6676t.d("SSL_RSA_WITH_NULL_SHA", 2);
        f6676t.d("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
        f6676t.d("SSL_RSA_WITH_RC4_128_MD5", 4);
        f6676t.d("SSL_RSA_WITH_RC4_128_SHA", 5);
        f6676t.d("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
        f6676t.d("SSL_RSA_WITH_DES_CBC_SHA", 9);
        d = f6676t.d("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
        f6676t.d("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
        f6676t.d("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
        f6676t.d("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
        f6676t.d("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
        f6676t.d("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
        f6676t.d("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
        f6676t.d("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
        f6676t.d("SSL_DH_anon_WITH_RC4_128_MD5", 24);
        f6676t.d("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
        f6676t.d("SSL_DH_anon_WITH_DES_CBC_SHA", 26);
        f6676t.d("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
        f6676t.d("TLS_KRB5_WITH_DES_CBC_SHA", 30);
        f6676t.d("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
        f6676t.d("TLS_KRB5_WITH_RC4_128_SHA", 32);
        f6676t.d("TLS_KRB5_WITH_DES_CBC_MD5", 34);
        f6676t.d("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
        f6676t.d("TLS_KRB5_WITH_RC4_128_MD5", 36);
        f6676t.d("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
        f6676t.d("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
        f6676t.d("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
        f6676t.d("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
        f6675e = f6676t.d("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
        f6676t.d("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
        f6676t.d("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
        f6676t.d("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
        f = f6676t.d("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
        f6676t.d("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
        f6676t.d("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
        f6676t.d("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
        f6676t.d("TLS_RSA_WITH_NULL_SHA256", 59);
        f6676t.d("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
        f6676t.d("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
        f6676t.d("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
        f6676t.d("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
        f6676t.d("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
        f6676t.d("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
        f6676t.d("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
        f6676t.d("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
        f6676t.d("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);
        f6676t.d("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
        f6676t.d("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
        f6676t.d("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);
        f6676t.d("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);
        f6676t.d("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);
        f6676t.d("TLS_PSK_WITH_RC4_128_SHA", 138);
        f6676t.d("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);
        f6676t.d("TLS_PSK_WITH_AES_128_CBC_SHA", 140);
        f6676t.d("TLS_PSK_WITH_AES_256_CBC_SHA", 141);
        f6676t.d("TLS_RSA_WITH_SEED_CBC_SHA", 150);
        g = f6676t.d("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);
        h = f6676t.d("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
        f6676t.d("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);
        f6676t.d("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);
        f6676t.d("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);
        f6676t.d("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);
        f6676t.d("TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);
        f6676t.d("TLS_DH_anon_WITH_AES_256_GCM_SHA384", 167);
        f6676t.d("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
        f6676t.d("TLS_FALLBACK_SCSV", 22016);
        f6676t.d("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
        f6676t.d("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
        f6676t.d("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
        f6676t.d("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
        f6676t.d("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
        f6676t.d("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
        f6676t.d("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
        f6676t.d("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
        f6676t.d("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
        f6676t.d("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
        f6676t.d("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
        f6676t.d("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
        f6676t.d("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
        f6676t.d("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
        f6676t.d("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
        f6676t.d("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
        f6676t.d("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
        f6676t.d("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
        i = f6676t.d("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
        j = f6676t.d("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
        f6676t.d("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
        f6676t.d("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
        f6676t.d("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
        f6676t.d("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
        f6676t.d("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
        f6676t.d("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
        f6676t.d("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
        f6676t.d("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
        f6676t.d("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
        f6676t.d("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
        f6676t.d("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
        f6676t.d("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
        f6676t.d("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
        k = f6676t.d("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
        l = f6676t.d("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
        f6676t.d("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
        f6676t.d("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
        m = f6676t.d("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
        n = f6676t.d("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
        f6676t.d("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
        f6676t.d("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
        f6676t.d("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
        f6676t.d("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
        o = f6676t.d("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
        p = f6676t.d("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
        f6676t.d("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
        f6676t.d("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
        q = f6676t.d("TLS_AES_128_GCM_SHA256", 4865);
        r = f6676t.d("TLS_AES_256_GCM_SHA384", 4866);
        s = f6676t.d("TLS_CHACHA20_POLY1305_SHA256", 4867);
        f6676t.d("TLS_AES_128_CCM_SHA256", 4868);
        f6676t.d("TLS_AES_128_CCM_8_SHA256", 4869);
    }

    private j(String str) {
        this.a = str;
    }

    public final String c() {
        return this.a;
    }

    public String toString() {
        return this.a;
    }

    public /* synthetic */ j(String str, kotlin.u.d.g gVar) {
        this(str);
    }
}
