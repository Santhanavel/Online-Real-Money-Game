package kotlin.y;

import java.util.Iterator;
import kotlin.u.d.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes3.dex */
public class h extends g {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    public static final class a<T> implements d<T> {
        final /* synthetic */ Iterator a;

        public a(Iterator it) {
            this.a = it;
        }

        @Override // kotlin.y.d
        public Iterator<T> iterator() {
            return this.a;
        }
    }

    public static <T> d<T> a(Iterator<? extends T> it) {
        l.e(it, "<this>");
        return b(new a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> d<T> b(d<? extends T> dVar) {
        l.e(dVar, "<this>");
        return dVar instanceof kotlin.y.a ? dVar : new kotlin.y.a(dVar);
    }
}
