package com.google.android.play.core.tasks;

/* JADX INFO: loaded from: classes2.dex */
final class g implements Runnable {
    final /* synthetic */ d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f4420b;

    g(h hVar, d dVar) {
        this.f4420b = hVar;
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f4420b.f4421b) {
            if (this.f4420b.c != null) {
                this.f4420b.c.a(this.a);
            }
        }
    }
}
