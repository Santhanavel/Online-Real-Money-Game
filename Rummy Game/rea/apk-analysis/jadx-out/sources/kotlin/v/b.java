package kotlin.v;

import kotlin.reflect.h;
import kotlin.u.d.l;

/* JADX INFO: compiled from: Delegates.kt */
/* JADX INFO: loaded from: classes3.dex */
final class b<T> implements c<Object, T> {
    private T a;

    @Override // kotlin.v.c
    public void a(Object obj, h<?> hVar, T t2) {
        l.e(hVar, "property");
        l.e(t2, "value");
        this.a = t2;
    }

    @Override // kotlin.v.c
    public T b(Object obj, h<?> hVar) {
        l.e(hVar, "property");
        T t2 = this.a;
        if (t2 != null) {
            return t2;
        }
        throw new IllegalStateException("Property " + hVar.getName() + " should be initialized before get.");
    }
}
