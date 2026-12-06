package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class db implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.h1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3876b;
    final /* synthetic */ String c;
    final /* synthetic */ AppMeasurementDynamiteService d;

    db(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.h1 h1Var, String str, String str2) {
        this.d = appMeasurementDynamiteService;
        this.a = h1Var;
        this.f3876b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.a.L().T(this.a, this.f3876b, this.c);
    }
}
