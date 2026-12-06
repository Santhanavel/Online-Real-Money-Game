package okhttp3.k0.j.i;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: CloseGuard.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public static final a d = new a(null);
    private final Method a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f6732b;
    private final Method c;

    /* JADX INFO: compiled from: CloseGuard.kt */
    public static final class a {
        private a() {
        }

        public final h a() throws NoSuchMethodException {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                Method method4 = cls.getMethod("get", new Class[0]);
                method2 = cls.getMethod("open", String.class);
                method = cls.getMethod("warnIfOpen", new Class[0]);
                method3 = method4;
            } catch (Exception unused) {
                method = null;
                method2 = null;
            }
            return new h(method3, method2, method);
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    public h(Method method, Method method2, Method method3) {
        this.a = method;
        this.f6732b = method2;
        this.c = method3;
    }

    public final Object a(String str) {
        kotlin.u.d.l.e(str, "closer");
        Method method = this.a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, new Object[0]);
                Method method2 = this.f6732b;
                kotlin.u.d.l.c(method2);
                method2.invoke(objInvoke, str);
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final boolean b(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            Method method = this.c;
            kotlin.u.d.l.c(method);
            method.invoke(obj, new Object[0]);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
