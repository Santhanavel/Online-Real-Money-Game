package androidx.work;

import android.content.Context;
import java.util.concurrent.ExecutionException;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.z;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: CoroutineWorker.kt */
/* JADX INFO: loaded from: classes.dex */
public abstract class CoroutineWorker extends ListenableWorker {
    private final i0 coroutineContext;
    private final androidx.work.impl.utils.futures.b<ListenableWorker.a> future;
    private final z job;

    /* JADX INFO: compiled from: CoroutineWorker.kt */
    static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (CoroutineWorker.this.getFuture$work_runtime_ktx_release().isCancelled()) {
                z1.a.a(CoroutineWorker.this.getJob$work_runtime_ktx_release(), null, 1, null);
            }
        }
    }

    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @kotlin.t.j.a.f(c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", f = "CoroutineWorker.kt", l = {134}, m = "invokeSuspend")
    static final class b extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1745b;
        int c;
        final /* synthetic */ j<e> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ CoroutineWorker f1746e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(j<e> jVar, CoroutineWorker coroutineWorker, kotlin.t.d<? super b> dVar) {
            super(2, dVar);
            this.d = jVar;
            this.f1746e = coroutineWorker;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((b) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return new b(this.d, this.f1746e, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            j jVar;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.c;
            if (i == 0) {
                kotlin.m.b(obj);
                j<e> jVar2 = this.d;
                CoroutineWorker coroutineWorker = this.f1746e;
                this.f1745b = jVar2;
                this.c = 1;
                Object foregroundInfo = coroutineWorker.getForegroundInfo(this);
                if (foregroundInfo == objD) {
                    return objD;
                }
                jVar = jVar2;
                obj = foregroundInfo;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jVar = (j) this.f1745b;
                kotlin.m.b(obj);
            }
            jVar.b(obj);
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @kotlin.t.j.a.f(c = "androidx.work.CoroutineWorker$startWork$1", f = "CoroutineWorker.kt", l = {68}, m = "invokeSuspend")
    static final class c extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1747b;

        c(kotlin.t.d<? super c> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((c) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return CoroutineWorker.this.new c(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f1747b;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    CoroutineWorker coroutineWorker = CoroutineWorker.this;
                    this.f1747b = 1;
                    obj = coroutineWorker.doWork(this);
                    if (obj == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                CoroutineWorker.this.getFuture$work_runtime_ktx_release().p((ListenableWorker.a) obj);
            } catch (Throwable th) {
                CoroutineWorker.this.getFuture$work_runtime_ktx_release().q(th);
            }
            return kotlin.q.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        kotlin.u.d.l.e(context, "appContext");
        kotlin.u.d.l.e(workerParameters, "params");
        this.job = e2.b(null, 1, null);
        androidx.work.impl.utils.futures.b<ListenableWorker.a> bVarT = androidx.work.impl.utils.futures.b.t();
        kotlin.u.d.l.d(bVarT, "create()");
        this.future = bVarT;
        bVarT.e(new a(), getTaskExecutor().c());
        this.coroutineContext = d1.a();
    }

    public static /* synthetic */ void getCoroutineContext$annotations() {
    }

    static /* synthetic */ Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker, kotlin.t.d dVar) {
        throw new IllegalStateException("Not implemented");
    }

    public abstract Object doWork(kotlin.t.d<? super ListenableWorker.a> dVar);

    public i0 getCoroutineContext() {
        return this.coroutineContext;
    }

    public Object getForegroundInfo(kotlin.t.d<? super e> dVar) {
        return getForegroundInfo$suspendImpl(this, dVar);
    }

    @Override // androidx.work.ListenableWorker
    public final p1.c.b.a.a.a<e> getForegroundInfoAsync() {
        z zVarB = e2.b(null, 1, null);
        o0 o0VarA = p0.a(getCoroutineContext().plus(zVarB));
        j jVar = new j(zVarB, null, 2, null);
        kotlinx.coroutines.j.d(o0VarA, null, null, new b(jVar, this, null), 3, null);
        return jVar;
    }

    public final androidx.work.impl.utils.futures.b<ListenableWorker.a> getFuture$work_runtime_ktx_release() {
        return this.future;
    }

    public final z getJob$work_runtime_ktx_release() {
        return this.job;
    }

    @Override // androidx.work.ListenableWorker
    public final void onStopped() {
        super.onStopped();
        this.future.cancel(false);
    }

    public final Object setForeground(e eVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        Object objV;
        p1.c.b.a.a.a<Void> foregroundAsync = setForegroundAsync(eVar);
        kotlin.u.d.l.d(foregroundAsync, "setForegroundAsync(foregroundInfo)");
        if (foregroundAsync.isDone()) {
            try {
                objV = foregroundAsync.get();
            } catch (ExecutionException e2) {
                Throwable cause = e2.getCause();
                if (cause == null) {
                    throw e2;
                }
                throw cause;
            }
        } else {
            kotlinx.coroutines.o oVar = new kotlinx.coroutines.o(kotlin.coroutines.intrinsics.b.c(dVar), 1);
            oVar.z();
            foregroundAsync.e(new k(oVar, foregroundAsync), DirectExecutor.INSTANCE);
            oVar.i(new l(foregroundAsync));
            objV = oVar.v();
            if (objV == kotlin.coroutines.intrinsics.c.d()) {
                kotlin.t.j.a.h.c(dVar);
            }
        }
        return objV == kotlin.coroutines.intrinsics.c.d() ? objV : kotlin.q.a;
    }

    public final Object setProgress(d dVar, kotlin.t.d<? super kotlin.q> dVar2) throws Throwable {
        Object objV;
        p1.c.b.a.a.a<Void> progressAsync = setProgressAsync(dVar);
        kotlin.u.d.l.d(progressAsync, "setProgressAsync(data)");
        if (progressAsync.isDone()) {
            try {
                objV = progressAsync.get();
            } catch (ExecutionException e2) {
                Throwable cause = e2.getCause();
                if (cause == null) {
                    throw e2;
                }
                throw cause;
            }
        } else {
            kotlinx.coroutines.o oVar = new kotlinx.coroutines.o(kotlin.coroutines.intrinsics.b.c(dVar2), 1);
            oVar.z();
            progressAsync.e(new k(oVar, progressAsync), DirectExecutor.INSTANCE);
            oVar.i(new l(progressAsync));
            objV = oVar.v();
            if (objV == kotlin.coroutines.intrinsics.c.d()) {
                kotlin.t.j.a.h.c(dVar2);
            }
        }
        return objV == kotlin.coroutines.intrinsics.c.d() ? objV : kotlin.q.a;
    }

    @Override // androidx.work.ListenableWorker
    public final p1.c.b.a.a.a<ListenableWorker.a> startWork() {
        kotlinx.coroutines.j.d(p0.a(getCoroutineContext().plus(this.job)), null, null, new c(null), 3, null);
        return this.future;
    }
}
