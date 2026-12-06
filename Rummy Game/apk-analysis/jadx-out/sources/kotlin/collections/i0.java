package kotlin.collections;

import java.util.List;

/* JADX INFO: compiled from: ReversedViews.kt */
/* JADX INFO: loaded from: classes3.dex */
class i0<T> extends b<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<T> f5826b;

    /* JADX WARN: Multi-variable type inference failed */
    public i0(List<? extends T> list) {
        kotlin.u.d.l.e(list, "delegate");
        this.f5826b = list;
    }

    @Override // kotlin.collections.a
    public int a() {
        return this.f5826b.size();
    }

    @Override // kotlin.collections.b, java.util.List
    public T get(int i) {
        return this.f5826b.get(u.y(this, i));
    }
}
