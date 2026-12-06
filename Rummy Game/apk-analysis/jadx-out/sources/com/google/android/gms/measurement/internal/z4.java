package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class z4 {
    private final y4 a;

    public z4(y4 y4Var) {
        com.google.android.gms.common.internal.r.k(y4Var);
        this.a = y4Var;
    }

    public final void a(Context context, Intent intent) {
        q5 q5VarH = q5.H(context, null, null);
        f4 f4VarB = q5VarH.b();
        if (intent == null) {
            f4VarB.w().a("Receiver called with null intent");
            return;
        }
        q5VarH.d();
        String action = intent.getAction();
        f4VarB.v().b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                f4VarB.w().a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            f4VarB.v().a("Starting wakeful intent.");
            this.a.a(context, className);
        }
    }
}
