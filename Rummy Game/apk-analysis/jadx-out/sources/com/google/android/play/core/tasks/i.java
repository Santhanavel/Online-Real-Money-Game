package com.google.android.play.core.tasks;

/* JADX INFO: loaded from: classes2.dex */
final class i implements Runnable {
    final /* synthetic */ d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ k f4422b;

    i(k kVar, d dVar) {
        this.f4422b = kVar;
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f4422b.f4423b) {
            if (this.f4422b.c != null) {
                this.f4422b.c.onFailure(this.a.d());
            }
        }
    }
}
