package kotlinx.coroutines;

/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
final class p2 extends e {
    private final kotlinx.coroutines.internal.s a;

    public p2(kotlinx.coroutines.internal.s sVar) {
        this.a = sVar;
    }

    @Override // kotlinx.coroutines.m
    public void a(Throwable th) {
        this.a.x();
    }

    @Override // kotlin.u.c.l
    public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
        a(th);
        return kotlin.q.a;
    }

    public String toString() {
        return "RemoveOnCancel[" + this.a + ']';
    }
}
