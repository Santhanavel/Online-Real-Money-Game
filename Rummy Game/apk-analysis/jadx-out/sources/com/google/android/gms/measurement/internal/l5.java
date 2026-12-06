package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class l5 extends FutureTask implements Comparable {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f3935b;
    private final String c;
    final /* synthetic */ n5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l5(n5 n5Var, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.d = n5Var;
        com.google.android.gms.common.internal.r.k(str);
        long andIncrement = n5.l.getAndIncrement();
        this.a = andIncrement;
        this.c = str;
        this.f3935b = z;
        if (andIncrement == Long.MAX_VALUE) {
            n5Var.a.b().r().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        l5 l5Var = (l5) obj;
        boolean z = this.f3935b;
        if (z != l5Var.f3935b) {
            return !z ? 1 : -1;
        }
        long j = this.a;
        long j2 = l5Var.a;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.d.a.b().t().b("Two tasks share the same index. index", Long.valueOf(this.a));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        this.d.a.b().r().b(this.c, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    l5(n5 n5Var, Callable callable, boolean z, String str) {
        super(callable);
        this.d = n5Var;
        com.google.android.gms.common.internal.r.k("Task exception on worker thread");
        long andIncrement = n5.l.getAndIncrement();
        this.a = andIncrement;
        this.c = "Task exception on worker thread";
        this.f3935b = z;
        if (andIncrement == Long.MAX_VALUE) {
            n5Var.a.b().r().a("Tasks index overflow");
        }
    }
}
