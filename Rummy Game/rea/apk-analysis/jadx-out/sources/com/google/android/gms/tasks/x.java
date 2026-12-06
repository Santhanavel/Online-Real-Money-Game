package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class x implements Runnable {
    final /* synthetic */ Task a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y f4076b;

    x(y yVar, Task task) {
        this.f4076b = yVar;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f4076b.f4077b) {
            y yVar = this.f4076b;
            if (yVar.c != null) {
                yVar.c.onSuccess(this.a.n());
            }
        }
    }
}
