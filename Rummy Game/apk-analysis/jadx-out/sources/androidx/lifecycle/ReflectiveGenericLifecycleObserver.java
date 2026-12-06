package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements j {
    private final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.a f1411b;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.a = obj;
        this.f1411b = b.c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.j
    public void a(l lVar, Lifecycle.Event event) {
        this.f1411b.a(lVar, event, this.a);
    }
}
