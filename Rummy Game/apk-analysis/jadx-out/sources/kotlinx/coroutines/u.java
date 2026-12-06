package kotlinx.coroutines;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u extends a2 implements t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f6051e;

    public u(v vVar) {
        this.f6051e = vVar;
    }

    @Override // kotlinx.coroutines.d0
    public void C(Throwable th) {
        this.f6051e.w(D());
    }

    @Override // kotlinx.coroutines.t
    public boolean d(Throwable th) {
        return D().U(th);
    }

    @Override // kotlinx.coroutines.t
    public z1 getParent() {
        return D();
    }

    @Override // kotlin.u.c.l
    public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
        C(th);
        return kotlin.q.a;
    }
}
