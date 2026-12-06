package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class w4 implements ServiceConnection {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ x4 f4033b;

    w4(x4 x4Var, String str) {
        this.f4033b = x4Var;
        this.a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f4033b.a.b().w().a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            com.google.android.gms.internal.measurement.s0 s0VarK = com.google.android.gms.internal.measurement.r0.k(iBinder);
            if (s0VarK == null) {
                this.f4033b.a.b().w().a("Install Referrer Service implementation was not found");
            } else {
                this.f4033b.a.b().v().a("Install Referrer Service connected");
                this.f4033b.a.a().z(new v4(this, s0VarK, this));
            }
        } catch (RuntimeException e2) {
            this.f4033b.a.b().w().b("Exception occurred while calling Install Referrer API", e2);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f4033b.a.b().v().a("Install Referrer Service disconnected");
    }
}
