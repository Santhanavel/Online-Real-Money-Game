package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class g1 implements Runnable {
    final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j1 f3491b;

    g1(j1 j1Var, int i) {
        this.f3491b = j1Var;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3491b.h(this.a);
    }
}
