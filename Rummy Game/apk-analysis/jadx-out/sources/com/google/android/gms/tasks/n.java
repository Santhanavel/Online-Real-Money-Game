package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class n implements Runnable {
    final /* synthetic */ Task a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ o f4067b;

    n(o oVar, Task task) {
        this.f4067b = oVar;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.p()) {
            this.f4067b.c.w();
            return;
        }
        try {
            this.f4067b.c.v(this.f4067b.f4068b.a(this.a));
        } catch (RuntimeExecutionException e2) {
            if (e2.getCause() instanceof Exception) {
                this.f4067b.c.u((Exception) e2.getCause());
            } else {
                this.f4067b.c.u(e2);
            }
        } catch (Exception e3) {
            this.f4067b.c.u(e3);
        }
    }
}
