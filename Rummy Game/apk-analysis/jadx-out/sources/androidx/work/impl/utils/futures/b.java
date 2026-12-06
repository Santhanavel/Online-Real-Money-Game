package androidx.work.impl.utils.futures;

/* JADX INFO: compiled from: SettableFuture.java */
/* JADX INFO: loaded from: classes.dex */
public final class b<V> extends a<V> {
    private b() {
    }

    public static <V> b<V> t() {
        return new b<>();
    }

    @Override // androidx.work.impl.utils.futures.a
    public boolean p(V v) {
        return super.p(v);
    }

    @Override // androidx.work.impl.utils.futures.a
    public boolean q(Throwable th) {
        return super.q(th);
    }

    @Override // androidx.work.impl.utils.futures.a
    public boolean r(p1.c.b.a.a.a<? extends V> aVar) {
        return super.r(aVar);
    }
}
