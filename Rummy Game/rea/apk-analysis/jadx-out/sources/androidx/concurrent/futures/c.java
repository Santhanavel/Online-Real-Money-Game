package androidx.concurrent.futures;

/* JADX INFO: compiled from: ResolvableFuture.java */
/* JADX INFO: loaded from: classes.dex */
public final class c<V> extends a<V> {
    private c() {
    }

    public static <V> c<V> s() {
        return new c<>();
    }

    @Override // androidx.concurrent.futures.a
    public boolean p(V v) {
        return super.p(v);
    }

    @Override // androidx.concurrent.futures.a
    public boolean q(Throwable th) {
        return super.q(th);
    }
}
