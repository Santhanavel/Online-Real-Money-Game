package okhttp3.k0.j.i;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.text.p;
import okhttp3.Protocol;

/* JADX INFO: compiled from: AndroidSocketAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
public class f implements k {
    private static final j.a f;
    public static final a g;
    private final Method a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f6729b;
    private final Method c;
    private final Method d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class<? super SSLSocket> f6730e;

    /* JADX INFO: compiled from: AndroidSocketAdapter.kt */
    public static final class a {

        /* JADX INFO: renamed from: okhttp3.k0.j.i.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidSocketAdapter.kt */
        public static final class C0412a implements j.a {
            final /* synthetic */ String a;

            C0412a(String str) {
                this.a = str;
            }

            @Override // okhttp3.k0.j.i.j.a
            public boolean a(SSLSocket sSLSocket) {
                kotlin.u.d.l.e(sSLSocket, "sslSocket");
                String name = sSLSocket.getClass().getName();
                kotlin.u.d.l.d(name, "sslSocket.javaClass.name");
                return p.B(name, this.a + '.', false, 2, null);
            }

            @Override // okhttp3.k0.j.i.j.a
            public k b(SSLSocket sSLSocket) {
                kotlin.u.d.l.e(sSLSocket, "sslSocket");
                return f.g.b(sSLSocket.getClass());
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final f b(Class<? super SSLSocket> cls) {
            Class<? super SSLSocket> superclass = cls;
            while (superclass != null && (!kotlin.u.d.l.a(superclass.getSimpleName(), "OpenSSLSocketImpl"))) {
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            kotlin.u.d.l.c(superclass);
            return new f(superclass);
        }

        public final j.a c(String str) {
            kotlin.u.d.l.e(str, "packageName");
            return new C0412a(str);
        }

        public final j.a d() {
            return f.f;
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    static {
        a aVar = new a(null);
        g = aVar;
        f = aVar.c("com.google.android.gms.org.conscrypt");
    }

    public f(Class<? super SSLSocket> cls) throws NoSuchMethodException {
        kotlin.u.d.l.e(cls, "sslSocketClass");
        this.f6730e = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        kotlin.u.d.l.d(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.a = declaredMethod;
        this.f6729b = this.f6730e.getMethod("setHostname", String.class);
        this.c = this.f6730e.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.d = this.f6730e.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // okhttp3.k0.j.i.k
    public boolean a(SSLSocket sSLSocket) {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        return this.f6730e.isInstance(sSLSocket);
    }

    @Override // okhttp3.k0.j.i.k
    public String b(SSLSocket sSLSocket) {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        if (!a(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.c.invoke(sSLSocket, new Object[0]);
            if (bArr == null) {
                return null;
            }
            Charset charset = StandardCharsets.UTF_8;
            kotlin.u.d.l.d(charset, "StandardCharsets.UTF_8");
            return new String(bArr, charset);
        } catch (IllegalAccessException e2) {
            throw new AssertionError(e2);
        } catch (NullPointerException e3) {
            if (kotlin.u.d.l.a(e3.getMessage(), "ssl == null")) {
                return null;
            }
            throw e3;
        } catch (InvocationTargetException e4) {
            throw new AssertionError(e4);
        }
    }

    @Override // okhttp3.k0.j.i.k
    public void c(SSLSocket sSLSocket, String str, List<? extends Protocol> list) {
        kotlin.u.d.l.e(sSLSocket, "sslSocket");
        kotlin.u.d.l.e(list, "protocols");
        if (a(sSLSocket)) {
            try {
                this.a.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f6729b.invoke(sSLSocket, str);
                }
                this.d.invoke(sSLSocket, okhttp3.k0.j.h.c.c(list));
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (InvocationTargetException e3) {
                throw new AssertionError(e3);
            }
        }
    }

    @Override // okhttp3.k0.j.i.k
    public boolean isSupported() {
        return okhttp3.k0.j.b.g.b();
    }
}
