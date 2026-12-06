package kotlin.collections;

import java.util.Set;

/* JADX INFO: compiled from: Sets.kt */
/* JADX INFO: loaded from: classes3.dex */
class l0 extends k0 {
    public static <T> Set<T> b() {
        return a0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Set<T> c(Set<? extends T> set) {
        kotlin.u.d.l.e(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : k0.a(set.iterator().next());
        }
        return b();
    }
}
