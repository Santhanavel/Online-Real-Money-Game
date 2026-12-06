package com.google.android.play.core.splitinstall;

/* JADX INFO: loaded from: classes2.dex */
final class n implements Runnable {
    final /* synthetic */ a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f4418b;
    final /* synthetic */ int c;
    final /* synthetic */ o d;

    n(o oVar, a aVar, int i, int i2) {
        this.d = oVar;
        this.a = aVar;
        this.f4418b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.d;
        a aVar = this.a;
        oVar.g(new c(aVar.h(), this.f4418b, this.c, aVar.c(), aVar.j(), aVar.a(), aVar.b(), aVar.g(), aVar.d()));
    }
}
