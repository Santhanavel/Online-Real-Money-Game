package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class p implements Runnable {
    final /* synthetic */ Task a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ q f4069b;

    p(q qVar, Task task) {
        this.f4069b = qVar;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task task = (Task) this.f4069b.f4070b.a(this.a);
            if (task == null) {
                this.f4069b.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            task.i(g.f4061b, this.f4069b);
            task.f(g.f4061b, this.f4069b);
            task.a(g.f4061b, this.f4069b);
        } catch (RuntimeExecutionException e2) {
            if (e2.getCause() instanceof Exception) {
                this.f4069b.c.u((Exception) e2.getCause());
            } else {
                this.f4069b.c.u(e2);
            }
        } catch (Exception e3) {
            this.f4069b.c.u(e3);
        }
    }
}
