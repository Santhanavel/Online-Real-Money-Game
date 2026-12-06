package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class ka implements Runnable {
    final /* synthetic */ va a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ua f3934b;

    ka(ua uaVar, va vaVar) {
        this.f3934b = uaVar;
        this.a = vaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ua.i0(this.f3934b, this.a);
        this.f3934b.w();
    }
}
