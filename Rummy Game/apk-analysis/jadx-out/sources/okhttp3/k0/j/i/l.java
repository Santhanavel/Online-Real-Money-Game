package okhttp3.k0.j.i;

import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: StandardAndroidSocketAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends f {
    public static final a h = new a(null);

    /* JADX INFO: compiled from: StandardAndroidSocketAdapter.kt */
    public static final class a {
        private a() {
        }

        public static /* synthetic */ k b(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return aVar.a(str);
        }

        public final k a(String str) {
            kotlin.u.d.l.e(str, "packageName");
            try {
                Class<?> cls = Class.forName(str + ".OpenSSLSocketImpl");
                if (cls == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocket>");
                }
                Class<?> cls2 = Class.forName(str + ".OpenSSLSocketFactoryImpl");
                if (cls2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocketFactory>");
                }
                Class<?> cls3 = Class.forName(str + ".SSLParametersImpl");
                kotlin.u.d.l.d(cls3, "paramsClass");
                return new l(cls, cls2, cls3);
            } catch (Exception e2) {
                okhttp3.k0.j.h.c.g().k("unable to load android socket classes", 5, e2);
                return null;
            }
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Class<? super SSLSocket> cls, Class<? super SSLSocketFactory> cls2, Class<?> cls3) {
        super(cls);
        kotlin.u.d.l.e(cls, "sslSocketClass");
        kotlin.u.d.l.e(cls2, "sslSocketFactoryClass");
        kotlin.u.d.l.e(cls3, "paramClass");
    }
}
