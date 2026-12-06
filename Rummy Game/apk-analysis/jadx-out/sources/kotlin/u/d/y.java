package kotlin.u.d;

/* JADX INFO: compiled from: Reflection.java */
/* JADX INFO: loaded from: classes3.dex */
public class y {
    private static final z a;

    static {
        z zVar = null;
        try {
            zVar = (z) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (zVar == null) {
            zVar = new z();
        }
        a = zVar;
    }

    public static kotlin.reflect.d a(i iVar) {
        a.a(iVar);
        return iVar;
    }

    public static kotlin.reflect.b b(Class cls) {
        return a.b(cls);
    }

    public static kotlin.reflect.c c(Class cls) {
        return a.c(cls, "");
    }

    public static kotlin.reflect.e d(n nVar) {
        a.d(nVar);
        return nVar;
    }

    public static kotlin.reflect.f e(r rVar) {
        a.e(rVar);
        return rVar;
    }

    public static String f(h hVar) {
        return a.f(hVar);
    }

    public static String g(m mVar) {
        return a.g(mVar);
    }
}
