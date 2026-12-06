package kotlin.y;

import java.util.Iterator;
import kotlin.u.d.l;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b<T> implements d<T>, c<T> {
    private final d<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5862b;

    /* JADX INFO: compiled from: Sequences.kt */
    public static final class a implements Iterator<T>, kotlin.u.d.c0.a {
        private final Iterator<T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5863b;
        final /* synthetic */ b<T> c;

        a(b<T> bVar) {
            this.c = bVar;
            this.a = ((b) this.c).a.iterator();
            this.f5863b = ((b) this.c).f5862b;
        }

        private final void a() {
            while (this.f5863b > 0 && this.a.hasNext()) {
                this.a.next();
                this.f5863b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            return this.a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(d<? extends T> dVar, int i) {
        l.e(dVar, "sequence");
        this.a = dVar;
        this.f5862b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + this.f5862b + '.').toString());
    }

    @Override // kotlin.y.c
    public d<T> a(int i) {
        int i2 = this.f5862b + i;
        return i2 < 0 ? new b(this, i) : new b(this.a, i2);
    }

    @Override // kotlin.y.d
    public Iterator<T> iterator() {
        return new a(this);
    }
}
