package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class u<TResult> implements b0<TResult> {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4073b = new Object();
    private OnCompleteListener<TResult> c;

    public u(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        this.a = executor;
        this.c = onCompleteListener;
    }

    @Override // com.google.android.gms.tasks.b0
    public final void E() {
        synchronized (this.f4073b) {
            this.c = null;
        }
    }

    @Override // com.google.android.gms.tasks.b0
    public final void a(Task<TResult> task) {
        synchronized (this.f4073b) {
            if (this.c == null) {
                return;
            }
            this.a.execute(new t(this, task));
        }
    }
}
