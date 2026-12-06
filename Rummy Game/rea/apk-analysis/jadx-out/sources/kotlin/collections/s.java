package kotlin.collections;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: MutableCollectionsJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
public class s extends r {
    public static <T extends Comparable<? super T>> void s(List<T> list) {
        kotlin.u.d.l.e(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    public static final <T> void t(List<T> list, Comparator<? super T> comparator) {
        kotlin.u.d.l.e(list, "<this>");
        kotlin.u.d.l.e(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
