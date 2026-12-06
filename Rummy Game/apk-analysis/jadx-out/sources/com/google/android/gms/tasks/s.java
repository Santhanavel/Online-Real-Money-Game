package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class s<TResult> implements b0<TResult> {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4071b = new Object();
    private b c;

    public s(Executor executor, b bVar) {
        this.a = executor;
        this.c = bVar;
    }

    @Override // com.google.android.gms.tasks.b0
    public final void E() {
        synchronized (this.f4071b) {
            this.c = null;
        }
    }

    @Override // com.google.android.gms.tasks.b0
    public final void a(Task<TResult> task) {
        if (task.p()) {
            synchronized (this.f4071b) {
                if (this.c == null) {
                    return;
                }
                this.a.execute(new r(this));
            }
        }
    }
}
