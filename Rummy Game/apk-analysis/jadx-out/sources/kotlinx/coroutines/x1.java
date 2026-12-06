package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
final class x1 extends a2 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(x1.class, "_invoked");
    private volatile /* synthetic */ int _invoked = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.u.c.l<Throwable, kotlin.q> f6053e;

    /* JADX WARN: Multi-variable type inference failed */
    public x1(kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        this.f6053e = lVar;
    }

    @Override // kotlinx.coroutines.d0
    public void C(Throwable th) {
        if (f.compareAndSet(this, 0, 1)) {
            this.f6053e.invoke(th);
        }
    }

    @Override // kotlin.u.c.l
    public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
        C(th);
        return kotlin.q.a;
    }
}
