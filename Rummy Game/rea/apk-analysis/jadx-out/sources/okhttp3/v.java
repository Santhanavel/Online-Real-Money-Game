package okhttp3;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: Handshake.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f6764e = new a(null);
    private final kotlin.f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TlsVersion f6765b;
    private final j c;
    private final List<Certificate> d;

    /* JADX INFO: compiled from: Handshake.kt */
    public static final class a {

        /* JADX INFO: renamed from: okhttp3.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Handshake.kt */
        static final class C0414a extends kotlin.u.d.m implements kotlin.u.c.a<List<? extends Certificate>> {
            final /* synthetic */ List a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0414a(List list) {
                super(0);
                this.a = list;
            }

            @Override // kotlin.u.c.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<Certificate> c() {
                return this.a;
            }
        }

        /* JADX INFO: compiled from: Handshake.kt */
        static final class b extends kotlin.u.d.m implements kotlin.u.c.a<List<? extends Certificate>> {
            final /* synthetic */ List a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(List list) {
                super(0);
                this.a = list;
            }

            @Override // kotlin.u.c.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<Certificate> c() {
                return this.a;
            }
        }

        private a() {
        }

        private final List<Certificate> c(Certificate[] certificateArr) {
            return certificateArr != null ? okhttp3.k0.c.t((Certificate[]) Arrays.copyOf(certificateArr, certificateArr.length)) : kotlin.collections.o.i();
        }

        public final v a(SSLSession sSLSession) throws IOException {
            List<Certificate> listI;
            kotlin.u.d.l.e(sSLSession, "$this$handshake");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null".toString());
            }
            int iHashCode = cipherSuite.hashCode();
            if (iHashCode == 1019404634 ? cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") : iHashCode == 1208658923 && cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == " + cipherSuite);
            }
            j jVarB = j.f6676t.b(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null".toString());
            }
            if (kotlin.u.d.l.a("NONE", protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            TlsVersion tlsVersionA = TlsVersion.Companion.a(protocol);
            try {
                listI = c(sSLSession.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                listI = kotlin.collections.o.i();
            }
            return new v(tlsVersionA, jVarB, c(sSLSession.getLocalCertificates()), new b(listI));
        }

        public final v b(TlsVersion tlsVersion, j jVar, List<? extends Certificate> list, List<? extends Certificate> list2) {
            kotlin.u.d.l.e(tlsVersion, "tlsVersion");
            kotlin.u.d.l.e(jVar, "cipherSuite");
            kotlin.u.d.l.e(list, "peerCertificates");
            kotlin.u.d.l.e(list2, "localCertificates");
            return new v(tlsVersion, jVar, okhttp3.k0.c.Q(list2), new C0414a(okhttp3.k0.c.Q(list)));
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: Handshake.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.a<List<? extends Certificate>> {
        final /* synthetic */ kotlin.u.c.a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(kotlin.u.c.a aVar) {
            super(0);
            this.a = aVar;
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Certificate> c() {
            try {
                return (List) this.a.c();
            } catch (SSLPeerUnverifiedException unused) {
                return kotlin.collections.o.i();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v(TlsVersion tlsVersion, j jVar, List<? extends Certificate> list, kotlin.u.c.a<? extends List<? extends Certificate>> aVar) {
        kotlin.u.d.l.e(tlsVersion, "tlsVersion");
        kotlin.u.d.l.e(jVar, "cipherSuite");
        kotlin.u.d.l.e(list, "localCertificates");
        kotlin.u.d.l.e(aVar, "peerCertificatesFn");
        this.f6765b = tlsVersion;
        this.c = jVar;
        this.d = list;
        this.a = kotlin.h.a(new b(aVar));
    }

    private final String b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        kotlin.u.d.l.d(type, "type");
        return type;
    }

    public final j a() {
        return this.c;
    }

    public final List<Certificate> c() {
        return this.d;
    }

    public final List<Certificate> d() {
        return (List) this.a.getValue();
    }

    public final TlsVersion e() {
        return this.f6765b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (vVar.f6765b == this.f6765b && kotlin.u.d.l.a(vVar.c, this.c) && kotlin.u.d.l.a(vVar.d(), d()) && kotlin.u.d.l.a(vVar.d, this.d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f6765b.hashCode()) * 31) + this.c.hashCode()) * 31) + d().hashCode()) * 31) + this.d.hashCode();
    }

    public String toString() {
        List<Certificate> listD = d();
        ArrayList arrayList = new ArrayList(kotlin.collections.p.r(listD, 10));
        Iterator<T> it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(b((Certificate) it.next()));
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Handshake{");
        sb.append("tlsVersion=");
        sb.append(this.f6765b);
        sb.append(' ');
        sb.append("cipherSuite=");
        sb.append(this.c);
        sb.append(' ');
        sb.append("peerCertificates=");
        sb.append(string);
        sb.append(' ');
        sb.append("localCertificates=");
        List<Certificate> list = this.d;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.p.r(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(b((Certificate) it2.next()));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
