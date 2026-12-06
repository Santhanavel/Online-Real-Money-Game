package kotlin.y;

import java.util.Iterator;
import kotlin.u.c.l;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k<T, R> implements d<R> {
    private final d<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l<T, R> f5864b;

    /* JADX INFO: compiled from: Sequences.kt */
    public static final class a implements Iterator<R>, kotlin.u.d.c0.a {
        private final Iterator<T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k<T, R> f5865b;

        a(k<T, R> kVar) {
            this.f5865b = kVar;
            this.a = ((k) this.f5865b).a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) ((k) this.f5865b).f5864b.invoke(this.a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(d<? extends T> dVar, l<? super T, ? extends R> lVar) {
        kotlin.u.d.l.e(dVar, "sequence");
        kotlin.u.d.l.e(lVar, "transformer");
        this.a = dVar;
        this.f5864b = lVar;
    }

    @Override // kotlin.y.d
    public Iterator<R> iterator() {
        return new a(this);
    }
}
