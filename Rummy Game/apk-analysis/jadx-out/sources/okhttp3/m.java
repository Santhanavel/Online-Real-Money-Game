package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: ConnectionSpec.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final j[] f6755e = {j.q, j.r, j.s, j.k, j.m, j.l, j.n, j.p, j.o};
    private static final j[] f = {j.q, j.r, j.s, j.k, j.m, j.l, j.n, j.p, j.o, j.i, j.j, j.g, j.h, j.f6675e, j.f, j.d};
    public static final m g;
    public static final m h;
    public static final m i;
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6756b;
    private final String[] c;
    private final String[] d;

    /* JADX INFO: compiled from: ConnectionSpec.kt */
    public static final class a {
        private boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String[] f6757b;
        private String[] c;
        private boolean d;

        public a(boolean z) {
            this.a = z;
        }

        public final m a() {
            return new m(this.a, this.d, this.f6757b, this.c);
        }

        public final a b(String... strArr) throws CloneNotSupportedException {
            kotlin.u.d.l.e(strArr, "cipherSuites");
            if (!this.a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
            }
            if (!(!(strArr.length == 0))) {
                throw new IllegalArgumentException("At least one cipher suite is required".toString());
            }
            Object objClone = strArr.clone();
            if (objClone == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            this.f6757b = (String[]) objClone;
            return this;
        }

        public final a c(j... jVarArr) throws CloneNotSupportedException {
            kotlin.u.d.l.e(jVarArr, "cipherSuites");
            if (!this.a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
            }
            ArrayList arrayList = new ArrayList(jVarArr.length);
            for (j jVar : jVarArr) {
                arrayList.add(jVar.c());
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            b((String[]) Arrays.copyOf(strArr, strArr.length));
            return this;
        }

        public final a d(boolean z) {
            if (!this.a) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
            }
            this.d = z;
            return this;
        }

        public final a e(String... strArr) throws CloneNotSupportedException {
            kotlin.u.d.l.e(strArr, "tlsVersions");
            if (!this.a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
            }
            if (!(!(strArr.length == 0))) {
                throw new IllegalArgumentException("At least one TLS version is required".toString());
            }
            Object objClone = strArr.clone();
            if (objClone == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            this.c = (String[]) objClone;
            return this;
        }

        public final a f(TlsVersion... tlsVersionArr) throws CloneNotSupportedException {
            kotlin.u.d.l.e(tlsVersionArr, "tlsVersions");
            if (!this.a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
            }
            ArrayList arrayList = new ArrayList(tlsVersionArr.length);
            for (TlsVersion tlsVersion : tlsVersionArr) {
                arrayList.add(tlsVersion.javaName());
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            e((String[]) Arrays.copyOf(strArr, strArr.length));
            return this;
        }

        public a(m mVar) {
            kotlin.u.d.l.e(mVar, "connectionSpec");
            this.a = mVar.f();
            this.f6757b = mVar.c;
            this.c = mVar.d;
            this.d = mVar.h();
        }
    }

    static {
        a aVar = new a(true);
        j[] jVarArr = f6755e;
        aVar.c((j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        aVar.f(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2);
        aVar.d(true);
        aVar.a();
        a aVar2 = new a(true);
        j[] jVarArr2 = f;
        aVar2.c((j[]) Arrays.copyOf(jVarArr2, jVarArr2.length));
        aVar2.f(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2);
        aVar2.d(true);
        g = aVar2.a();
        a aVar3 = new a(true);
        j[] jVarArr3 = f;
        aVar3.c((j[]) Arrays.copyOf(jVarArr3, jVarArr3.length));
        aVar3.f(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0);
        aVar3.d(true);
        h = aVar3.a();
        i = new a(false).a();
    }

    public m(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.f6756b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    private final m g(SSLSocket sSLSocket, boolean z) throws CloneNotSupportedException {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        if (this.c != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            kotlin.u.d.l.d(enabledCipherSuites2, "sslSocket.enabledCipherSuites");
            enabledCipherSuites = okhttp3.k0.c.B(enabledCipherSuites2, this.c, j.f6676t.c());
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (this.d != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            kotlin.u.d.l.d(enabledProtocols2, "sslSocket.enabledProtocols");
            enabledProtocols = okhttp3.k0.c.B(enabledProtocols2, this.d, kotlin.s.b.b());
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        kotlin.u.d.l.d(supportedCipherSuites, "supportedCipherSuites");
        int iU = okhttp3.k0.c.u(supportedCipherSuites, "TLS_FALLBACK_SCSV", j.f6676t.c());
        if (z && iU != -1) {
            kotlin.u.d.l.d(enabledCipherSuites, "cipherSuitesIntersection");
            String str = supportedCipherSuites[iU];
            kotlin.u.d.l.d(str, "supportedCipherSuites[indexOfFallbackScsv]");
            enabledCipherSuites = okhttp3.k0.c.l(enabledCipherSuites, str);
        }
        a aVar = new a(this);
        kotlin.u.d.l.d(enabledCipherSuites, "cipherSuitesIntersection");
        aVar.b((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        kotlin.u.d.l.d(enabledProtocols, "tlsVersionsIntersection");
        aVar.e((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length));
        return aVar.a();
    }

    public final void c(SSLSocket sSLSocket, boolean z) throws CloneNotSupportedException {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        m mVarG = g(sSLSocket, z);
        if (mVarG.i() != null) {
            sSLSocket.setEnabledProtocols(mVarG.d);
        }
        if (mVarG.d() != null) {
            sSLSocket.setEnabledCipherSuites(mVarG.c);
        }
    }

    public final List<j> d() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(j.f6676t.b(str));
        }
        return kotlin.collections.w.a0(arrayList);
    }

    public final boolean e(SSLSocket sSLSocket) {
        kotlin.u.d.l.e(sSLSocket, "socket");
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !okhttp3.k0.c.r(strArr, sSLSocket.getEnabledProtocols(), kotlin.s.b.b())) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || okhttp3.k0.c.r(strArr2, sSLSocket.getEnabledCipherSuites(), j.f6676t.c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z = this.a;
        m mVar = (m) obj;
        if (z != mVar.a) {
            return false;
        }
        return !z || (Arrays.equals(this.c, mVar.c) && Arrays.equals(this.d, mVar.d) && this.f6756b == mVar.f6756b);
    }

    public final boolean f() {
        return this.a;
    }

    public final boolean h() {
        return this.f6756b;
    }

    public int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f6756b ? 1 : 0);
    }

    public final List<TlsVersion> i() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(TlsVersion.Companion.a(str));
        }
        return kotlin.collections.w.a0(arrayList);
    }

    public String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(d(), "[all enabled]") + ", tlsVersions=" + Objects.toString(i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f6756b + ')';
    }
}
