package com.google.android.play.core.tasks;

/* JADX INFO: loaded from: classes2.dex */
final class l implements Runnable {
    final /* synthetic */ d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m f4424b;

    l(m mVar, d dVar) {
        this.f4424b = mVar;
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f4424b.f4425b) {
            if (this.f4424b.c != null) {
                this.f4424b.c.onSuccess(this.a.e());
            }
        }
    }
}
