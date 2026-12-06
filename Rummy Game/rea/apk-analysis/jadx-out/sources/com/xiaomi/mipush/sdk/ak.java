package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
class ak implements ServiceConnection {
    final /* synthetic */ ag a;

    ak(ag agVar) {
        this.a = agVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.a) {
            this.a.f59a = new Messenger(iBinder);
            this.a.c = false;
            Iterator it = this.a.f62a.iterator();
            while (it.hasNext()) {
                try {
                    this.a.f59a.send((Message) it.next());
                } catch (RemoteException e2) {
                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                }
            }
            this.a.f62a.clear();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.a.f59a = null;
        this.a.c = false;
    }
}
