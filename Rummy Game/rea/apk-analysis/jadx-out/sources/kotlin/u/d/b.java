package kotlin.u.d;

import java.util.Iterator;

/* JADX INFO: compiled from: ArrayIterator.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final <T> Iterator<T> a(T[] tArr) {
        l.e(tArr, "array");
        return new a(tArr);
    }
}
