package androidx.work;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {
    final /* synthetic */ kotlinx.coroutines.n<R> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ p1.c.b.a.a.a<R> f1876b;

    /* JADX WARN: Multi-variable type inference failed */
    public k(kotlinx.coroutines.n<? super R> nVar, p1.c.b.a.a.a<R> aVar) {
        this.a = nVar;
        this.f1876b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            kotlin.t.d dVar = this.a;
            Object obj = this.f1876b.get();
            kotlin.l.a aVar = kotlin.l.a;
            kotlin.l.a(obj);
            dVar.resumeWith(obj);
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                cause = th;
            }
            if (th instanceof CancellationException) {
                this.a.q(cause);
                return;
            }
            kotlin.t.d dVar2 = this.a;
            kotlin.l.a aVar2 = kotlin.l.a;
            Object objA = kotlin.m.a(cause);
            kotlin.l.a(objA);
            dVar2.resumeWith(objA);
        }
    }
}
