package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: MutableCollections.kt */
/* JADX INFO: loaded from: classes3.dex */
public class t extends s {
    public static <T> boolean u(Collection<? super T> collection, Iterable<? extends T> iterable) {
        kotlin.u.d.l.e(collection, "<this>");
        kotlin.u.d.l.e(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        boolean z = false;
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    public static <T> boolean v(Collection<? super T> collection, T[] tArr) {
        kotlin.u.d.l.e(collection, "<this>");
        kotlin.u.d.l.e(tArr, "elements");
        return collection.addAll(i.b(tArr));
    }
}
