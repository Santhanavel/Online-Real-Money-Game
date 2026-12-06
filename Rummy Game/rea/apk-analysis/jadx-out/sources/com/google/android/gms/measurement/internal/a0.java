package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class a0 implements Runnable {
    final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f3841b;
    final /* synthetic */ c2 c;

    a0(c2 c2Var, String str, long j) {
        this.c = c2Var;
        this.a = str;
        this.f3841b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c2.j(this.c, this.a, this.f3841b);
    }
}
