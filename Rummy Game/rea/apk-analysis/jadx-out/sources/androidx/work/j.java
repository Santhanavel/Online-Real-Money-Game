package androidx.work;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes.dex */
public final class j<R> implements p1.c.b.a.a.a<R> {
    private final z1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.b<R> f1875b;

    /* JADX INFO: compiled from: ListenableFuture.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.l<Throwable, kotlin.q> {
        final /* synthetic */ j<R> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(j<R> jVar) {
            super(1);
            this.a = jVar;
        }

        public final void a(Throwable th) {
            if (th == null) {
                if (!((j) this.a).f1875b.isDone()) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            } else {
                if (th instanceof CancellationException) {
                    ((j) this.a).f1875b.cancel(true);
                    return;
                }
                androidx.work.impl.utils.futures.b bVar = ((j) this.a).f1875b;
                Throwable cause = th.getCause();
                if (cause != null) {
                    th = cause;
                }
                bVar.q(th);
            }
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
            a(th);
            return kotlin.q.a;
        }
    }

    public j(z1 z1Var, androidx.work.impl.utils.futures.b<R> bVar) {
        kotlin.u.d.l.e(z1Var, "job");
        kotlin.u.d.l.e(bVar, "underlying");
        this.a = z1Var;
        this.f1875b = bVar;
        z1Var.x(new a(this));
    }

    public final void b(R r) {
        this.f1875b.p(r);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.f1875b.cancel(z);
    }

    @Override // p1.c.b.a.a.a
    public void e(Runnable runnable, Executor executor) {
        this.f1875b.e(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public R get() {
        return this.f1875b.get();
    }

    @Override // java.util.concurrent.Future
    public R get(long j, TimeUnit timeUnit) {
        return this.f1875b.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f1875b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f1875b.isDone();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ j(z1 z1Var, androidx.work.impl.utils.futures.b bVar, int i, kotlin.u.d.g gVar) {
        if ((i & 2) != 0) {
            bVar = androidx.work.impl.utils.futures.b.t();
            kotlin.u.d.l.d(bVar, "create()");
        }
        this(z1Var, bVar);
    }
}
