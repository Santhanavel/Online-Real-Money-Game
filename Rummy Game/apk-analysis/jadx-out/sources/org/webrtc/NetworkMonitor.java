package org.webrtc;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkMonitor {
    private int a;

    class a implements f1 {
    }

    private static class b {
        static final NetworkMonitor a = new NetworkMonitor(null);
    }

    /* synthetic */ NetworkMonitor(a aVar) {
        this();
    }

    private static void a(boolean z) {
        if (!z) {
            throw new AssertionError("Expected to be true");
        }
    }

    public static NetworkMonitor b() {
        return b.a;
    }

    private native void nativeNotifyConnectionTypeChanged(long j);

    private native void nativeNotifyOfActiveNetworkList(long j, NetworkChangeDetector$NetworkInformation[] networkChangeDetector$NetworkInformationArr);

    private native void nativeNotifyOfNetworkConnect(long j, NetworkChangeDetector$NetworkInformation networkChangeDetector$NetworkInformation);

    private native void nativeNotifyOfNetworkDisconnect(long j, long j2);

    private native void nativeNotifyOfNetworkPreference(long j, NetworkChangeDetector$ConnectionType networkChangeDetector$ConnectionType, int i);

    public void c(f1 f1Var) {
        a(this.a == 0);
    }

    private NetworkMonitor() {
        new ArrayList();
        new ArrayList();
        this.a = 0;
        NetworkChangeDetector$ConnectionType networkChangeDetector$ConnectionType = NetworkChangeDetector$ConnectionType.CONNECTION_UNKNOWN;
    }
}
