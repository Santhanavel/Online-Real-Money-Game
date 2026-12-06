package kotlinx.coroutines;

/* JADX INFO: compiled from: DebugStrings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s0 {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(kotlin.t.d<?> dVar) {
        Object objA;
        if (dVar instanceof kotlinx.coroutines.internal.i) {
            return dVar.toString();
        }
        try {
            kotlin.l.a aVar = kotlin.l.a;
            objA = dVar + '@' + b(dVar);
            kotlin.l.a(objA);
        } catch (Throwable th) {
            kotlin.l.a aVar2 = kotlin.l.a;
            objA = kotlin.m.a(th);
            kotlin.l.a(objA);
        }
        if (kotlin.l.b(objA) != null) {
            objA = ((Object) dVar.getClass().getName()) + '@' + b(dVar);
        }
        return (String) objA;
    }
}
