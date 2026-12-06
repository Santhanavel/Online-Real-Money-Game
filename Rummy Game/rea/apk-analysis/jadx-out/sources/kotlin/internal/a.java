package kotlin.internal;

import java.lang.reflect.Method;
import kotlin.collections.f;
import kotlin.u.d.l;

/* JADX INFO: compiled from: PlatformImplementations.kt */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: kotlin.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PlatformImplementations.kt */
    private static final class C0328a {
        public static final Method a;

        /* JADX WARN: Code duplicated, block: B:9:0x0035  */
        static {
            Method method;
            boolean z;
            Method[] methods = Throwable.class.getMethods();
            l.d(methods, "throwableMethods");
            int length = methods.length;
            int i = 0;
            int i2 = 0;
            do {
                if (i2 >= length) {
                    method = null;
                    break;
                }
                method = methods[i2];
                i2++;
                if (l.a(method.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    l.d(parameterTypes, "it.parameterTypes");
                    if (l.a(f.D(parameterTypes), Throwable.class)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
            } while (!z);
            a = method;
            int length2 = methods.length;
            while (i < length2) {
                Method method2 = methods[i];
                i++;
                if (l.a(method2.getName(), "getSuppressed")) {
                    return;
                }
            }
        }
    }

    public void a(Throwable th, Throwable th2) {
        l.e(th, "cause");
        l.e(th2, "exception");
        Method method = C0328a.a;
        if (method == null) {
            return;
        }
        method.invoke(th, th2);
    }

    public kotlin.w.c b() {
        return new kotlin.w.b();
    }
}
