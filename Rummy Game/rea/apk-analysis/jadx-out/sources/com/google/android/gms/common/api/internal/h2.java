package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class h2 implements Runnable {
    final /* synthetic */ k2 a;

    h2(k2 k2Var) {
        this.a = k2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.g.b(new com.google.android.gms.common.b(4));
    }
}
