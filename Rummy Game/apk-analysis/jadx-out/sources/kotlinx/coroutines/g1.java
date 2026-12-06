package kotlinx.coroutines;

/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
final class g1 extends l {
    private final f1 a;

    public g1(f1 f1Var) {
        this.a = f1Var;
    }

    @Override // kotlinx.coroutines.m
    public void a(Throwable th) {
        this.a.dispose();
    }

    @Override // kotlin.u.c.l
    public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
        a(th);
        return kotlin.q.a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.a + ']';
    }
}
