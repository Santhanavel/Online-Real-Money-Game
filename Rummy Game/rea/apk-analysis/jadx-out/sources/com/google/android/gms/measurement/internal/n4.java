package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class n4 extends BroadcastReceiver {
    private final ua a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3948b;
    private boolean c;

    n4(ua uaVar) {
        com.google.android.gms.common.internal.r.k(uaVar);
        this.a = uaVar;
    }

    public final void b() {
        this.a.g();
        this.a.a().h();
        if (this.f3948b) {
            return;
        }
        this.a.f().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.c = this.a.W().m();
        this.a.b().v().b("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.c));
        this.f3948b = true;
    }

    public final void c() {
        this.a.g();
        this.a.a().h();
        this.a.a().h();
        if (this.f3948b) {
            this.a.b().v().a("Unregistering connectivity change receiver");
            this.f3948b = false;
            this.c = false;
            try {
                this.a.f().unregisterReceiver(this);
            } catch (IllegalArgumentException e2) {
                this.a.b().r().b("Failed to unregister the network broadcast receiver", e2);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.a.g();
        String action = intent.getAction();
        this.a.b().v().b("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            this.a.b().w().b("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zM = this.a.W().m();
        if (this.c != zM) {
            this.c = zM;
            this.a.a().z(new m4(this, zM));
        }
    }
}
