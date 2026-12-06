package kotlinx.coroutines;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
final class r2 extends f2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.t.d<kotlin.q> f6035e;

    /* JADX WARN: Multi-variable type inference failed */
    public r2(kotlin.t.d<? super kotlin.q> dVar) {
        this.f6035e = dVar;
    }

    @Override // kotlinx.coroutines.d0
    public void C(Throwable th) {
        kotlin.t.d<kotlin.q> dVar = this.f6035e;
        kotlin.l.a aVar = kotlin.l.a;
        kotlin.q qVar = kotlin.q.a;
        kotlin.l.a(qVar);
        dVar.resumeWith(qVar);
    }

    @Override // kotlin.u.c.l
    public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
        C(th);
        return kotlin.q.a;
    }
}
