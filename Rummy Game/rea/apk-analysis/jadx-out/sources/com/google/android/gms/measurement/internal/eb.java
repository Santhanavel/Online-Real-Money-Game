package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class eb implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.h1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f3883b;

    eb(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.h1 h1Var) {
        this.f3883b = appMeasurementDynamiteService;
        this.a = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3883b.a.N().D(this.a, this.f3883b.a.n());
    }
}
