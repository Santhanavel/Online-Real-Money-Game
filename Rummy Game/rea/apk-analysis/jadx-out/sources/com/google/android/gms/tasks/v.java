package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class v implements Runnable {
    final /* synthetic */ Task a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w f4074b;

    v(w wVar, Task task) {
        this.f4074b = wVar;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f4074b.f4075b) {
            w wVar = this.f4074b;
            if (wVar.c != null) {
                c cVar = wVar.c;
                Exception excM = this.a.m();
                com.google.android.gms.common.internal.r.k(excM);
                cVar.onFailure(excM);
            }
        }
    }
}
