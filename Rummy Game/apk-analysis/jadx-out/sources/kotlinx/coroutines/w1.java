package kotlinx.coroutines;

/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
final class w1 extends l {
    private final kotlin.u.c.l<Throwable, kotlin.q> a;

    /* JADX WARN: Multi-variable type inference failed */
    public w1(kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        this.a = lVar;
    }

    @Override // kotlinx.coroutines.m
    public void a(Throwable th) {
        this.a.invoke(th);
    }

    @Override // kotlin.u.c.l
    public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
        a(th);
        return kotlin.q.a;
    }

    public String toString() {
        return "InvokeOnCancel[" + s0.a(this.a) + '@' + s0.b(this) + ']';
    }
}
