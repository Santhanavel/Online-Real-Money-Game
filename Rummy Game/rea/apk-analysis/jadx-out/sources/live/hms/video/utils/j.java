package live.hms.video.utils;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r1;

/* JADX INFO: compiled from: HMSCoroutineScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements o0 {
    public static final j a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ScheduledExecutorService f6532b;
    private static final p1 c;

    /* JADX INFO: compiled from: HMSCoroutineScope.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.utils.HMSCoroutineScope$schedule$1$1", f = "HMSCoroutineScope.kt", l = {35}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6533b;
        final /* synthetic */ kotlin.u.c.l<kotlin.t.d<? super kotlin.q>, Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(kotlin.u.c.l<? super kotlin.t.d<? super kotlin.q>, ? extends Object> lVar, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.c = lVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return new a(this.c, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6533b;
            if (i == 0) {
                kotlin.m.b(obj);
                kotlin.u.c.l<kotlin.t.d<? super kotlin.q>, Object> lVar = this.c;
                this.f6533b = 1;
                if (lVar.invoke(this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: HMSCoroutineScope.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.utils.HMSCoroutineScope$scheduleWithFixedDelay$1$1", f = "HMSCoroutineScope.kt", l = {27}, m = "invokeSuspend")
    static final class b extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6534b;
        final /* synthetic */ kotlin.u.c.l<kotlin.t.d<? super kotlin.q>, Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(kotlin.u.c.l<? super kotlin.t.d<? super kotlin.q>, ? extends Object> lVar, kotlin.t.d<? super b> dVar) {
            super(2, dVar);
            this.c = lVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((b) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return new b(this.c, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6534b;
            if (i == 0) {
                kotlin.m.b(obj);
                kotlin.u.c.l<kotlin.t.d<? super kotlin.q>, Object> lVar = this.c;
                this.f6534b = 1;
                if (lVar.invoke(this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            return kotlin.q.a;
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        f6532b = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        kotlin.u.d.l.d(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "executor");
        c = r1.b(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
    }

    private j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(kotlin.u.c.l lVar) {
        kotlin.u.d.l.e(lVar, "$task");
        kotlinx.coroutines.j.d(a, null, null, new a(lVar, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(kotlin.u.c.l lVar) {
        kotlin.u.d.l.e(lVar, "$task");
        kotlinx.coroutines.j.d(a, null, null, new b(lVar, null), 3, null);
    }

    public final ScheduledFuture<?> c(long j, TimeUnit timeUnit, final kotlin.u.c.l<? super kotlin.t.d<? super kotlin.q>, ? extends Object> lVar) {
        kotlin.u.d.l.e(timeUnit, "unit");
        kotlin.u.d.l.e(lVar, "task");
        ScheduledFuture<?> scheduledFutureSchedule = f6532b.schedule(new Runnable() { // from class: live.hms.video.utils.a
            @Override // java.lang.Runnable
            public final void run() {
                j.d(lVar);
            }
        }, j, timeUnit);
        kotlin.u.d.l.d(scheduledFutureSchedule, "executor.schedule({\n    HMSCoroutineScope.launch { task() }\n  }, delay, unit)");
        return scheduledFutureSchedule;
    }

    public final ScheduledFuture<?> e(long j, TimeUnit timeUnit, final kotlin.u.c.l<? super kotlin.t.d<? super kotlin.q>, ? extends Object> lVar) {
        kotlin.u.d.l.e(timeUnit, "unit");
        kotlin.u.d.l.e(lVar, "task");
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = f6532b.scheduleWithFixedDelay(new Runnable() { // from class: live.hms.video.utils.b
            @Override // java.lang.Runnable
            public final void run() {
                j.f(lVar);
            }
        }, j, j, timeUnit);
        kotlin.u.d.l.d(scheduledFutureScheduleWithFixedDelay, "executor.scheduleWithFixedDelay({\n    HMSCoroutineScope.launch { task() }\n  }, delay, delay, unit)");
        return scheduledFutureScheduleWithFixedDelay;
    }

    @Override // kotlinx.coroutines.o0
    public kotlin.t.g j() {
        return c;
    }
}
