package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class zabx extends BroadcastReceiver {
    Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p1 f3549b;

    public zabx(p1 p1Var) {
        this.f3549b = p1Var;
    }

    public final void a(Context context) {
        this.a = context;
    }

    public final synchronized void b() {
        Context context = this.a;
        if (context != null) {
            context.unregisterReceiver(this);
        }
        this.a = null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f3549b.a();
            b();
        }
    }
}
