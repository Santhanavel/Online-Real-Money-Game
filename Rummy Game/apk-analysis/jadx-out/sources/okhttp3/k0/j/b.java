package okhttp3.k0.j;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.o;
import kotlin.u.d.l;
import okhttp3.Protocol;
import okhttp3.k0.j.i.i;
import okhttp3.k0.j.i.j;
import okhttp3.k0.j.i.k;

/* JADX INFO: compiled from: AndroidPlatform.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends h {
    private static final boolean f;
    public static final a g = new a(null);
    private final List<k> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final okhttp3.k0.j.i.h f6718e;

    /* JADX INFO: compiled from: AndroidPlatform.kt */
    public static final class a {
        private a() {
        }

        public final h a() {
            if (b()) {
                return new b();
            }
            return null;
        }

        public final boolean b() {
            return b.f;
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: okhttp3.k0.j.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidPlatform.kt */
    public static final class C0410b implements okhttp3.k0.l.e {
        private final X509TrustManager a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f6719b;

        public C0410b(X509TrustManager x509TrustManager, Method method) {
            l.e(x509TrustManager, "trustManager");
            l.e(method, "findByIssuerAndSignatureMethod");
            this.a = x509TrustManager;
            this.f6719b = method;
        }

        @Override // okhttp3.k0.l.e
        public X509Certificate a(X509Certificate x509Certificate) {
            l.e(x509Certificate, "cert");
            try {
                Object objInvoke = this.f6719b.invoke(this.a, x509Certificate);
                if (objInvoke != null) {
                    return ((TrustAnchor) objInvoke).getTrustedCert();
                }
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
            } catch (IllegalAccessException e2) {
                throw new AssertionError("unable to get issues and signature", e2);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0410b)) {
                return false;
            }
            C0410b c0410b = (C0410b) obj;
            return l.a(this.a, c0410b.a) && l.a(this.f6719b, c0410b.f6719b);
        }

        public int hashCode() {
            X509TrustManager x509TrustManager = this.a;
            int iHashCode = (x509TrustManager != null ? x509TrustManager.hashCode() : 0) * 31;
            Method method = this.f6719b;
            return iHashCode + (method != null ? method.hashCode() : 0);
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.a + ", findByIssuerAndSignatureMethod=" + this.f6719b + ")";
        }
    }

    static {
        int i;
        boolean z = true;
        if (h.c.h() && (i = Build.VERSION.SDK_INT) < 30) {
            if (!(i >= 21)) {
                throw new IllegalStateException(("Expected Android API level 21+ but was " + Build.VERSION.SDK_INT).toString());
            }
        } else {
            z = false;
        }
        f = z;
    }

    public b() {
        List listL = o.l(okhttp3.k0.j.i.l.a.b(okhttp3.k0.j.i.l.h, null, 1, null), new j(okhttp3.k0.j.i.f.g.d()), new j(i.f6733b.a()), new j(okhttp3.k0.j.i.g.f6731b.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL) {
            if (((k) obj).isSupported()) {
                arrayList.add(obj);
            }
        }
        this.d = arrayList;
        this.f6718e = okhttp3.k0.j.i.h.d.a();
    }

    @Override // okhttp3.k0.j.h
    public okhttp3.k0.l.c c(X509TrustManager x509TrustManager) {
        l.e(x509TrustManager, "trustManager");
        okhttp3.k0.j.i.b bVarA = okhttp3.k0.j.i.b.d.a(x509TrustManager);
        return bVarA != null ? bVarA : super.c(x509TrustManager);
    }

    @Override // okhttp3.k0.j.h
    public okhttp3.k0.l.e d(X509TrustManager x509TrustManager) {
        l.e(x509TrustManager, "trustManager");
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            l.d(declaredMethod, "method");
            declaredMethod.setAccessible(true);
            return new C0410b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.d(x509TrustManager);
        }
    }

    @Override // okhttp3.k0.j.h
    public void e(SSLSocket sSLSocket, String str, List<Protocol> list) {
        Object next;
        l.e(sSLSocket, "sslSocket");
        l.e(list, "protocols");
        Iterator<T> it = this.d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((k) next).a(sSLSocket));
        k kVar = (k) next;
        if (kVar != null) {
            kVar.c(sSLSocket, str, list);
        }
    }

    @Override // okhttp3.k0.j.h
    public void f(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        l.e(socket, "socket");
        l.e(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            throw new IOException("Exception in connect", e2);
        }
    }

    @Override // okhttp3.k0.j.h
    public String h(SSLSocket sSLSocket) {
        Object next;
        l.e(sSLSocket, "sslSocket");
        Iterator<T> it = this.d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((k) next).a(sSLSocket));
        k kVar = (k) next;
        if (kVar != null) {
            return kVar.b(sSLSocket);
        }
        return null;
    }

    @Override // okhttp3.k0.j.h
    public Object i(String str) {
        l.e(str, "closer");
        return this.f6718e.a(str);
    }

    @Override // okhttp3.k0.j.h
    public boolean j(String str) {
        l.e(str, "hostname");
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
        }
        if (i < 23) {
            return true;
        }
        NetworkSecurityPolicy networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        l.d(networkSecurityPolicy, "NetworkSecurityPolicy.getInstance()");
        return networkSecurityPolicy.isCleartextTrafficPermitted();
    }

    @Override // okhttp3.k0.j.h
    public void m(String str, Object obj) {
        l.e(str, "message");
        if (this.f6718e.b(obj)) {
            return;
        }
        h.l(this, str, 5, null, 4, null);
    }
}
