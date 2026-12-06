package kotlinx.coroutines;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s extends a2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o<?> f6036e;

    public s(o<?> oVar) {
        this.f6036e = oVar;
    }

    @Override // kotlinx.coroutines.d0
    public void C(Throwable th) {
        o<?> oVar = this.f6036e;
        oVar.G(oVar.u(D()));
    }

    @Override // kotlin.u.c.l
    public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
        C(th);
        return kotlin.q.a;
    }
}
