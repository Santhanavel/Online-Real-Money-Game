package okhttp3.k0.j.i;

import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;

/* JADX INFO: compiled from: DeferredSocketAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements k {
    private k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f6734b;

    /* JADX INFO: compiled from: DeferredSocketAdapter.kt */
    public interface a {
        boolean a(SSLSocket sSLSocket);

        k b(SSLSocket sSLSocket);
    }

    public j(a aVar) {
        kotlin.u.d.l.e(aVar, "socketAdapterFactory");
        this.f6734b = aVar;
    }

    private final synchronized k d(SSLSocket sSLSocket) {
        if (this.a == null && this.f6734b.a(sSLSocket)) {
            this.a = this.f6734b.b(sSLSocket);
        }
        return this.a;
    }

    @Override // okhttp3.k0.j.i.k
    public boolean a(SSLSocket sSLSocket) {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        return this.f6734b.a(sSLSocket);
    }

    @Override // okhttp3.k0.j.i.k
    public String b(SSLSocket sSLSocket) {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        k kVarD = d(sSLSocket);
        if (kVarD != null) {
            return kVarD.b(sSLSocket);
        }
        return null;
    }

    @Override // okhttp3.k0.j.i.k
    public void c(SSLSocket sSLSocket, String str, List<? extends Protocol> list) {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        kotlin.u.d.l.e(list, "protocols");
        k kVarD = d(sSLSocket);
        if (kVarD != null) {
            kVarD.c(sSLSocket, str, list);
        }
    }

    @Override // okhttp3.k0.j.i.k
    public boolean isSupported() {
        return true;
    }
}
