package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class l1 implements ServiceConnection {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f3585b;

    public l1(c cVar, int i) {
        this.f3585b = cVar;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c cVar = this.f3585b;
        if (iBinder == null) {
            c.h0(cVar, 16);
            return;
        }
        synchronized (cVar.m) {
            c cVar2 = this.f3585b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            cVar2.n = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof n)) ? new b1(iBinder) : (n) iInterfaceQueryLocalInterface;
        }
        this.f3585b.i0(0, null, this.a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f3585b.m) {
            this.f3585b.n = null;
        }
        Handler handler = this.f3585b.k;
        handler.sendMessage(handler.obtainMessage(6, this.a, 1));
    }
}
