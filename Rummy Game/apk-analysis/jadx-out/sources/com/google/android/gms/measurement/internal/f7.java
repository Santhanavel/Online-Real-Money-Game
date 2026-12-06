package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.facebook.react.modules.appstate.AppStateModule;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class f7 implements Runnable {
    final /* synthetic */ Bundle a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w7 f3886b;

    f7(w7 w7Var, Bundle bundle) {
        this.f3886b = w7Var;
        this.a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w7 w7Var = this.f3886b;
        Bundle bundle = this.a;
        w7Var.h();
        w7Var.i();
        com.google.android.gms.common.internal.r.k(bundle);
        String string = bundle.getString("name");
        com.google.android.gms.common.internal.r.g(string);
        if (!w7Var.a.o()) {
            w7Var.a.b().v().a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            w7Var.a.L().s(new d(bundle.getString(Constants.APP_ID), "", new xa(string, 0L, null, ""), bundle.getLong("creation_timestamp"), bundle.getBoolean(AppStateModule.APP_STATE_ACTIVE), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), w7Var.a.N().w0(bundle.getString(Constants.APP_ID), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
