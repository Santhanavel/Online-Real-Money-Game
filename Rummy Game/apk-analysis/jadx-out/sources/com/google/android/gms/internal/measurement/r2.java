package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class r2 extends p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Bundle f3758e;
    final /* synthetic */ Activity f;
    final /* synthetic */ z2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    r2(z2 z2Var, Bundle bundle, Activity activity) {
        super(z2Var.a, true);
        this.g = z2Var;
        this.f3758e = bundle;
        this.f = activity;
    }

    @Override // com.google.android.gms.internal.measurement.p2
    final void a() throws RemoteException {
        Bundle bundle;
        if (this.f3758e != null) {
            bundle = new Bundle();
            if (this.f3758e.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.f3758e.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        e1 e1Var = this.g.a.h;
        com.google.android.gms.common.internal.r.k(e1Var);
        e1Var.onActivityCreated(com.google.android.gms.dynamic.b.x(this.f), bundle, this.f3746b);
    }
}
