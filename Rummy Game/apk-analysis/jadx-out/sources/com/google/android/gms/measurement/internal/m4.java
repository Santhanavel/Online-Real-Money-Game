package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class m4 implements Runnable {
    final /* synthetic */ boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ n4 f3943b;

    m4(n4 n4Var, boolean z) {
        this.f3943b = n4Var;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3943b.a.n(this.a);
    }
}
