package kotlin.collections;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: ReversedViews.kt */
/* JADX INFO: loaded from: classes3.dex */
public class u extends t {
    public static <T> List<T> x(List<? extends T> list) {
        kotlin.u.d.l.e(list, "<this>");
        return new i0(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int y(List<?> list, int i) {
        if (i >= 0 && i <= o.j(list)) {
            return o.j(list) - i;
        }
        throw new IndexOutOfBoundsException("Element index " + i + " must be in range [" + new kotlin.x.f(0, o.j(list)) + "].");
    }
}
