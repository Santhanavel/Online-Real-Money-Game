package okhttp3.k0.j;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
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

/* JADX INFO: compiled from: Android10Platform.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f6717e;
    public static final C0409a f = new C0409a(null);
    private final List<k> d;

    /* JADX INFO: renamed from: okhttp3.k0.j.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Android10Platform.kt */
    public static final class C0409a {
        private C0409a() {
        }

        public final h a() {
            if (b()) {
                return new a();
            }
            return null;
        }

        public final boolean b() {
            return a.f6717e;
        }

        public /* synthetic */ C0409a(kotlin.u.d.g gVar) {
            this();
        }
    }

    static {
        f6717e = h.c.h() && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        List listL = o.l(okhttp3.k0.j.i.a.a.a(), new j(okhttp3.k0.j.i.f.g.d()), new j(i.f6733b.a()), new j(okhttp3.k0.j.i.g.f6731b.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL) {
            if (((k) obj).isSupported()) {
                arrayList.add(obj);
            }
        }
        this.d = arrayList;
    }

    @Override // okhttp3.k0.j.h
    public okhttp3.k0.l.c c(X509TrustManager x509TrustManager) {
        l.e(x509TrustManager, "trustManager");
        okhttp3.k0.j.i.b bVarA = okhttp3.k0.j.i.b.d.a(x509TrustManager);
        return bVarA != null ? bVarA : super.c(x509TrustManager);
    }

    @Override // okhttp3.k0.j.h
    public void e(SSLSocket sSLSocket, String str, List<? extends Protocol> list) {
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
    @SuppressLint({"NewApi"})
    public boolean j(String str) {
        l.e(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
