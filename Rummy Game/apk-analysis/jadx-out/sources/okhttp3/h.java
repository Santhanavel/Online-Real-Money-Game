package okhttp3;

import com.xiaomi.mipush.sdk.Constants;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: CertificatePinner.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    private final Set<c> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final okhttp3.k0.l.c f6599b;
    public static final b d = new b(null);
    public static final h c = new a().a();

    /* JADX INFO: compiled from: CertificatePinner.kt */
    public static final class a {
        private final List<c> a = new ArrayList();

        /* JADX WARN: Multi-variable type inference failed */
        public final h a() {
            return new h(kotlin.collections.w.d0(this.a), null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: CertificatePinner.kt */
    public static final class b {
        private b() {
        }

        public final String a(Certificate certificate) {
            kotlin.u.d.l.e(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
            }
            return "sha256/" + c((X509Certificate) certificate).a();
        }

        public final f2.i b(X509Certificate x509Certificate) {
            kotlin.u.d.l.e(x509Certificate, "$this$sha1Hash");
            f2.i.a aVar = f2.i.f5612e;
            PublicKey publicKey = x509Certificate.getPublicKey();
            kotlin.u.d.l.d(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            kotlin.u.d.l.d(encoded, "publicKey.encoded");
            return f2.i.a.g(aVar, encoded, 0, 0, 3, null).t();
        }

        public final f2.i c(X509Certificate x509Certificate) {
            kotlin.u.d.l.e(x509Certificate, "$this$sha256Hash");
            f2.i.a aVar = f2.i.f5612e;
            PublicKey publicKey = x509Certificate.getPublicKey();
            kotlin.u.d.l.d(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            kotlin.u.d.l.d(encoded, "publicKey.encoded");
            return f2.i.a.g(aVar, encoded, 0, 0, 3, null).u();
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: CertificatePinner.kt */
    public static final class c {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f6600b;
        private final f2.i c;

        public final f2.i a() {
            return this.c;
        }

        public final String b() {
            return this.f6600b;
        }

        /* JADX WARN: Failed to inline method: kotlin.text.g.s(java.lang.String, int, java.lang.String, int, int, boolean, int, java.lang.Object):boolean */
        /* JADX WARN: Unknown register number '(r12v0 java.lang.String)' in method call: kotlin.text.g.s(java.lang.String, int, java.lang.String, int, int, boolean, int, java.lang.Object):boolean */
        public final boolean c(String str) {
            kotlin.u.d.l.e(str, "hostname");
            if (kotlin.text.p.B(this.a, "**.", false, 2, null)) {
                int length = this.a.length() - 3;
                int length2 = str.length() - length;
                if (!kotlin.text.p.r(str, str.length() - length, this.a, 3, length, (str & 16) != 0 ? false : false)) {
                    return false;
                }
                if (length2 != 0 && str.charAt(length2 - 1) != '.') {
                    return false;
                }
            } else {
                if (!kotlin.text.p.B(this.a, "*.", false, 2, null)) {
                    return kotlin.u.d.l.a(str, this.a);
                }
                int length3 = this.a.length() - 1;
                int length4 = str.length() - length3;
                if (!kotlin.text.g.s(str, str.length() - length3, this.a, 1, length3, false, 16, null) || kotlin.text.q.V(str, '.', length4 - 1, false, 4, null) != -1) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return ((kotlin.u.d.l.a(this.a, cVar.a) ^ true) || (kotlin.u.d.l.a(this.f6600b, cVar.f6600b) ^ true) || (kotlin.u.d.l.a(this.c, cVar.c) ^ true)) ? false : true;
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + this.f6600b.hashCode()) * 31) + this.c.hashCode();
        }

        public String toString() {
            return this.f6600b + '/' + this.c.a();
        }
    }

    /* JADX INFO: compiled from: CertificatePinner.kt */
    static final class d extends kotlin.u.d.m implements kotlin.u.c.a<List<? extends X509Certificate>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f6601b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(List list, String str) {
            super(0);
            this.f6601b = list;
            this.c = str;
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<X509Certificate> c() {
            List<Certificate> listA;
            okhttp3.k0.l.c cVarD = h.this.d();
            if (cVarD == null || (listA = cVarD.a(this.f6601b, this.c)) == null) {
                listA = this.f6601b;
            }
            ArrayList arrayList = new ArrayList(kotlin.collections.p.r(listA, 10));
            for (Certificate certificate : listA) {
                if (certificate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public h(Set<c> set, okhttp3.k0.l.c cVar) {
        kotlin.u.d.l.e(set, "pins");
        this.a = set;
        this.f6599b = cVar;
    }

    public final void a(String str, List<? extends Certificate> list) throws SSLPeerUnverifiedException {
        kotlin.u.d.l.e(str, "hostname");
        kotlin.u.d.l.e(list, "peerCertificates");
        b(str, new d(list, str));
    }

    public final void b(String str, kotlin.u.c.a<? extends List<? extends X509Certificate>> aVar) throws SSLPeerUnverifiedException {
        kotlin.u.d.l.e(str, "hostname");
        kotlin.u.d.l.e(aVar, "cleanedPeerCertificatesFn");
        List<c> listC = c(str);
        if (listC.isEmpty()) {
            return;
        }
        List<? extends X509Certificate> listC2 = aVar.c();
        for (X509Certificate x509Certificate : listC2) {
            f2.i iVarC = null;
            f2.i iVarB = null;
            for (c cVar : listC) {
                String strB = cVar.b();
                int iHashCode = strB.hashCode();
                if (iHashCode != -903629273) {
                    if (iHashCode != 3528965 || !strB.equals("sha1")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + cVar.b());
                    }
                    if (iVarB == null) {
                        iVarB = d.b(x509Certificate);
                    }
                    if (kotlin.u.d.l.a(cVar.a(), iVarB)) {
                        return;
                    }
                } else {
                    if (!strB.equals("sha256")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + cVar.b());
                    }
                    if (iVarC == null) {
                        iVarC = d.c(x509Certificate);
                    }
                    if (kotlin.u.d.l.a(cVar.a(), iVarC)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : listC2) {
            sb.append("\n    ");
            sb.append(d.a(x509Certificate2));
            sb.append(": ");
            Principal subjectDN = x509Certificate2.getSubjectDN();
            kotlin.u.d.l.d(subjectDN, "element.subjectDN");
            sb.append(subjectDN.getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        for (c cVar2 : listC) {
            sb.append("\n    ");
            sb.append(cVar2);
        }
        String string = sb.toString();
        kotlin.u.d.l.d(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    public final List<c> c(String str) {
        kotlin.u.d.l.e(str, "hostname");
        Set<c> set = this.a;
        List<c> listI = kotlin.collections.o.i();
        for (Object obj : set) {
            if (((c) obj).c(str)) {
                if (listI.isEmpty()) {
                    listI = new ArrayList<>();
                }
                if (listI == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<T>");
                }
                kotlin.u.d.b0.b(listI).add(obj);
            }
        }
        return listI;
    }

    public final okhttp3.k0.l.c d() {
        return this.f6599b;
    }

    public final h e(okhttp3.k0.l.c cVar) {
        kotlin.u.d.l.e(cVar, "certificateChainCleaner");
        return kotlin.u.d.l.a(this.f6599b, cVar) ? this : new h(this.a, cVar);
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (kotlin.u.d.l.a(hVar.a, this.a) && kotlin.u.d.l.a(hVar.f6599b, this.f6599b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (1517 + this.a.hashCode()) * 41;
        okhttp3.k0.l.c cVar = this.f6599b;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    public /* synthetic */ h(Set set, okhttp3.k0.l.c cVar, int i, kotlin.u.d.g gVar) {
        this(set, (i & 2) != 0 ? null : cVar);
    }
}
