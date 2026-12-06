package com.google.android.gms.tasks;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class r implements Runnable {
    final /* synthetic */ s a;

    r(s sVar) {
        this.a = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.f4071b) {
            s sVar = this.a;
            if (sVar.c != null) {
                sVar.c.b();
            }
        }
    }
}
