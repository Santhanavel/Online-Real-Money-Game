package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class ia implements Runnable {
    final /* synthetic */ fb a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f3920b;

    ia(AppMeasurementDynamiteService appMeasurementDynamiteService, fb fbVar) {
        this.f3920b = appMeasurementDynamiteService;
        this.a = fbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3920b.a.I().J(this.a);
    }
}
