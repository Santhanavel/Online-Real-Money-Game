package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class g0 implements Runnable {
    final /* synthetic */ s0 a;

    g0(s0 s0Var) {
        this.a = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s0 s0Var = this.a;
        s0Var.d.a(s0Var.c);
    }
}
