package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class e7 implements Runnable {
    final /* synthetic */ Bundle a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w7 f3879b;

    e7(w7 w7Var, Bundle bundle) {
        this.f3879b = w7Var;
        this.a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w7 w7Var = this.f3879b;
        Bundle bundle = this.a;
        w7Var.h();
        w7Var.i();
        com.google.android.gms.common.internal.r.k(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        com.google.android.gms.common.internal.r.g(string);
        com.google.android.gms.common.internal.r.g(string2);
        com.google.android.gms.common.internal.r.k(bundle.get("value"));
        if (!w7Var.a.o()) {
            w7Var.a.b().v().a("Conditional property not set since app measurement is disabled");
            return;
        }
        xa xaVar = new xa(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            w wVarW0 = w7Var.a.N().w0(bundle.getString(Constants.APP_ID), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            w7Var.a.L().s(new d(bundle.getString(Constants.APP_ID), string2, xaVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), w7Var.a.N().w0(bundle.getString(Constants.APP_ID), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), wVarW0, bundle.getLong("time_to_live"), w7Var.a.N().w0(bundle.getString(Constants.APP_ID), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
