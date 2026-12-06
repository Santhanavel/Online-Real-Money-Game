package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class i2 implements Runnable {
    final /* synthetic */ p1.c.a.c.e.b.l a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ k2 f3494b;

    i2(k2 k2Var, p1.c.a.c.e.b.l lVar) {
        this.f3494b = k2Var;
        this.a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k2.Y0(this.f3494b, this.a);
    }
}
