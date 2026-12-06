package kotlin.collections;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: CollectionsJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
public class n {
    public static <E> List<E> a(List<E> list) {
        kotlin.u.d.l.e(list, "builder");
        kotlin.collections.n0.a aVar = (kotlin.collections.n0.a) list;
        aVar.k();
        return aVar;
    }

    public static final <T> Object[] b(T[] tArr, boolean z) {
        kotlin.u.d.l.e(tArr, "<this>");
        if (z && kotlin.u.d.l.a(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        kotlin.u.d.l.d(objArrCopyOf, "copyOf(this, this.size, Array<Any?>::class.java)");
        return objArrCopyOf;
    }

    public static <E> List<E> c(int i) {
        return new kotlin.collections.n0.a(i);
    }

    public static <T> List<T> d(T t2) {
        List<T> listSingletonList = Collections.singletonList(t2);
        kotlin.u.d.l.d(listSingletonList, "singletonList(element)");
        return listSingletonList;
    }
}
