package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class z implements Runnable {
    final /* synthetic */ Task a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a0 f4078b;

    z(a0 a0Var, Task task) {
        this.f4078b = a0Var;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task taskA = this.f4078b.f4058b.a(this.a.n());
            if (taskA == null) {
                this.f4078b.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            taskA.i(g.f4061b, this.f4078b);
            taskA.f(g.f4061b, this.f4078b);
            taskA.a(g.f4061b, this.f4078b);
        } catch (RuntimeExecutionException e2) {
            if (e2.getCause() instanceof Exception) {
                this.f4078b.onFailure((Exception) e2.getCause());
            } else {
                this.f4078b.onFailure(e2);
            }
        } catch (CancellationException unused) {
            this.f4078b.b();
        } catch (Exception e3) {
            this.f4078b.onFailure(e3);
        }
    }
}
