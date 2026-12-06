package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class y<TResult> implements b0<TResult> {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4077b = new Object();
    private d<? super TResult> c;

    public y(Executor executor, d<? super TResult> dVar) {
        this.a = executor;
        this.c = dVar;
    }

    @Override // com.google.android.gms.tasks.b0
    public final void E() {
        synchronized (this.f4077b) {
            this.c = null;
        }
    }

    @Override // com.google.android.gms.tasks.b0
    public final void a(Task<TResult> task) {
        if (task.r()) {
            synchronized (this.f4077b) {
                if (this.c == null) {
                    return;
                }
                this.a.execute(new x(this, task));
            }
        }
    }
}
