package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class h9 implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.h1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3908b;
    final /* synthetic */ String c;
    final /* synthetic */ boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f3909e;

    h9(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.h1 h1Var, String str, String str2, boolean z) {
        this.f3909e = appMeasurementDynamiteService;
        this.a = h1Var;
        this.f3908b = str;
        this.c = str2;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3909e.a.L().V(this.a, this.f3908b, this.c, this.d);
    }
}
