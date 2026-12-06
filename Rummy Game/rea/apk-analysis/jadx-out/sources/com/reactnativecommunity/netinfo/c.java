package com.reactnativecommunity.netinfo;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import com.facebook.react.bridge.ReactApplicationContext;
import com.reactnativecommunity.netinfo.types.CellularGeneration;
import com.reactnativecommunity.netinfo.types.ConnectionType;

/* JADX INFO: compiled from: BroadcastReceiverConnectivityReceiver.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends d {
    private final b j;

    /* JADX INFO: compiled from: BroadcastReceiverConnectivityReceiver.java */
    private class b extends BroadcastReceiver {
        private boolean a;

        private b() {
            this.a = false;
        }

        public boolean a() {
            return this.a;
        }

        public void b(boolean z) {
            this.a = z;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action == null || !action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            c.this.l();
        }
    }

    public c(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.j = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0043 A[Catch: SecurityException -> 0x004d, TryCatch #0 {SecurityException -> 0x004d, blocks: (B:3:0x0004, B:5:0x000e, B:8:0x0015, B:23:0x0034, B:24:0x0037, B:25:0x003a, B:26:0x003d, B:27:0x0040, B:28:0x0043, B:29:0x004a), top: B:35:0x0004 }] */
    @SuppressLint({"MissingPermission"})
    public void l() {
        ConnectionType connectionType = ConnectionType.UNKNOWN;
        CellularGeneration cellularGenerationFromNetworkInfo = null;
        boolean zIsConnected = false;
        try {
            NetworkInfo activeNetworkInfo = c().getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                connectionType = ConnectionType.NONE;
            } else {
                zIsConnected = activeNetworkInfo.isConnected();
                int type = activeNetworkInfo.getType();
                if (type == 0) {
                    connectionType = ConnectionType.CELLULAR;
                    cellularGenerationFromNetworkInfo = CellularGeneration.fromNetworkInfo(activeNetworkInfo);
                } else if (type == 1) {
                    connectionType = ConnectionType.WIFI;
                } else if (type == 4) {
                    connectionType = ConnectionType.CELLULAR;
                    cellularGenerationFromNetworkInfo = CellularGeneration.fromNetworkInfo(activeNetworkInfo);
                } else if (type == 9) {
                    connectionType = ConnectionType.ETHERNET;
                } else if (type == 17) {
                    connectionType = ConnectionType.VPN;
                } else if (type == 6) {
                    connectionType = ConnectionType.WIMAX;
                } else if (type == 7) {
                    connectionType = ConnectionType.BLUETOOTH;
                }
            }
        } catch (SecurityException unused) {
            connectionType = ConnectionType.UNKNOWN;
        }
        j(connectionType, cellularGenerationFromNetworkInfo, zIsConnected);
    }

    @Override // com.reactnativecommunity.netinfo.d
    public void f() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        e().registerReceiver(this.j, intentFilter);
        this.j.b(true);
        l();
    }

    @Override // com.reactnativecommunity.netinfo.d
    public void i() {
        if (this.j.a()) {
            e().unregisterReceiver(this.j);
            this.j.b(false);
        }
    }
}
