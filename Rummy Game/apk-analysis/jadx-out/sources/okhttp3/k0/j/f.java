package okhttp3.k0.j;

import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.text.o;
import kotlin.u.d.l;
import okhttp3.Protocol;

/* JADX INFO: compiled from: Jdk9Platform.kt */
/* JADX INFO: loaded from: classes4.dex */
public class f extends h {
    private static final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f6724e = new a(0 == true ? 1 : 0);

    /* JADX INFO: compiled from: Jdk9Platform.kt */
    public static final class a {
        private a() {
        }

        public final f a() {
            if (b()) {
                return new f();
            }
            return null;
        }

        public final boolean b() {
            return f.d;
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String property = System.getProperty("java.specification.version");
        Integer numI = property != null ? o.i(property) : null;
        boolean z = true;
        if (numI == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
            } catch (NoSuchMethodException unused) {
                z = false;
            }
        } else if (numI.intValue() < 9) {
            z = false;
        }
        d = z;
    }

    @Override // okhttp3.k0.j.h
    public void e(SSLSocket sSLSocket, String str, List<Protocol> list) {
        l.e(sSLSocket, "sslSocket");
        l.e(list, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        List<String> listB = h.c.b(list);
        l.d(sSLParameters, "sslParameters");
        Object[] array = listB.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        sSLParameters.setApplicationProtocols((String[]) array);
        sSLSocket.setSSLParameters(sSLParameters);
    }

    @Override // okhttp3.k0.j.h
    public String h(SSLSocket sSLSocket) {
        l.e(sSLSocket, "sslSocket");
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol == null) {
                return null;
            }
            if (applicationProtocol.hashCode() == 0 && applicationProtocol.equals("")) {
                return null;
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
