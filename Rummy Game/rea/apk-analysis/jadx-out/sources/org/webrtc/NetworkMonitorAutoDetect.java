package org.webrtc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkMonitorAutoDetect extends BroadcastReceiver {
    private final e1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f6817b;
    private c c;
    private NetworkChangeDetector$ConnectionType d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f6818e;

    static class a {
        abstract b a();
    }

    static class b {
        public abstract int a();

        public abstract int b();

        public abstract boolean c();
    }

    static class c {
        abstract String a();
    }

    private void a(b bVar) {
        NetworkChangeDetector$ConnectionType networkChangeDetector$ConnectionTypeB = b(bVar);
        String strE = e(bVar);
        if (networkChangeDetector$ConnectionTypeB == this.d && strE.equals(this.f6818e)) {
            return;
        }
        this.d = networkChangeDetector$ConnectionTypeB;
        this.f6818e = strE;
        Logging.b("NetworkMonitorAutoDetect", "Network connectivity changed, type is: " + this.d);
        this.a.a(networkChangeDetector$ConnectionTypeB);
    }

    public static NetworkChangeDetector$ConnectionType b(b bVar) {
        return c(bVar.c(), bVar.b(), bVar.a());
    }

    private static NetworkChangeDetector$ConnectionType c(boolean z, int i, int i2) {
        if (!z) {
            return NetworkChangeDetector$ConnectionType.CONNECTION_NONE;
        }
        if (i == 0) {
            switch (i2) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return NetworkChangeDetector$ConnectionType.CONNECTION_2G;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    return NetworkChangeDetector$ConnectionType.CONNECTION_3G;
                case 13:
                case 18:
                    return NetworkChangeDetector$ConnectionType.CONNECTION_4G;
                case 19:
                default:
                    return NetworkChangeDetector$ConnectionType.CONNECTION_UNKNOWN_CELLULAR;
                case 20:
                    return NetworkChangeDetector$ConnectionType.CONNECTION_5G;
            }
        }
        if (i == 1) {
            return NetworkChangeDetector$ConnectionType.CONNECTION_WIFI;
        }
        if (i == 6) {
            return NetworkChangeDetector$ConnectionType.CONNECTION_4G;
        }
        if (i == 7) {
            return NetworkChangeDetector$ConnectionType.CONNECTION_BLUETOOTH;
        }
        if (i != 9) {
            return i != 17 ? NetworkChangeDetector$ConnectionType.CONNECTION_UNKNOWN : NetworkChangeDetector$ConnectionType.CONNECTION_VPN;
        }
        return NetworkChangeDetector$ConnectionType.CONNECTION_ETHERNET;
    }

    private String e(b bVar) {
        return b(bVar) != NetworkChangeDetector$ConnectionType.CONNECTION_WIFI ? "" : this.c.a();
    }

    public b d() {
        return this.f6817b.a();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        b bVarD = d();
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            a(bVarD);
        }
    }
}
