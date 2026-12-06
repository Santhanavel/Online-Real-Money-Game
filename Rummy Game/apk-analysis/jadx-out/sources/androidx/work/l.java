package androidx.work;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes.dex */
public final class l extends kotlin.u.d.m implements kotlin.u.c.l<Throwable, kotlin.q> {
    final /* synthetic */ p1.c.b.a.a.a<R> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p1.c.b.a.a.a<R> aVar) {
        super(1);
        this.a = aVar;
    }

    public final void a(Throwable th) {
        this.a.cancel(false);
    }

    @Override // kotlin.u.c.l
    public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
        a(th);
        return kotlin.q.a;
    }
}
