package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class o<TResult, TContinuationResult> implements b0<TResult> {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a<TResult, TContinuationResult> f4068b;
    private final g0<TContinuationResult> c;

    public o(Executor executor, a<TResult, TContinuationResult> aVar, g0<TContinuationResult> g0Var) {
        this.a = executor;
        this.f4068b = aVar;
        this.c = g0Var;
    }

    @Override // com.google.android.gms.tasks.b0
    public final void E() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.b0
    public final void a(Task<TResult> task) {
        this.a.execute(new n(this, task));
    }
}
