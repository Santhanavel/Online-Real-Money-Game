package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public class PostMessageService extends Service {
    private t.a.a.c.a a = new a(this);

    class a extends t.a.a.c.a {
        a(PostMessageService postMessageService) {
        }

        @Override // t.a.a.c
        public void D0(t.a.a.a aVar, String str, Bundle bundle) throws RemoteException {
            aVar.C1(str, bundle);
        }

        @Override // t.a.a.c
        public void l0(t.a.a.a aVar, Bundle bundle) throws RemoteException {
            aVar.G1(bundle);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.a;
    }
}
