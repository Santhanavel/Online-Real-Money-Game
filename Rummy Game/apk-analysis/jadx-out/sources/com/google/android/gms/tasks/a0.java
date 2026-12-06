package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class a0<TResult, TContinuationResult> implements d<TContinuationResult>, c, b, b0 {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<TResult, TContinuationResult> f4058b;
    private final g0<TContinuationResult> c;

    public a0(Executor executor, e<TResult, TContinuationResult> eVar, g0<TContinuationResult> g0Var) {
        this.a = executor;
        this.f4058b = eVar;
        this.c = g0Var;
    }

    @Override // com.google.android.gms.tasks.b0
    public final void E() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.tasks.b0
    public final void a(Task<TResult> task) {
        this.a.execute(new z(this, task));
    }

    @Override // com.google.android.gms.tasks.b
    public final void b() {
        this.c.w();
    }

    @Override // com.google.android.gms.tasks.c
    public final void onFailure(Exception exc) {
        this.c.u(exc);
    }

    @Override // com.google.android.gms.tasks.d
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.c.v(tcontinuationresult);
    }
}
