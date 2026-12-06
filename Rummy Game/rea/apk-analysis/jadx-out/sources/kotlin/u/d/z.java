package kotlin.u.d;

/* JADX INFO: compiled from: ReflectionFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class z {
    public kotlin.reflect.d a(i iVar) {
        return iVar;
    }

    public kotlin.reflect.b b(Class cls) {
        return new e(cls);
    }

    public kotlin.reflect.c c(Class cls, String str) {
        return new q(cls, str);
    }

    public kotlin.reflect.e d(n nVar) {
        return nVar;
    }

    public kotlin.reflect.f e(r rVar) {
        return rVar;
    }

    public String f(h hVar) {
        String string = hVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String g(m mVar) {
        return f(mVar);
    }
}
