package kotlin.t.j.a;

import java.lang.reflect.Method;
import kotlin.u.d.l;

/* JADX INFO: compiled from: DebugMetadata.kt */
/* JADX INFO: loaded from: classes3.dex */
final class i {
    public static final i a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f5842b = new a(null, null, null);
    private static a c;

    /* JADX INFO: compiled from: DebugMetadata.kt */
    private static final class a {
        public final Method a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f5843b;
        public final Method c;

        public a(Method method, Method method2, Method method3) {
            this.a = method;
            this.f5843b = method2;
            this.c = method3;
        }
    }

    private i() {
    }

    private final a a(kotlin.t.j.a.a aVar) {
        try {
            a aVar2 = new a(Class.class.getDeclaredMethod("getModule", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
            c = aVar2;
            return aVar2;
        } catch (Exception unused) {
            a aVar3 = f5842b;
            c = aVar3;
            return aVar3;
        }
    }

    public final String b(kotlin.t.j.a.a aVar) {
        l.e(aVar, "continuation");
        a aVarA = c;
        if (aVarA == null) {
            aVarA = a(aVar);
        }
        if (aVarA == f5842b) {
            return null;
        }
        Method method = aVarA.a;
        Object objInvoke = method == null ? null : method.invoke(aVar.getClass(), new Object[0]);
        if (objInvoke == null) {
            return null;
        }
        Method method2 = aVarA.f5843b;
        Object objInvoke2 = method2 == null ? null : method2.invoke(objInvoke, new Object[0]);
        if (objInvoke2 == null) {
            return null;
        }
        Method method3 = aVarA.c;
        Object objInvoke3 = method3 == null ? null : method3.invoke(objInvoke2, new Object[0]);
        if (objInvoke3 instanceof String) {
            return (String) objInvoke3;
        }
        return null;
    }
}
