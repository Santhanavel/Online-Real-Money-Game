package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class h8 implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.h1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w f3907b;
    final /* synthetic */ String c;
    final /* synthetic */ AppMeasurementDynamiteService d;

    h8(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.h1 h1Var, w wVar, String str) {
        this.d = appMeasurementDynamiteService;
        this.a = h1Var;
        this.f3907b = wVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.a.L().p(this.a, this.f3907b, this.c);
    }
}
