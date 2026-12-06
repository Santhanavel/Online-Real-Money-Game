package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class gb implements s6 {
    public final com.google.android.gms.internal.measurement.k1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f3902b;

    gb(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.k1 k1Var) {
        this.f3902b = appMeasurementDynamiteService;
        this.a = k1Var;
    }

    @Override // com.google.android.gms.measurement.internal.s6
    public final void a(String str, String str2, Bundle bundle, long j) {
        try {
            this.a.o(str, str2, bundle, j);
        } catch (RemoteException e2) {
            q5 q5Var = this.f3902b.a;
            if (q5Var != null) {
                q5Var.b().w().b("Event listener threw exception", e2);
            }
        }
    }
}
