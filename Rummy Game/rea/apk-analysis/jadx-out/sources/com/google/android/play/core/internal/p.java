package com.google.android.play.core.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes2.dex */
final class p implements ServiceConnection {
    final /* synthetic */ q a;

    /* synthetic */ p(q qVar) {
        this.a = qVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.a.f4391b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.a.r(new n(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a.f4391b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.a.r(new o(this));
    }
}
