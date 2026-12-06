package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class w<TResult> implements b0<TResult> {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4075b = new Object();
    private c c;

    public w(Executor executor, c cVar) {
        this.a = executor;
        this.c = cVar;
    }

    @Override // com.google.android.gms.tasks.b0
    public final void E() {
        synchronized (this.f4075b) {
            this.c = null;
        }
    }

    @Override // com.google.android.gms.tasks.b0
    public final void a(Task<TResult> task) {
        if (task.r() || task.p()) {
            return;
        }
        synchronized (this.f4075b) {
            if (this.c == null) {
                return;
            }
            this.a.execute(new v(this, task));
        }
    }
}
