package kotlinx.coroutines;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
final class y1 extends f2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.u.c.l<Throwable, kotlin.q> f6055e;

    /* JADX WARN: Multi-variable type inference failed */
    public y1(kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        this.f6055e = lVar;
    }

    @Override // kotlinx.coroutines.d0
    public void C(Throwable th) {
        this.f6055e.invoke(th);
    }

    @Override // kotlin.u.c.l
    public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
        C(th);
        return kotlin.q.a;
    }
}
