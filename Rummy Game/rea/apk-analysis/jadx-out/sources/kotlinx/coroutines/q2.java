package kotlinx.coroutines;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
final class q2<T> extends f2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o<T> f6033e;

    /* JADX WARN: Multi-variable type inference failed */
    public q2(o<? super T> oVar) {
        this.f6033e = oVar;
    }

    @Override // kotlinx.coroutines.d0
    public void C(Throwable th) {
        Object objG0 = D().g0();
        if (r0.a() && !(!(objG0 instanceof u1))) {
            throw new AssertionError();
        }
        if (objG0 instanceof b0) {
            o<T> oVar = this.f6033e;
            kotlin.l.a aVar = kotlin.l.a;
            Object objA = kotlin.m.a(((b0) objG0).a);
            kotlin.l.a(objA);
            oVar.resumeWith(objA);
            return;
        }
        o<T> oVar2 = this.f6033e;
        kotlin.l.a aVar2 = kotlin.l.a;
        Object objH = h2.h(objG0);
        kotlin.l.a(objH);
        oVar2.resumeWith(objH);
    }

    @Override // kotlin.u.c.l
    public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
        C(th);
        return kotlin.q.a;
    }
}
