package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class v4 implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.s0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ServiceConnection f4027b;
    final /* synthetic */ w4 c;

    v4(w4 w4Var, com.google.android.gms.internal.measurement.s0 s0Var, ServiceConnection serviceConnection) {
        this.c = w4Var;
        this.a = s0Var;
        this.f4027b = serviceConnection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w4 w4Var = this.c;
        x4 x4Var = w4Var.f4033b;
        String str = w4Var.a;
        com.google.android.gms.internal.measurement.s0 s0Var = this.a;
        x4Var.a.a().h();
        Bundle bundle = new Bundle();
        bundle.putString("package_name", str);
        try {
            if (s0Var.g(bundle) == null) {
                x4Var.a.b().r().a("Install Referrer Service returned a null response");
            }
        } catch (Exception e2) {
            x4Var.a.b().r().b("Exception occurred while retrieving the Install Referrer", e2.getMessage());
        }
        x4Var.a.a().h();
        q5.t();
        throw null;
    }
}
