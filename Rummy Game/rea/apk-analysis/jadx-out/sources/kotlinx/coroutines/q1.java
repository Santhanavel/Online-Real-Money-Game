package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q1 extends p1 implements x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f6032b;

    public q1(Executor executor) {
        this.f6032b = executor;
        kotlinx.coroutines.internal.f.a(i0());
    }

    private final void a0(kotlin.t.g gVar, RejectedExecutionException rejectedExecutionException) {
        c2.c(gVar, o1.a("The task was rejected", rejectedExecutionException));
    }

    private final ScheduledFuture<?> j0(ScheduledExecutorService scheduledExecutorService, Runnable runnable, kotlin.t.g gVar, long j) {
        try {
            return scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e2) {
            a0(gVar, e2);
            return null;
        }
    }

    @Override // kotlinx.coroutines.i0
    public void N(kotlin.t.g gVar, Runnable runnable) {
        Runnable runnableH;
        try {
            Executor executorI0 = i0();
            b bVarA = c.a();
            if (bVarA == null || (runnableH = bVarA.h(runnable)) == null) {
                runnableH = runnable;
            }
            executorI0.execute(runnableH);
        } catch (RejectedExecutionException e2) {
            b bVarA2 = c.a();
            if (bVarA2 != null) {
                bVarA2.e();
            }
            a0(gVar, e2);
            d1.b().N(gVar, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executorI0 = i0();
        ExecutorService executorService = executorI0 instanceof ExecutorService ? (ExecutorService) executorI0 : null;
        if (executorService == null) {
            return;
        }
        executorService.shutdown();
    }

    public boolean equals(Object obj) {
        return (obj instanceof q1) && ((q1) obj).i0() == i0();
    }

    @Override // kotlinx.coroutines.x0
    public void g(long j, n<? super kotlin.q> nVar) {
        Executor executorI0 = i0();
        ScheduledExecutorService scheduledExecutorService = executorI0 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorI0 : null;
        ScheduledFuture<?> scheduledFutureJ0 = scheduledExecutorService != null ? j0(scheduledExecutorService, new s2(this, nVar), nVar.getContext(), j) : null;
        if (scheduledFutureJ0 != null) {
            c2.d(nVar, scheduledFutureJ0);
        } else {
            t0.g.g(j, nVar);
        }
    }

    public int hashCode() {
        return System.identityHashCode(i0());
    }

    public Executor i0() {
        return this.f6032b;
    }

    @Override // kotlinx.coroutines.i0
    public String toString() {
        return i0().toString();
    }

    @Override // kotlinx.coroutines.x0
    public f1 y(long j, Runnable runnable, kotlin.t.g gVar) {
        Executor executorI0 = i0();
        ScheduledExecutorService scheduledExecutorService = executorI0 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorI0 : null;
        ScheduledFuture<?> scheduledFutureJ0 = scheduledExecutorService != null ? j0(scheduledExecutorService, runnable, gVar, j) : null;
        return scheduledFutureJ0 != null ? new e1(scheduledFutureJ0) : t0.g.y(j, runnable, gVar);
    }
}
