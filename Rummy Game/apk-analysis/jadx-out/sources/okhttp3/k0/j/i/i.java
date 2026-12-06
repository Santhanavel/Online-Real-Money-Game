package okhttp3.k0.j.i;

import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: ConscryptSocketAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f6733b = new b(null);
    private static final j.a a = new a();

    /* JADX INFO: compiled from: ConscryptSocketAdapter.kt */
    public static final class a implements j.a {
        a() {
        }

        @Override // okhttp3.k0.j.i.j.a
        public boolean a(SSLSocket sSLSocket) {
            kotlin.u.d.l.e(sSLSocket, "sslSocket");
            return okhttp3.k0.j.d.f.c() && Conscrypt.isConscrypt(sSLSocket);
        }

        @Override // okhttp3.k0.j.i.j.a
        public k b(SSLSocket sSLSocket) {
            kotlin.u.d.l.e(sSLSocket, "sslSocket");
            return new i();
        }
    }

    /* JADX INFO: compiled from: ConscryptSocketAdapter.kt */
    public static final class b {
        private b() {
        }

        public final j.a a() {
            return i.a;
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }
    }

    @Override // okhttp3.k0.j.i.k
    public boolean a(SSLSocket sSLSocket) {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // okhttp3.k0.j.i.k
    public String b(SSLSocket sSLSocket) {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // okhttp3.k0.j.i.k
    public void c(SSLSocket sSLSocket, String str, List<? extends Protocol> list) {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        kotlin.u.d.l.e(list, "protocols");
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Object[] array = okhttp3.k0.j.h.c.b(list).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
        }
    }

    @Override // okhttp3.k0.j.i.k
    public boolean isSupported() {
        return okhttp3.k0.j.d.f.c();
    }
}
