package kotlin.y;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.u.d.l;

/* JADX INFO: compiled from: SequencesJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T> implements d<T> {
    private final AtomicReference<d<T>> a;

    public a(d<? extends T> dVar) {
        l.e(dVar, "sequence");
        this.a = new AtomicReference<>(dVar);
    }

    @Override // kotlin.y.d
    public Iterator<T> iterator() {
        d<T> andSet = this.a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
