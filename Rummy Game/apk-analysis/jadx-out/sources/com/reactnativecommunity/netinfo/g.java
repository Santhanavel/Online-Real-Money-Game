package com.reactnativecommunity.netinfo;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.ReactApplicationContext;
import com.reactnativecommunity.netinfo.types.CellularGeneration;
import com.reactnativecommunity.netinfo.types.ConnectionType;

/* JADX INFO: compiled from: NetworkCallbackConnectivityReceiver.java */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(24)
public class g extends d {
    private final b j;
    private Network k;
    private NetworkCapabilities l;

    /* JADX INFO: compiled from: NetworkCallbackConnectivityReceiver.java */
    private class b extends ConnectivityManager.NetworkCallback {
        private b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            g.this.k = network;
            g.this.o(250);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            g.this.k = network;
            g.this.l = networkCapabilities;
            g.this.q();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            if (g.this.k != null) {
                g.this.k = network;
            }
            g.this.o(250);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(Network network, int i) {
            g.this.k = network;
            g.this.q();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            g.this.k = null;
            g.this.l = null;
            g.this.q();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            g.this.k = null;
            g.this.l = null;
            g.this.q();
        }
    }

    public g(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.k = null;
        this.l = null;
        this.j = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(int i) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.reactnativecommunity.netinfo.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.p();
            }
        }, i);
    }

    @Override // com.reactnativecommunity.netinfo.d
    @SuppressLint({"MissingPermission"})
    public void f() {
        try {
            this.k = c().getActiveNetwork();
            o(0);
            c().registerDefaultNetworkCallback(this.j);
        } catch (SecurityException unused) {
        }
    }

    @Override // com.reactnativecommunity.netinfo.d
    public void i() {
        try {
            c().unregisterNetworkCallback(this.j);
        } catch (IllegalArgumentException | SecurityException unused) {
        }
    }

    public /* synthetic */ void p() {
        this.l = c().getNetworkCapabilities(this.k);
        q();
    }

    @SuppressLint({"MissingPermission"})
    void q() {
        boolean z;
        ConnectionType connectionType = ConnectionType.UNKNOWN;
        Network network = this.k;
        NetworkCapabilities networkCapabilities = this.l;
        CellularGeneration cellularGenerationFromNetworkInfo = null;
        boolean z2 = false;
        if (networkCapabilities != null) {
            if (networkCapabilities.hasTransport(2)) {
                connectionType = ConnectionType.BLUETOOTH;
            } else if (networkCapabilities.hasTransport(0)) {
                connectionType = ConnectionType.CELLULAR;
            } else if (networkCapabilities.hasTransport(3)) {
                connectionType = ConnectionType.ETHERNET;
            } else if (networkCapabilities.hasTransport(1)) {
                connectionType = ConnectionType.WIFI;
            } else if (networkCapabilities.hasTransport(4)) {
                connectionType = ConnectionType.VPN;
            }
            NetworkInfo networkInfo = network != null ? c().getNetworkInfo(network) : null;
            if (Build.VERSION.SDK_INT >= 28) {
                z = !networkCapabilities.hasCapability(21);
            } else {
                z = (network == null || networkInfo == null || networkInfo.getDetailedState().equals(NetworkInfo.DetailedState.CONNECTED)) ? false : true;
            }
            if (networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16) && !z) {
                z2 = true;
            }
            if (network != null && connectionType == ConnectionType.CELLULAR && z2) {
                cellularGenerationFromNetworkInfo = CellularGeneration.fromNetworkInfo(networkInfo);
            }
        } else {
            connectionType = ConnectionType.NONE;
        }
        j(connectionType, cellularGenerationFromNetworkInfo, z2);
    }
}
