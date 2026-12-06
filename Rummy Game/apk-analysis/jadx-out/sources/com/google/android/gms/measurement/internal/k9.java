package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class k9 implements Runnable {
    final /* synthetic */ l9 a;

    k9(l9 l9Var) {
        this.a = l9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.c.d = null;
        this.a.c.D();
    }
}
