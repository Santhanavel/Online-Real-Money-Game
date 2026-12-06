package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class t implements Runnable {
    final /* synthetic */ Task a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ u f4072b;

    t(u uVar, Task task) {
        this.f4072b = uVar;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f4072b.f4073b) {
            u uVar = this.f4072b;
            if (uVar.c != null) {
                uVar.c.onComplete(this.a);
            }
        }
    }
}
