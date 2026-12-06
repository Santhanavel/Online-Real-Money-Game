package kotlin.collections;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: SetsJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
class k0 {
    public static final <T> Set<T> a(T t2) {
        Set<T> setSingleton = Collections.singleton(t2);
        kotlin.u.d.l.d(setSingleton, "singleton(element)");
        return setSingleton;
    }
}
