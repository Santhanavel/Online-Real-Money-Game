package okhttp3.k0.j.i;

import android.annotation.SuppressLint;
import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;

/* JADX INFO: compiled from: Android10SocketAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"NewApi"})
public final class a implements k {
    public static final C0411a a = new C0411a(null);

    /* JADX INFO: renamed from: okhttp3.k0.j.i.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Android10SocketAdapter.kt */
    public static final class C0411a {
        private C0411a() {
        }

        public final k a() {
            if (b()) {
                return new a();
            }
            return null;
        }

        public final boolean b() {
            return okhttp3.k0.j.h.c.h() && Build.VERSION.SDK_INT >= 29;
        }

        public /* synthetic */ C0411a(kotlin.u.d.g gVar) {
            this();
        }
    }

    @Override // okhttp3.k0.j.i.k
    public boolean a(SSLSocket sSLSocket) {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // okhttp3.k0.j.i.k
    @SuppressLint({"NewApi"})
    public String b(SSLSocket sSLSocket) {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null || (applicationProtocol.hashCode() == 0 && applicationProtocol.equals(""))) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // okhttp3.k0.j.i.k
    @SuppressLint({"NewApi"})
    public void c(SSLSocket sSLSocket, String str, List<? extends Protocol> list) throws IOException {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        kotlin.u.d.l.e(list, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            kotlin.u.d.l.d(sSLParameters, "sslParameters");
            Object[] array = okhttp3.k0.j.h.c.b(list).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            sSLParameters.setApplicationProtocols((String[]) array);
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e2) {
            throw new IOException("Android internal error", e2);
        }
    }

    @Override // okhttp3.k0.j.i.k
    public boolean isSupported() {
        return a.b();
    }
}
