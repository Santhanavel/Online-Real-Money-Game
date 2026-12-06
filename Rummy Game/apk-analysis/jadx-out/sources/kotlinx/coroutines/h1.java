package kotlinx.coroutines;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h1 extends f2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f1 f6003e;

    public h1(f1 f1Var) {
        this.f6003e = f1Var;
    }

    @Override // kotlinx.coroutines.d0
    public void C(Throwable th) {
        this.f6003e.dispose();
    }

    @Override // kotlin.u.c.l
    public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
        C(th);
        return kotlin.q.a;
    }
}
